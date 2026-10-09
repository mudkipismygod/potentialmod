package net.goldfeesh.potentialmod.block;

import net.goldfeesh.potentialmod.Potentialmod;
import net.goldfeesh.potentialmod.block.custom.InfuserBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {

    public static final Block TESTBLOCK = registerBlock("test_block",
            properties -> new Block(properties.instabreak().ignitedByLava().replaceable().explosionResistance(10000f).sound(SoundType.CHAIN)));

    public static final Block INFUSER_BLOCK = registerBlock("infuser",
            properties -> new InfuserBlock(properties.strength(3f, 11f).requiresCorrectToolForDrops()));




    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function){
       Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK,
               Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name))));
       registerBlockItem(name, toRegister);
       return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name), toRegister);
    }

public static void registerBlockItem(String name, Block block){
    Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name),
            new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                    .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name)))));
}




    public static void registerModBlocks(){
        Potentialmod.LOGGER.info("Registering Mod Block for" + Potentialmod.MOD_ID);
    }
}
