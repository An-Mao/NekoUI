package dev.anye.mc.nekoui.config.mob$direction;

import com.google.gson.reflect.TypeToken;
import com.mojang.logging.LogUtils;
import dev.anye.core.color._ColorCDT;
import dev.anye.core.color._ColorSupport;
import dev.anye.core.json._JsonConfig;
import dev.anye.core.json._JsonConfigS;
import dev.anye.mc.nekoui.config.Configs;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.slf4j.Logger;

@OnlyIn(Dist.CLIENT)
public class MobDirectionConfig extends _JsonConfigS<MobDirectionData> {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String filePath = Configs.ConfigDir +"mob-direction.json";
    public static final MobDirectionConfig I = new MobDirectionConfig();

    public MobDirectionConfig() {
        super(filePath, new MobDirectionData(), new TypeToken<>(){});

        if (Boolean.TRUE.equals(fetch(MobDirectionData::isUseEggColor))){
			writeEggColor();
		}
    }


    public int getEntityColor(Entity entity){
        if (entity != null){
            ResourceLocation res = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
            return getEntityColor(res.toLanguageKey());
        }
        return _ColorCDT.WHITE;
    }

    public int getEntityColor(String entity){
        return fetch(mobDirectionData -> mobDirectionData.getColor(entity),-1);
    }
    public boolean isShowPoi(Entity entity){
        if (entity != null){
            ResourceLocation res = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
            return isShowPoi(res.toLanguageKey());
        }
        return false;
    }
    public boolean isShowPoi(String entity){
        return fetch(mobDirectionData -> mobDirectionData.isShow(entity),false);
    }

    public void writeEggColor(){
        BuiltInRegistries.ENTITY_TYPE.forEach((entityType) -> {
            String eid = BuiltInRegistries.ENTITY_TYPE.getKey(entityType).toLanguageKey();
            if (fetch(mobDirectionData -> mobDirectionData.getEntityColors().get(eid)) == null){
				int index = fetch(MobDirectionData::getEggLayerIndex,-1);
				if (index != -1) {
					int color = getSpawnEggColors(entityType)[index];
					if (color == -1) return;
					update(mobDirectionData -> mobDirectionData.getEntityColors().put(eid, _ColorSupport.intToHexColor(color)));
				}
            }
        });
        save();
    }
    public static ItemStack getSpawnEgg(EntityType<?> entity) {
        for (SpawnEggItem eggItem : SpawnEggItem.eggs()) {
            if (eggItem.getType(ItemStack.EMPTY) == entity) {
                return new ItemStack(eggItem);
            }
        }
        return ItemStack.EMPTY;
    }

    public static ItemStack getSpawnEgg(Entity entity) {
        EntityType<?> entityType = entity.getType();
        for (SpawnEggItem eggItem : SpawnEggItem.eggs()) {
            if (eggItem.getType(ItemStack.EMPTY) == entityType) {
                return new ItemStack(eggItem);
            }
        }
        return ItemStack.EMPTY;
    }
    public static int[] getSpawnEggColors(ItemStack spawnEgg) {
        if (spawnEgg.getItem() instanceof SpawnEggItem spawnEggItem) {
            int baseColor = spawnEggItem.getColor(0);
            int overlayColor = spawnEggItem.getColor(1);
            return new int[]{baseColor, overlayColor};
        }
        return new int[]{-1, -1};
    }
    public static int[] getSpawnEggColors(Entity spawnEgg) {
        return getSpawnEggColors(getSpawnEgg(spawnEgg));
    }
    public static int[] getSpawnEggColors(EntityType<?> spawnEgg) {
        return getSpawnEggColors(getSpawnEgg(spawnEgg));
    }
}
