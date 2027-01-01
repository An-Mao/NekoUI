package dev.anye.mc.nekoui.config.menu;

import com.google.gson.reflect.TypeToken;
import dev.anye.core.json._JsonConfig;
import dev.anye.core.json._JsonConfigR;
import dev.anye.core.system._File;
import dev.anye.mc.nekoui.config.Configs;
import dev.anye.mc.nekoui.dat$type.MenuPageData;

public class MenuPageIO extends _JsonConfigR<MenuPageData> {
    public MenuPageIO(String filePath) {
        super(_File.getFilePath(Configs.ConfigDir_MenuPage ,filePath), MenuPageData.empty(), new TypeToken<>(){});
    }
}
