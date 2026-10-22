package net.zhaiji.travellerssetplus;

import net.neoforged.neoforge.common.ModConfigSpec;

public class TravellersSetPlusConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLE_CURIOS_INTEGRATION = BUILDER
        .comment("Whether to enable Curios trinket system compatibility, travellers gear can then be placed in the matching Curios slots; requires Curios to be installed and takes effect after a restart")
        .define(
            "enableCuriosIntegration",
            true
        );

    public static final ModConfigSpec.IntValue GOGGLES_MODIFIER_SLOTS = BUILDER
        .comment("Modifier slots the Travellers Goggles can hold, -1 means unlimited, Twilight Forest allows 3 by default")
        .defineInRange("gogglesModifierSlots", -1, -1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue VEST_MODIFIER_SLOTS = BUILDER
        .comment("Modifier slots the Travellers Vest can hold, -1 means unlimited, Twilight Forest allows 3 by default")
        .defineInRange("vestModifierSlots", -1, -1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue WINGS_MODIFIER_SLOTS = BUILDER
        .comment("Modifier slots the Travellers Wings can hold, -1 means unlimited, Twilight Forest allows 3 by default")
        .defineInRange("wingsModifierSlots", -1, -1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue BOOTS_MODIFIER_SLOTS = BUILDER
        .comment("Modifier slots the Travellers Boots can hold, -1 means unlimited, Twilight Forest allows 3 by default")
        .defineInRange("bootsModifierSlots", -1, -1, Integer.MAX_VALUE);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
