package net.zhaiji.travellerssetplus.mixin.curios;

import net.minecraft.world.entity.EquipmentSlot;
import net.zhaiji.travellerssetplus.compat.curios.CuriosMixinUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import twilightforest.item.travellers_gear.TravellersGogglesItem;

/**
 * 修复 Curios 调用 inventoryTick 时传入空槽位导致护目镜地图自动更新逻辑被跳过的问题。
 * <p>
 * Curios 在 tick 饰品时以 null 作为槽位参数调用 inventoryTick，而 TravellersGogglesItem 原方法
 * 在槽位不是 HEAD 时直接 return。此 mixin 在槽位为 null 且 Curios 集成启用时将其替换为头部槽位，
 * 使地图同步逻辑正常执行。
 */
@Mixin(TravellersGogglesItem.class)
public abstract class TravellersGogglesItemMixin {
    @ModifyVariable(
        method = "inventoryTick",
        at = @At("HEAD"),
        argsOnly = true,
        name = "slot"
    )
    private EquipmentSlot travellerssetplus$inventoryTick(EquipmentSlot slot) {
        return CuriosMixinUtil.fixGogglesSlot(slot);
    }
}
