package net.inmisaddon.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.mojang.blaze3d.vertex.PoseStack;

import draylar.inmis.Inmis;
import draylar.inmis.client.CuriosBackpackRenderer;
import draylar.inmis.item.BackpackItem;
import net.inmisaddon.util.BackpackUtil;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;

/**
 * Replaces Inmis's flat item rendering of a backpack worn in a Curios slot (the NeoForge equivalent of
 * the Trinkets renderer on Fabric) with the addon's 3D model. Only applied when Curios is installed.
 */
@Mixin(CuriosBackpackRenderer.class)
public abstract class CuriosBackpackRendererMixin {

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private <T extends LivingEntity, M extends EntityModel<T>> void inmisaddon$render(ItemStack stack, SlotContext slotContext, PoseStack poseStack, RenderLayerParent<T, M> renderLayerParent,
            MultiBufferSource buffer, int light, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo info) {
        if (!Inmis.CONFIG.trinketRendering) {
            info.cancel();
            return;
        }
        // A backpack worn in the chest slot is already drawn by BackpackFeature; don't draw a second one.
        if (slotContext.entity().getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof BackpackItem) {
            info.cancel();
            return;
        }
        if (renderLayerParent.getModel() instanceof HumanoidModel<?> humanoidModel && BackpackUtil.renderBackpack(humanoidModel, poseStack, buffer, light, stack)) {
            info.cancel();
        }
    }
}
