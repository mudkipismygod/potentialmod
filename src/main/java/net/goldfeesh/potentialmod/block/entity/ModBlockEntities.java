package net.goldfeesh.potentialmod.block.entity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.goldfeesh.potentialmod.Potentialmod;
import net.goldfeesh.potentialmod.block.ModBlocks;
import net.goldfeesh.potentialmod.block.custom.InfuserBlock;
import net.goldfeesh.potentialmod.block.entity.custom.InfuserBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {

    public static final BlockEntityType<InfuserBlockEntity> INFUSER_BE =
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID,
                    "c"), FabricBlockEntityTypeBuilder.create(InfuserBlockEntity::new,
                    ModBlocks.INFUSER_BLOCK).build());

    public static void registerBlockEntities(){
        Potentialmod.LOGGER.info("Registering ModBlockEntities for" + Potentialmod.MOD_ID);
    }

}
