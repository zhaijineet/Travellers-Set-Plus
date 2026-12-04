package net.zhaiji.travellerssetplus.util;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.Equippable;
import net.zhaiji.travellerssetplus.TravellersSetPlusConfig;
import twilightforest.TFRegistries;
import twilightforest.item.travellers_gear.TravellersArmorItem;
import twilightforest.item.travellers_gear.modifiers.InsertableTravellersModifier;
import twilightforest.item.travellers_gear.modifiers.TravellersModifier;

public class MixinUtil {
    public static int getConfiguredModifierSlots(int originalSlots, EquipmentSlot equipmentSlot) {
        if (originalSlots <= 0) return originalSlots;
        if (equipmentSlot == null) return originalSlots;
        int configured = switch (equipmentSlot) {
            case HEAD -> TravellersSetPlusConfig.GOGGLES_MODIFIER_SLOTS.get();
            case CHEST -> TravellersSetPlusConfig.VEST_MODIFIER_SLOTS.get();
            case LEGS -> TravellersSetPlusConfig.WINGS_MODIFIER_SLOTS.get();
            case FEET -> TravellersSetPlusConfig.BOOTS_MODIFIER_SLOTS.get();
            default -> 0;
        };
        return configured < 0 ? Integer.MAX_VALUE : configured;
    }

    /**
     * 从物品的默认组件中解析它对应的装备槽位，26.1.2 起装备槽由 {@link DataComponents#EQUIPPABLE} 声明。
     */
    public static EquipmentSlot equipmentSlotOf(TravellersArmorItem armorItem) {
        Equippable equippable = armorItem.components().get(DataComponents.EQUIPPABLE);
        return equippable == null ? null : equippable.slot();
    }

    public static int getEffectiveTooltipSlots(
        TravellersArmorItem armorItem,
        Operation<Integer> original,
        Item.TooltipContext tooltipContext
    ) {
        int configuredSlots = original.call(armorItem);
        if (configuredSlots <= 0) return 0;
        HolderLookup.Provider registries = tooltipContext.registries();
        if (registries == null) return 0;
        EquipmentSlot equipmentSlot = equipmentSlotOf(armorItem);
        if (equipmentSlot == null) return 0;
        int totalInsertable = countTotalInsertableModifiers(registries, equipmentSlot);
        return Math.min(configuredSlots, totalInsertable);
    }

    private static int countTotalInsertableModifiers(HolderLookup.Provider registries, EquipmentSlot equipmentSlot) {
        return (int) registries
            .lookupOrThrow(TFRegistries.Keys.TRAVELLERS_MODIFIERS)
            .listElements()
            .filter(modifierHolder -> {
                TravellersModifier modifier = modifierHolder.value();
                return modifier instanceof InsertableTravellersModifier
                       && !modifier.isAbility()
                       && modifier.group().test(equipmentSlot);
            })
            .count();
    }
}
