package dev.anye.mc.nekoui.config.menu;

import com.google.gson.reflect.TypeToken;
import dev.anye.core.json._JsonConfig;
import dev.anye.core.json._JsonConfigR;
import dev.anye.core.system._File;
import dev.anye.mc.nekoui.config.Configs;
import dev.anye.mc.nekoui.dat$type.MenuProjectData;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class MenuProjectIO extends _JsonConfigR<MenuProjectData> {
    public MenuProjectIO(String filePath) {
        super(_File.getFilePath(Configs.ConfigDir_MenuProject , filePath), MenuProjectData.empty(), new TypeToken<>(){},false);
    }
}
