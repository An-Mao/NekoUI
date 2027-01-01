package dev.anye.mc.nekoui.config.hide$hud;

import com.google.gson.reflect.TypeToken;
import dev.anye.core.json._JsonConfig;
import dev.anye.core.json._JsonConfigS;
import dev.anye.core.system._File;
import dev.anye.mc.nekoui.config.Configs;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import java.util.ArrayList;
import java.util.List;

@OnlyIn(Dist.CLIENT)
public class HideHudConfig extends _JsonConfigS<List<String>> {
    private static final String filePath = _File.getFilePath(Configs.ConfigDir ,"hide-gui.json")
;
    public static final HideHudConfig I = new HideHudConfig();
    private final List<ResourceLocation> list = new ArrayList<>();
    public HideHudConfig() {
        super(filePath, List.of(
                      "minecraft:experience_level",
                      "minecraft:experience_bar",
                      "-minecraft:hotbar",
                      "minecraft:player_health",
                      "minecraft:food_level",
                      "minecraft:armor_level",
                      "minecraft:air_level"), new TypeToken<>(){} , false);
        toRes();
    }

    private void toRes() {
        list.clear();
        read(a -> a.forEach(s -> list.add(ResourceLocation.parse(s))));
    }
    public boolean isHide(ResourceLocation id) {
        return list.contains(id);
    }
}
