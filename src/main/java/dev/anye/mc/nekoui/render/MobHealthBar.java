package dev.anye.mc.nekoui.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.anye.core.format._FormatToString;
import dev.anye.core.math._MathCDT;
import dev.anye.mc.cores.helper.client.ClientEntityHelper;
import dev.anye.mc.nekoui.NekoUI;
import dev.anye.mc.nekoui.config.health_bar.HealthBarConfig;
import dev.anye.mc.nekoui.config.health_bar.HealthBarData;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

import java.awt.geom.Point2D;
import java.util.Collection;
import java.util.List;

public class MobHealthBar {
	private static final Identifier HealthBar = Identifier.fromNamespaceAndPath(NekoUI.MOD_ID, "textures/hud/mob/health_bar.png");
	public static final RenderType HBRT = RenderTypes.textSeeThrough(HealthBar);
	public static final ContextKey<Entity> EntityKey = new ContextKey<>(Identifier.fromNamespaceAndPath(NekoUI.MOD_ID, "entity"));
	public static final ContextKey<Float> HealthKey = new ContextKey<>(Identifier.fromNamespaceAndPath(NekoUI.MOD_ID, "entity_health_now"));
	public static final ContextKey<Float> MaxHealthKey = new ContextKey<>(Identifier.fromNamespaceAndPath(NekoUI.MOD_ID, "entity_health_max"));


	public static void render(LivingEntity livingEntity, LivingEntityRenderState renderState, LivingEntityRenderer<LivingEntity, ?, ?> renderer, SubmitNodeCollector submitNodeCollector, PoseStack poseStack) {
		HealthBarData healthBarData = HealthBarConfig.I.fetch(healthBarData1 -> healthBarData1, null);
		if (healthBarData != null && healthBarData.enable()) {
			Minecraft minecraft = Minecraft.getInstance();
			if (minecraft.player != null && (healthBarData.renderOnlyView() && ClientEntityHelper.checkView(minecraft, livingEntity))) {
				if (livingEntity.distanceTo(minecraft.player) > healthBarData.renderDistance()) return;
				Camera camera = minecraft.getEntityRenderDispatcher().camera;
				if (camera == null) return;
				Quaternionf rotation = camera.rotation();//.cameraOrientation();
				if (healthBarData.renderHealthBar()) {
					float y = livingEntity.getBbHeight() + healthBarData.renderTop();
					int h = Math.max((int) (livingEntity.getHealth() / livingEntity.getMaxHealth() * 128), 0);
					poseStack.pushPose();
					poseStack.translate(0, y, 0);
					poseStack.rotate(rotation);
					poseStack.rotate(Axis.YP.rotationDegrees(180));
					poseStack.pushPose();
					poseStack.scale(-0.0125F, -0.005F, 0.0125F);


					submitNodeCollector.submitCustomGeometry(poseStack, HBRT, (pose, vertexConsumer) -> {

						RenderSupport.image(vertexConsumer, pose.pose(), -64, 0,
								0, 0,
								128, 16,
								128, 32,
								0, renderState.lightCoords);
						RenderSupport.image(vertexConsumer, pose.pose(), -64, 0,
								0, 16,
								Math.min(h, 128), 16,
								128, 32,
								0, renderState.lightCoords);

						/*if (healthBarData.renderHealthBarText()) {
							String txt = _FormatToString.numberToString(livingEntity.getHealth()) + "/" + _FormatToString.numberToString(livingEntity.getMaxHealth());
							minecraft.font.prepareText(FormattedCharSequence.forward(txt,Style.EMPTY), -(float) minecraft.font.width(txt) / 2, 16 - (float) minecraft.font.lineHeight / 2, 0xFF000000, false,true, 0).visit(new Font.GlyphVisitor() {
								@Override
								public void acceptRenderable(TextRenderable renderable) {
									pose.scale(1.5F,1.5F,1.5F);
									renderable.renderType(Font.DisplayMode.NORMAL);
									renderable.render(pose.pose(), vertexConsumer, renderState.lightCoords, false);
								}
							});
						}*/
					});
					poseStack.popPose();
					poseStack.scale(-0.0125F, -0.01F, 0.0125F);
					if (healthBarData.renderHealthBarText()) {
						String txt = _FormatToString.numberToString(livingEntity.getHealth()) + "/" + _FormatToString.numberToString(livingEntity.getMaxHealth());
						submitNodeCollector.submitText(poseStack, -(float) minecraft.font.width(txt) / 2, 16 - (float) minecraft.font.lineHeight / 2, FormattedCharSequence.forward(txt, Style.EMPTY), false, Font.DisplayMode.SEE_THROUGH, renderState.lightCoords, healthBarData.tempColor(), 0, 0);
					}
					poseStack.popPose();
				}
				if (healthBarData.renderEffect()) {
					float lY = livingEntity.getBbHeight() / 2 + 0.16f;
					poseStack.pushPose();
					poseStack.translate(0.0, lY, 0.0);
					rotation.x = 0;
					rotation.z = 0;
					poseStack.rotate(rotation);
					poseStack.rotate(Axis.YP.rotationDegrees(180));
					poseStack.scale(-0.025F, -0.025F, 0.025F);
					draw(livingEntity, submitNodeCollector, poseStack, minecraft, renderState.lightCoords, healthBarData);
					poseStack.popPose();
				}
			}
		}

	}


