package net.zhaiji.travellerssetplus.mixin.curios;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.zhaiji.travellerssetplus.compat.curios.CuriosMixinUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.item.travellers_gear.TravellersArmorBeltItem;

/**
 * 在 TravellersArmorBeltItem.travellersTrySwapHotbar 中包装护腿槽的物品读取，
 * 由于原方法直接按护腿槽索引读背包而非通过 getItemBySlot，不会被 getItemBySlot 的 WrapOperation 覆盖。
 * <p>
 * 26.1.2 起该处改调 Inventory.getItem(EquipmentSlot.LEGS.getIndex(Inventory.INVENTORY_SIZE))，
 * 方法内还有一处循环内的 getItem，故用 ordinal 锁定第一处。
 */
@Mixin(TravellersArmorBeltItem.class)
public abstract class TravellersArmorBeltItemMixin {
    @WrapOperation(
        method = "travellersTrySwapHotbar",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/player/Inventory;getItem(I)Lnet/minecraft/world/item/ItemStack;",
            ordinal = 0
        )
    )
    private static ItemStack travellerssetplus$travellersTrySwapHotbar(
        Inventory inventory, int slot, Operation<ItemStack> original
    ) {
        return CuriosMixinUtil.wrapGetArmor(inventory, slot, original);
    }
}
