package com.brandon3055.brandonscore.mixin;

import com.brandon3055.brandonscore.client.BCClientEventHandler;
import com.brandon3055.brandonscore.client.render.BlockEntityRendererTransparent;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Collects the tiles that need a transparent pass as they are rendered normally. Sodium does not populate the vanilla
 * LevelRenderer's block entity lists, but it does render block entities via this dispatcher, the same as vanilla.
 */
@Mixin(BlockEntityRenderDispatcher.class)
public class BlockEntityRenderDispatcherMixin {

    @Inject(method = "setupAndRender", at = @At("RETURN"))
    private static <T extends BlockEntity> void bc$collectTransparent(BlockEntityRenderer<T> renderer, T tile, float partialTicks, PoseStack poseStack, MultiBufferSource buffers, CallbackInfo ci) {
        if (renderer instanceof BlockEntityRendererTransparent) {
            BCClientEventHandler.addTransparentTile(tile);
        }
    }
}