	public static boolean checkView(LocalPlayer localPlayer, LivingEntity entity) {
		Vec3 vec3 = localPlayer.getViewVector(1.0F).normalize();
		Vec3 vec31 = new Vec3(entity.getX() - localPlayer.getX(), entity.getEyeY() - localPlayer.getEyeY(), entity.getZ() - localPlayer.getZ());
		double d0 = vec31.length();
		vec31 = vec31.normalize();
		double d1 = vec3.dot(vec31);
		return d1 > 1.0 - 0.025 / d0 && localPlayer.hasLineOfSight(entity);
	}


	private static double rotationAngle = 0;

	public static double getAngle(HealthBarData healthBarData) {
		if (healthBarData.effectImageRotationAngle() == 0) {
			return 0;
		}
		rotationAngle += Math.PI / healthBarData.effectImageRotationAngle();
		if (rotationAngle >= _MathCDT.TWICE_PI) {
			rotationAngle = 0.0;
		}
		return rotationAngle;
	}

	private static void draw(LivingEntity entity, SubmitNodeCollector multiBufferSource, PoseStack poseStack, Minecraft minecraft, int packedLight, HealthBarData healthBarData) {
		Collection<MobEffectInstance> effects = entity.getActiveEffects();
		if (effects.isEmpty()) {
			return;
		}
        /*
        RenderSystem.enableDepthTest();
        RenderSystem.defaultBlendFunc();

         */
		//GlState.enableBlend(true);
		/* TODO

		 */
		//GlStateManager._enableDepthTest();

		int[] i = new int[]{0};
		List<Point2D.Double> pointPoss = UniformCircleDistribution.distributePoints(entity.getBbWidth() * 40, effects.size(), getAngle(healthBarData));
		effects.forEach(mobEffectInstance -> {
			if (healthBarData.effectRenderImage()) {
				Point2D.Double point = pointPoss.get(i[0]);
				poseStack.pushPose();
				poseStack.translate(point.x - 16, 0, point.y);
				Identifier icon = getIcon(mobEffectInstance);
				//RenderSystem.setShaderTexture(0, icon);
                /*
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();

                 */
				//RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
				multiBufferSource.submitCustomGeometry(poseStack, RenderTypes.text(icon), (pose, vertexConsumer) -> RenderSupport.image(vertexConsumer, poseStack.last().pose(), 0, 0,
						0, 0,
						16, 16,
						16, 16,
						0, packedLight));


				//GuiGraphics guiGraphics = new GuiGraphics(minecraft,new GuiRenderState());
				//guiGraphics.pose().mul(poseStack.last().pose());
			} else {
				Component name = getName(mobEffectInstance);
				multiBufferSource.submitText(poseStack, -(float) minecraft.font.width(name) / 2, 16 - (float) minecraft.font.lineHeight / 2, FormattedCharSequence.forward(name.getString(), Style.EMPTY), false, Font.DisplayMode.NORMAL, packedLight, healthBarData.tempColor(), 0, 0);
				/*
				MultiBufferSource.BufferSource bufferSource = minecraft.renderBuffers().bufferSource();
				minecraft.font.drawInBatch(getName(mobEffectInstance), 0, 0, -0xff000000, false, poseStack.last().pose(), bufferSource, Font.DisplayMode.NORMAL, 0, packedLight);

				 */
			}
			poseStack.popPose();
			i[0]++;
		});
		//GlStateManager._disableBlend();
		//GlStateManager._disableDepthTest();
		//RenderSystem.setShaderColor(1.0F,1.0F,1.0F,1.0F);
	}

	public static Identifier getReg(MobEffectInstance m) {
		return BuiltInRegistries.MOB_EFFECT.getKey(m.getEffect().value());
	}

	public static Identifier getIcon(MobEffectInstance m) {
		return getIcon(getReg(m));
	}

	public static Identifier getIcon(Identifier res) {
		return Identifier.tryBuild(res.getNamespace(), "textures/mob_effect/" + res.getPath() + ".png");
	}

	public static Component getName(Identifier res) {
		return Component.translatable("effect." + res.getNamespace() + "." + res.getPath());
	}

	public static Component getName(MobEffectInstance effectInstance) {
		return getName(getReg(effectInstance));
	}

}
