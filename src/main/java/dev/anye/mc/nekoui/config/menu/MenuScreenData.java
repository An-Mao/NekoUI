package dev.anye.mc.nekoui.config.menu;

public class MenuScreenData {
    public int sectors;
    public int innerRadius;
    public int outerRadius;
    public String SelectColor;
    public String UsualColor;
	public MenuScreenData(){

		sectors = 9;
		innerRadius = 20;
		outerRadius = 80;
		SelectColor= "50ffffff";
		UsualColor = "0x70000000";
	}
}