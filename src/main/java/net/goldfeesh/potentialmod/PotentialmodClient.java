package net.goldfeesh.potentialmod;

import net.fabricmc.api.ClientModInitializer;
import net.goldfeesh.potentialmod.block.entity.ModBlockEntities;
import net.goldfeesh.potentialmod.block.entity.renderer.InfuserBlockEntityRenderer;
import net.goldfeesh.potentialmod.menu.ModMenuTypes;
import net.goldfeesh.potentialmod.menu.custom.InfuserScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class PotentialmodClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        MenuScreens.register(ModMenuTypes.INFUSER_MENU, InfuserScreen::new);
        BlockEntityRenderers.register(ModBlockEntities.INFUSER_BE, InfuserBlockEntityRenderer::new);
    }
}
