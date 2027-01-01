package dev.anye.mc.nekoui.config.menu;

import com.google.gson.reflect.TypeToken;
import dev.anye.core.json._JsonConfig;
import dev.anye.core.json._JsonConfigS;
import dev.anye.mc.nekoui.config.Configs;

public class MenuScreenConfig extends _JsonConfigS<MenuScreenData> {
    public static final String file = Configs.ConfigDir+"menu-config.json";
    public static final MenuScreenConfig INSTANCE = new MenuScreenConfig();
    public MenuScreenConfig() {
        super(file, new MenuScreenData(), new TypeToken<>(){});
    }
}
