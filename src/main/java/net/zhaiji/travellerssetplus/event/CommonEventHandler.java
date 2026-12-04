package net.zhaiji.travellerssetplus.event;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.zhaiji.travellerssetplus.TravellersSetPlus;
import net.zhaiji.travellerssetplus.TravellersSetPlusConfig;

public class CommonEventHandler {
    /**
     * 根据 config 动态注册 Curios 数据包，其中包含槽位定义、实体槽位授予与物品 tag。
     * 关闭集成时整个包都不注册，避免出现无法放入任何物品的空槽位。
     * 修改 config 后需要重启游戏才能生效。
     */
    public static void handlerAddPackFindersEvent(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.SERVER_DATA) return;
        if (!TravellersSetPlusConfig.ENABLE_CURIOS_INTEGRATION.get()) return;

        event.addPackFinders(
            ResourceLocation.fromNamespaceAndPath(TravellersSetPlus.MOD_ID, "travellers_set_plus_pack/curios_tags"),
            PackType.SERVER_DATA,
            Component.literal("Travellers Set Plus: Curios Data"),
            PackSource.BUILT_IN,
            true,
            Pack.Position.TOP
        );
    }
}
