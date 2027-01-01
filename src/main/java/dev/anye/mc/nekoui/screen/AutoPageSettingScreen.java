package dev.anye.mc.nekoui.screen;

import dev.anye.mc.cores.screen.widget.c.CWidgetEditBox;
import dev.anye.mc.cores.screen.widget.c.CWidgetLabel;
import dev.anye.mc.cores.screen.widget.simple.SimpleButton;
import dev.anye.mc.cores.screen.widget.simple.SimpleEditBox;
import dev.anye.mc.cores.screen.widget.simple.SimpleLabel;
import dev.anye.mc.nekoui.config.menu.MenuScreenConfig;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class AutoPageSettingScreen extends ScreenCore{
    CWidgetEditBox sectorsEditBox,innerRadiusEditBox,outerRadiusEditBox,selectColorEditBox,usualColorEditBox;
    public AutoPageSettingScreen() {
        super("screen.nekoui.auto_page_setting");
    }


    @Override
    protected void init() {
        super.init();
        int cx = width/4;
        int py = 50;

        CWidgetLabel simpleLabel = createNewLabel(cx,py,12,16,getComponent("label.sectors"));
        addRenderableWidget(simpleLabel);

        sectorsEditBox = createNewEditBox(simpleLabel.getX()+simpleLabel.getWidth(),py,24,16,sectorsEditBox,getComponent("sectors_input"));
        addRenderableWidget(sectorsEditBox);
        sectorsEditBox.setValue(String.valueOf(MenuScreenConfig.INSTANCE.fetch(menuScreenData -> menuScreenData.sectors,0)));


        py += 20;
        simpleLabel = createNewLabel(cx,py,12,16,getComponent("label.inner_radius"));
        addRenderableWidget(simpleLabel);
        innerRadiusEditBox = createNewEditBox(simpleLabel.getX()+simpleLabel.getWidth(),py,32,16,innerRadiusEditBox,getComponent("inner_radius_input"));
        addRenderableWidget(innerRadiusEditBox);
        innerRadiusEditBox.setValue(String.valueOf(MenuScreenConfig.INSTANCE.fetch(menuScreenData -> menuScreenData.innerRadius,0)));


        py += 20;
        simpleLabel = createNewLabel(cx,py,12,16,getComponent("label.outer_radius"));
        addRenderableWidget(simpleLabel);
        outerRadiusEditBox = createNewEditBox(simpleLabel.getX()+simpleLabel.getWidth(),py,32,16,outerRadiusEditBox,getComponent("outer_radius_input"));
        addRenderableWidget(outerRadiusEditBox);
        outerRadiusEditBox.setValue(String.valueOf(MenuScreenConfig.INSTANCE.fetch(menuScreenData -> menuScreenData.outerRadius,0)));


        py += 20;
        simpleLabel = createNewLabel(cx,py,12,16,getComponent("label.select_color"));
        addRenderableWidget(simpleLabel);
        selectColorEditBox = createNewEditBox(simpleLabel.getX()+simpleLabel.getWidth(),py,90,16,selectColorEditBox,getComponent("select_color_input"));
        addRenderableWidget(selectColorEditBox);
        selectColorEditBox.setValue(MenuScreenConfig.INSTANCE.fetch(menuScreenData -> menuScreenData.SelectColor,"0"));

        py += 20;
        simpleLabel = createNewLabel(cx,py,12,16,getComponent("label.usual_color"));
        addRenderableWidget(simpleLabel);
        usualColorEditBox = createNewEditBox(simpleLabel.getX()+simpleLabel.getWidth(),py,90,16,usualColorEditBox,getComponent("usual_color_input"));
        addRenderableWidget(usualColorEditBox);
        usualColorEditBox.setValue(MenuScreenConfig.INSTANCE.fetch(menuScreenData -> menuScreenData.UsualColor));

        py += 24;
        CWidgetLabel save = createNewButton(cx,py,32,16,getComponent("save"),this::saveConfig);
        addRenderableWidget(save);
    }

    private void saveConfig() {
        MenuScreenConfig.INSTANCE.update(
				menuScreenData -> {
					menuScreenData.sectors = Integer.parseInt(sectorsEditBox.getValue());
					menuScreenData.innerRadius = Integer.parseInt(innerRadiusEditBox.getValue());
					menuScreenData.outerRadius = Integer.parseInt(outerRadiusEditBox.getValue());
					menuScreenData.SelectColor = selectColorEditBox.getValue();
					menuScreenData.UsualColor = usualColorEditBox.getValue();
				}
		);
        MenuScreenConfig.INSTANCE.save();
        if (this.minecraft != null) {
            this.minecraft.setScreen(new AutoPageSettingScreen());
        }
    }
}
