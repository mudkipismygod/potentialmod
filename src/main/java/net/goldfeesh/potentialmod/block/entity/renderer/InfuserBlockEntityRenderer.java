package net.goldfeesh.potentialmod.block.entity.renderer;

//i ripped all of this from kapuenjoe. im lazy today, i did the same for the renderstate thingy

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.goldfeesh.potentialmod.block.entity.custom.InfuserBlockEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;



    public class InfuserBlockEntityRenderer implements BlockEntityRenderer<InfuserBlockEntity, InfuserBlockEntityRenderState> {
        private final ItemModelResolver itemModelResolver;

        public InfuserBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
            itemModelResolver = context.itemModelResolver();
        }

        @Override
        public InfuserBlockEntityRenderState createRenderState() {
            return new InfuserBlockEntityRenderState();
        }

        @Override
        public void extractRenderState(InfuserBlockEntity blockEntity, InfuserBlockEntityRenderState state,
                                       float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
            BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);

            state.level = blockEntity.getLevel();
            state.rotation = (blockEntity.getLevel().getGameTime() + partialTicks * 0.5f) % 360f;

            itemModelResolver.updateForTopItem(state.itemStackRenderState,
                    blockEntity.getTheItem(), ItemDisplayContext.FIXED, blockEntity.getLevel(), null, 0);
        }

        @Override
        public void submit(InfuserBlockEntityRenderState state, PoseStack poseStack,
                           SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
            poseStack.pushPose();

            poseStack.translate(0.7f, 0.5f, 0.5f);
            poseStack.scale(0.5f, 0.5f, 0.5f);
            poseStack.mulPose(Axis.YP.rotationDegrees(state.rotation));

            state.itemStackRenderState.submit(poseStack, submitNodeCollector,  0xF000F0, OverlayTexture.NO_OVERLAY, 0);

            poseStack.popPose();

            //why is the item dark
            //ok i apparantly i can just change the lgiht coords to 0xF000F0 and thats fullbright for the overlay
            //omg i just realised the item doesnt haev enough space, ill fix it later
            //IT WORKS, ITS NOT DARK
            //ts so tuff

        }
    }

