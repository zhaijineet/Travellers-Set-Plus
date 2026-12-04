package net.zhaiji.travellerssetplus.mixin.curios;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.zhaiji.travellerssetplus.compat.curios.CuriosMixinUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * 在 HumanoidMobRenderer.getEquipmentIfRenderable 中包装 getItemBySlot 调用，
 * 优先从 Curios 饰品栏查找 render 开关开启的旅行者套装，使饰品栏中的装备在第三人称身上正确渲染。
 * <p>
 * 26.1.2 起装备在抽取阶段写入 HumanoidRenderState，HumanoidArmorLayer 只读状态字段，
 * 玩家渲染器 AvatarRenderer 同样经由这里抽取，因此该注入点同时覆盖玩家与人形生物。
 */
@Mixin(HumanoidMobRenderer.class)
public abstract class HumanoidMobRendererMixin {
    @WrapOperation(
        method = "getEquipmentIfRenderable",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;getItemBySlot(Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;"
        )
    )
    private static ItemStack travellerssetplus$getEquipmentIfRenderable(
        LivingEntity entity, EquipmentSlot slot, Operation<ItemStack> original
    ) {
        return CuriosMixinUtil.wrapRenderableGetItemBySlot(entity, slot, original);
    }
}
