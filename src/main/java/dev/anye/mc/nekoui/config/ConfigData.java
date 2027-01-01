package dev.anye.mc.nekoui.config;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ConfigData {
    private boolean putDefault;
    private boolean renderScreenElement;
    private boolean outputGuiId;
    private boolean outputScreenPathName;
    private boolean menu;
    private boolean autoPage;
	public ConfigData(boolean putDefault,boolean renderScreenElement,boolean outputGuiId,boolean outputScreenPathName,boolean menu,boolean autoPage){
		this.putDefault = putDefault;
		this.renderScreenElement = renderScreenElement;
		this.outputGuiId = outputGuiId;
		this.outputScreenPathName = outputScreenPathName;
		this.menu = menu;
		this.autoPage = autoPage;
	}

	public static ConfigData Default(){
		return new ConfigData( true, true, false,
				false,true,false);
	}
    public boolean isPutDefault() {
        return putDefault;
    }

    public void setMenu(boolean menu) {
        this.menu = menu;
    }

    public boolean isMenu() {
        return menu;
    }

    public void setRenderScreenElement(boolean renderScreenElement) {
        this.renderScreenElement = renderScreenElement;
    }

    public boolean isRenderScreenElement() {
        return renderScreenElement;
    }

    public void setOutputGuiId(boolean outputGuiId) {
        this.outputGuiId = outputGuiId;
    }

    public boolean isOutputGuiId() {
        return outputGuiId;
    }

    public void setOutputScreenPathName(boolean outputScreenPathName) {
        this.outputScreenPathName = outputScreenPathName;
    }

    public boolean isOutputScreenPathName() {
        return outputScreenPathName;
    }
    public void setAutoPage(boolean autoPage) {
        this.autoPage = autoPage;
    }

    public boolean isAutoPage() {
        return autoPage;
    }

    public void setPutDefault(boolean b) {
        this.putDefault = b;
    }
}
