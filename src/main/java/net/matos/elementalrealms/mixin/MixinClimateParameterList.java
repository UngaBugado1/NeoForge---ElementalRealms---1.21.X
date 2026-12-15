
package net.matos.elementalrealms.mixin;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.worldgen.biome.region.TerravalePlacementSettings;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.Regions;
import terrablender.worldgen.IExtendedParameterList;

@Mixin(value = Climate.ParameterList.class, priority = 900)
public abstract class MixinClimateParameterList<T> {

    @Unique
    private long elementalrealms$worldSeed;

    @Unique
    private int elementalrealms$terravaleRegionIndex = -1;

    @Dynamic("Added by TerraBlender's MixinParameterList")
    @Inject(
            method = "initializeForTerraBlender",
            at = @At("TAIL"),
            remap = false
    )
    private void elementalrealms$captureWorldSeed(
            RegistryAccess registryAccess,
            RegionType regionType,
            long seed,
            CallbackInfo ci
    ) {
        if (regionType != RegionType.OVERWORLD) {
            return;
        }

        this.elementalrealms$worldSeed = seed;

        ResourceLocation terravaleName =
                ResourceLocation.fromNamespaceAndPath(
                        ElementalRealms.MOD_ID,
                        "elementalrealms_overworld"
                );

        this.elementalrealms$terravaleRegionIndex =
                Regions.getIndex(
                        RegionType.OVERWORLD,
                        terravaleName
                );
    }

    @Dynamic("Added by TerraBlender's MixinParameterList")
    @Inject(
            method = "findValuePositional",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    @SuppressWarnings("unchecked")
    private void elementalrealms$applyTerravalePlacement(
            Climate.TargetPoint target,
            int x,
            int y,
            int z,
            CallbackInfoReturnable<T> cir
    ) {
        if (this.elementalrealms$terravaleRegionIndex < 0) {
            return;
        }

        IExtendedParameterList<T> extended =
                (IExtendedParameterList<T>) (Object) this;

        if (!extended.isInitialized()) {
            return;
        }

        int normalRegionIndex =
                extended.getUniqueness(x, y, z);

        // Only allow Terravale in inland areas.
        boolean isInland =
                target.continentalness()
                        >= Climate.quantizeCoord(0.03F);

        // Our custom large-area placement.
        if (isInland && TerravalePlacementSettings.isTerravaleAt(
                this.elementalrealms$worldSeed,
                x,
                z
        )) {
            Holder<Biome> terravaleBiome =
                    (Holder<Biome>) extended
                            .getTree(this.elementalrealms$terravaleRegionIndex)
                            .search(target, Climate.RTree.Node::distance);

            if (terravaleBiome.is(Region.DEFERRED_PLACEHOLDER)) {
                terravaleBiome =
                        (Holder<Biome>) extended
                                .getTree(0)
                                .search(target, Climate.RTree.Node::distance);
            }

            cir.setReturnValue((T) terravaleBiome);
            return;
        }

        // Remove small Terravale patches from the normal TerraBlender map.
        if (normalRegionIndex == this.elementalrealms$terravaleRegionIndex) {
            Holder<Biome> vanillaBiome =
                    (Holder<Biome>) extended
                            .getTree(0)
                            .search(target, Climate.RTree.Node::distance);

            cir.setReturnValue((T) vanillaBiome);
        }
    }
}
