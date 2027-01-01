package dev.anye.mc.nekoui.config.ban$screen;

import com.google.gson.reflect.TypeToken;
import com.mojang.logging.LogUtils;
import dev.anye.core.json._JsonConfig;
import dev.anye.mc.nekoui.config.Configs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;

@OnlyIn(Dist.CLIENT)
public class BanScreenConfig extends _JsonConfig<List<String>> {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String configFile = Configs.ConfigDir +"ban-screen.json";
    public static final BanScreenConfig I = new BanScreenConfig();
    public BanScreenConfig() {
        super(configFile, List.of(), new TypeToken<>(){});
    }

    public boolean isBan(String s){
        return fetch(list -> list.contains(s),false);
    }
}
