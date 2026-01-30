package net.freeze.newmod.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.freeze.newmod.Newmod;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item CHOCOLATE=registerItem("chocolate",new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Newmod.MOD_ID,"chocolate")))));
    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(Newmod.MOD_ID, name), item);
    }


    public static void registerModItems(){
        Newmod.LOGGER.info("Registering Mod Items -"+ Newmod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries ->{
            entries.add(CHOCOLATE);
        });
    }
}
