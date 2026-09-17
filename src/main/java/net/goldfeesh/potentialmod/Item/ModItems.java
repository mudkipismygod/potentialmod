package net.goldfeesh.potentialmod.Item;


/*does anyone actually care about me
* i cant breathe*/

import eu.pb4.trinkets.api.TrinketSlotAccess;
import eu.pb4.trinkets.api.TrinketSlotReference;
import eu.pb4.trinkets.api.TrinketsApi;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.goldfeesh.potentialmod.Potentialmod;
import net.minecraft.client.tutorial.Tutorial;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import java.util.function.Function;
import eu.pb4.trinkets.api.event.TrinketEquipmentAttributeModifiersCallback;


import java.util.HashMap;
import java.util.Map;



public class ModItems {
    public static final Item RINGBASE = registerItem("ring_base", Item::new);
    public static final Item USELESSRING = registerItem("useless_ring", Item::new);
    public static final Item POTIONRINGBASE = registerItem("potion_ring_base", Item::new);
    public static final Item POTIONRINGSPEED = registerItem("potion_ring_speed", Item::new);
    public static final Item POTIONRINGINVISIBILITY = registerItem("potion_ring_invisibility", Item::new);
    private static final Map<Item, Double> ARMOR_TRINKETS = new HashMap<>();
    private static final Map<Item, MobEffectInstance> TRINKET_EFFECTS = new HashMap<>();







    private static Item registerItem(String name, Function<Item.Properties, Item> function){
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name)))));
    }




    private static void registerArmorTrinket(Item item, double armor) {
        ARMOR_TRINKETS.put(item, armor);
    }

    private static void registerTrinketEffect(Item item, MobEffectInstance effect) {
        TRINKET_EFFECTS.put(item, effect);
    }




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


        registerArmorTrinket(USELESSRING, 1.0);
        registerTrinketEffect(POTIONRINGSPEED, new MobEffectInstance(MobEffects.SPEED, 40, 1, false, false, true));
        registerTrinketEffect(POTIONRINGINVISIBILITY, new MobEffectInstance(MobEffects.INVISIBILITY, 40, 0, false, true, true));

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

    public static void tick(ItemStack stack, TrinketSlotAccess slot, LivingEntity entity){
        if (entity.level().isClientSide()) return;

        MobEffectInstance template = TRINKET_EFFECTS.get(stack.getItem());
        if (template != null) {
            entity.addEffect(new MobEffectInstance(template));
        }
    }



}
