package com.gunarmor;

import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.*;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "gunarmor");

    public static final ItemGroup TAB = new ItemGroup("gunarmor") {
        @Override
        public ItemStack makeIcon() { return new ItemStack(PISTOL.get()); }
    };

    public static final RegistryObject<Item> BULLET = ITEMS.register("bullet",
            () -> new Item(new Item.Properties().tab(TAB)));
    public static final RegistryObject<Item> PISTOL = ITEMS.register("pistol",
            () -> new PistolItem(new Item.Properties().tab(TAB).durability(500)));

    public static final RegistryObject<Item> HELMET = armor("steel_helmet", EquipmentSlotType.HEAD);
    public static final RegistryObject<Item> CHEST = armor("steel_chestplate", EquipmentSlotType.CHEST);
    public static final RegistryObject<Item> LEGS = armor("steel_leggings", EquipmentSlotType.LEGS);
    public static final RegistryObject<Item> BOOTS = armor("steel_boots", EquipmentSlotType.FEET);

    private static RegistryObject<Item> armor(String name, EquipmentSlotType slot) {
        return ITEMS.register(name, () -> new ArmorItem(SteelMaterial.INSTANCE, slot, new Item.Properties().tab(TAB)));
    }
}
