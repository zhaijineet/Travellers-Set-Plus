package net.zhaiji.travellerssetplus.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.zhaiji.travellerssetplus.TravellersSetPlus;
import org.jetbrains.annotations.Nullable;

public class TravellersSetPlusLanguageProvider extends LanguageProvider {
    public static final String EN_US = "en_us";
    public static final String ZH_CN = "zh_cn";

    public final String locale;

    public TravellersSetPlusLanguageProvider(PackOutput output, String locale) {
        super(output, TravellersSetPlus.MOD_ID, locale);
        this.locale = locale;
    }

    public void English() {
        add("curios.identifier.feet", "Feet");
        add("curios.modifiers.feet", "When on Feet:");

        addConfig("title", "Traveller's Set Plus Configuration");

        addConfig("enableCuriosIntegration", "Enable Curios Compatibility", "Whether to enable Curios trinket system compatibility, travellers gear can then be placed in the matching Curios slots, requires Curios to be installed and takes effect after a restart, default on");
        addConfig("gogglesModifierSlots", "Travellers Goggles Modifier Slots", "Modifier slots it can hold, -1 means unlimited, Twilight Forest allows 3 by default");
        addConfig("vestModifierSlots", "Travellers Vest Modifier Slots", "Modifier slots it can hold, -1 means unlimited, Twilight Forest allows 3 by default");
        addConfig("wingsModifierSlots", "Travellers Wings Modifier Slots", "Modifier slots it can hold, -1 means unlimited, Twilight Forest allows 3 by default");
        addConfig("bootsModifierSlots", "Travellers Boots Modifier Slots", "Modifier slots it can hold, -1 means unlimited, Twilight Forest allows 3 by default");

        addConfig("section.travellers.set.plus.common.toml", "Common Settings");
        addConfig("section.travellers.set.plus.common.toml.title", "Traveller's Set Plus Common Configuration");
    }

    public void Chinese() {
        add("curios.identifier.feet", "脚饰");
        add("curios.modifiers.feet", "佩戴脚饰时：");

        addConfig("title", "旅行者套装增强配置");

        addConfig("enableCuriosIntegration", "启用Curios兼容", "是否启用Curios饰品系统兼容，开启后旅行者套装可以放入Curios饰品栏对应槽位，需要安装Curios，修改后需重启生效，默认启用");
        addConfig("gogglesModifierSlots", "旅行者护目镜修饰符槽位", "可添加的修饰符数量上限，-1表示无限制，暮色森林默认为3");
        addConfig("vestModifierSlots", "旅行者马甲修饰符槽位", "可添加的修饰符数量上限，-1表示无限制，暮色森林默认为3");
        addConfig("wingsModifierSlots", "旅行者之翼修饰符槽位", "可添加的修饰符数量上限，-1表示无限制，暮色森林默认为3");
        addConfig("bootsModifierSlots", "旅行者靴子修饰符槽位", "可添加的修饰符数量上限，-1表示无限制，暮色森林默认为3");

        addConfig("section.travellers.set.plus.common.toml", "通用设置");
        addConfig("section.travellers.set.plus.common.toml.title", "旅行者套装增强通用配置");
    }

    @Override
    protected void addTranslations() {
        switch (locale) {
            case EN_US -> English();
            case ZH_CN -> Chinese();
        }
    }

    /**
     * 添加 ConfigurationScreen 配置项或分组的名称与可选说明。
     */
    private void addConfig(String key, String name, @Nullable String tooltip) {
        add(TravellersSetPlus.MOD_ID + ".configuration." + key, name);
        if (tooltip != null) add(TravellersSetPlus.MOD_ID + ".configuration." + key + ".tooltip", tooltip);
    }

    private void addConfig(String key, String name) {
        addConfig(key, name, null);
    }

    /**
     * 为可进入的分组写入名称、说明与按钮文字，按钮文字与分组名一致。
     */
    private void addConfigGroup(String key, String name, @Nullable String tooltip) {
        addConfig(key, name, tooltip);
        addConfig(key + ".button", name);
    }
}
