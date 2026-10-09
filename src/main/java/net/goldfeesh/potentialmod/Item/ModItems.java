package net.goldfeesh.potentialmod.Item;



import eu.pb4.trinkets.api.TrinketSlotAccess;
import eu.pb4.trinkets.api.TrinketsApi;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.goldfeesh.potentialmod.Potentialmod;
import net.goldfeesh.potentialmod.food.ModFoods;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import eu.pb4.trinkets.api.callback.TrinketCallback;
import eu.pb4.trinkets.api.SlotAttributes;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import java.util.function.BiConsumer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;


import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import eu.pb4.trinkets.api.event.TrinketEquipmentAttributeModifiersCallback;


import java.util.HashMap;
import java.util.Map;

import eu.pb4.trinkets.api.event.TrinketUnequipCallback;
import eu.pb4.trinkets.api.TrinketInventory;
import net.minecraft.world.item.equipment.ArmorType;


public class ModItems {
    public static final Item RINGBASE = registerItem("ring_base", Item::new);
    public static final Item USELESSRING = registerItem("useless_ring", Item::new);
    public static final Item POTIONRINGBASE = registerItem("potion_ring_base", Item::new);
    public static final Item POTIONRINGSPEED = registerItemWithDurability("potion_ring_speed", Item::new, 1000);
    public static final Item POTIONRINGINVISIBILITY = registerItemWithDurability("potion_ring_invisibility", Item::new, 1000);
    public static final Item POTIONRINGJUMPBOOST = registerItemWithDurability("potion_ring_jumpboost", Item::new, 1000);
    public static final Item POTIONRINGTURTLEMASTER = registerItemWithDurability("potion_ring_turtlemaster", Item::new, 1000);
    public static final Item POTIONRINGSTRENGTH = registerItemWithDurability("potion_ring_strength", Item::new, 1000);
    public static final Item MEGUMI = registerItem(
            "megumi_png",
            settings -> new Item(
                    settings.food(
                            ModFoods.MEGUMI,
                            ModFoods.MEGUMI_CONSUMABLE
                    )
            )
    );
    public static final Item JEVILSTAILTEMPLATE = registerItem("jevilstail_upgrade_smithing_template", Item::new);

    public static final Item ULTIMATERING = registerItem("ultimate_ring", Item::new, 1);

    private static final Map<Item, Double> ARMOR_TRINKETS = new HashMap<>();
   // private static final Map<Item, MobEffectInstance> TRINKET_EFFECTS = new HashMap<>();
    private static final Map<Item, List<MobEffectInstance>> TRINKET_EFFECTS = new HashMap<>();






//basic registration
    private static Item registerItem(String name, Function<Item.Properties, Item> function, int maxStack){
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name),
                function.apply(new Item.Properties()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name)))
                        .stacksTo(maxStack)));
    }

    private static Item registerItem(String name, Function<Item.Properties, Item> function){
        return registerItem(name, function, 64);
    }
//durability registration
    private static Item registerItemWithDurability(String name, Function<Item.Properties, Item> function, int durability){
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name),
                function.apply(new Item.Properties()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name)))
                        .durability(durability)));
    }

//ok after looking at it again this is really weird but im scared to touch it so it stays, atleast i think its weird



    private static void registerArmorTrinket(Item item, double armor) {
        ARMOR_TRINKETS.put(item, armor);
    }

    private static void registerTrinketEffect(Item item, MobEffectInstance effect) {
        TRINKET_EFFECTS.computeIfAbsent(item, k -> new ArrayList<>()).add(effect);
    }



    public static final Item JEVILSTAIL = registerItem("jevilstail",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.JEVILSTAIL, ArmorType.LEGGINGS)
                    .durability(600)));


    public static void registerModItems(){
        Potentialmod.LOGGER.info("Registering mod items for" + Potentialmod.MOD_ID);
        TrinketEquipmentAttributeModifiersCallback.EVENT.register((stack, slot, entity, slotId, consumer) -> {
            Double armor = ARMOR_TRINKETS.get(stack.getItem());

            if (armor != null) {
                consumer.accept(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                Potentialmod.id("trinket_armor"),
                                armor,
                                AttributeModifier.Operation.ADD_VALUE
                        )
                );
            }


        });
        TrinketUnequipCallback.EVENT.register((stack, slot, entity) -> {
            if (stack.is(ULTIMATERING)) {
                TrinketInventory inv = TrinketsApi.getAttachment(entity).getInventory("offhand/ring");
                if (inv != null) {
                    inv.updateSlotCount();
                }
            }
        });

        TrinketCallback.setCallback(ULTIMATERING, new TrinketCallback() {
            private final Holder<Attribute> ringSlotModifier = SlotAttributes.createAttributeForSlot("offhand/ring");

            @Override
            public void forEachTrinketModifier(ItemStack stack, TrinketSlotAccess slot, LivingEntity entity, Identifier id,
                                               BiConsumer<Holder<Attribute>, AttributeModifier> consumer) {
                consumer.accept(
                        ringSlotModifier,
                        new AttributeModifier(id.withSuffix("potentialmod/ring_slot"), 2, AttributeModifier.Operation.ADD_VALUE)
                );
            }
        });



        registerArmorTrinket(USELESSRING, 1.0);
        registerArmorTrinket(ULTIMATERING, 20.0);
        //Potion Rings
        registerTrinketEffect(POTIONRINGSPEED, new MobEffectInstance(MobEffects.SPEED, 40, 1, false, false, true));
        registerTrinketEffect(POTIONRINGINVISIBILITY, new MobEffectInstance(MobEffects.INVISIBILITY, 40, 0, false, true, true));
        registerTrinketEffect(POTIONRINGJUMPBOOST, new MobEffectInstance(MobEffects.JUMP_BOOST, 40, 1,false, false, true));
        registerTrinketEffect(POTIONRINGTURTLEMASTER, new MobEffectInstance(MobEffects.RESISTANCE,40,1, false, false, true));
        registerTrinketEffect(POTIONRINGTURTLEMASTER, new MobEffectInstance(MobEffects.SLOWNESS,40,1, false, false, true));
        registerTrinketEffect(POTIONRINGSTRENGTH, new MobEffectInstance(MobEffects.STRENGTH, 40, 0, false, true, true));
        //MISC



        ServerTickEvents.END_SERVER_TICK.register(server -> {
            server.getPlayerList().getPlayers().forEach(player -> {
                TrinketsApi.getAttachment(player).forEach((slotAccess, stack) -> tick(stack, slotAccess, player));
            });
        });





        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(RINGBASE);
        });
    }

    //Potion Ring Effects

        public static void tick(ItemStack stack, TrinketSlotAccess slot, LivingEntity entity) {
            if (entity.level().isClientSide()) return;
            List<MobEffectInstance> templates = TRINKET_EFFECTS.get(stack.getItem());
            if (templates != null) {
                for (MobEffectInstance template : templates) {
                    entity.addEffect(new MobEffectInstance(template));
                }
                if (entity instanceof ServerPlayer serverPlayer) {
                    stack.hurtAndBreak(1, (ServerLevel) entity.level(), serverPlayer, brokenItem -> {
                        ItemStack replacement = new ItemStack(POTIONRINGBASE);

                        if (!serverPlayer.getInventory().add(replacement)) {
                            serverPlayer.drop(replacement, false, false);
                        }
                    });
                }



            }


        }

}
