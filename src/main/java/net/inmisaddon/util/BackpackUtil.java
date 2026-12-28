package net.inmisaddon.util;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import draylar.inmis.Inmis;
import draylar.inmis.item.BackpackItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.inmisaddon.model.BabyBackpackModel;
import net.inmisaddon.model.BackpackModel;
import net.neoforged.fml.ModList;

public class BackpackUtil {

    private static final int DEFAULT_UNDYED_COLOR = 9723195;

    private static BackpackModel backpackModel;
    private static BabyBackpackModel babyBackpackModel;
    private static Boolean firstPersonLoaded;

    private BackpackUtil() {
    }

    // Models are baked lazily on first render, never at class-load time.
    private static BackpackModel backpackModel() {
        if (backpackModel == null) {
            backpackModel = new BackpackModel(BackpackModel.getTexturedModelData().bakeRoot());
        }
        return backpackModel;
    }

    private static BabyBackpackModel babyBackpackModel() {
        if (babyBackpackModel == null) {
            babyBackpackModel = new BabyBackpackModel(BabyBackpackModel.getTexturedModelData().bakeRoot());
        }
        return babyBackpackModel;
    }

    public static boolean isFirstPersonLoaded() {
        if (firstPersonLoaded == null) {
            ModList modList = ModList.get();
            if (modList == null) {
                return false;
            }
            firstPersonLoaded = modList.isLoaded("firstperson");
        }
        return firstPersonLoaded;
    }

    /**
     * Renders the addon's 3D backpack on the body of a player model.
     *
     * @return {@code true} if the stack was a backpack and the caller should cancel its own rendering.
     */
    public static boolean renderBackpack(HumanoidModel<?> bodyModel, PoseStack poseStack, MultiBufferSource bufferSource, int light, ItemStack stack) {
        if (!(stack.getItem() instanceof BackpackItem backpackItem)) {
            return false;
        }
        Minecraft client = Minecraft.getInstance();
        if (isFirstPersonLoaded() && client.player != null && client.player.isLocalPlayer() && client.options.getCameraType().isFirstPerson() && client.player.isSwimming()) {
            return true;
        }

        poseStack.pushPose();
        ModelPart body = bodyModel.body;
        body.translateAndRotate(poseStack);
        poseStack.translate(0D, -0.9D, 0.2D);

        Model model = isBabyBackpack(stack) ? babyBackpackModel() : backpackModel();

        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath("inmisaddon", "textures/entity/" + BuiltInRegistries.ITEM.getKey(backpackItem).getPath() + ".png");
        VertexConsumer vertexConsumer = ItemRenderer.getFoilBuffer(bufferSource, model.renderType(texture), false, stack.hasFoil());

        int color = -1;
        if (stack.is(ItemTags.DYEABLE)) {
            DyedItemColor dyed = stack.get(DataComponents.DYED_COLOR);
            color = 0xFF000000 | (dyed != null ? dyed.rgb() : DEFAULT_UNDYED_COLOR);
        }
        model.renderToBuffer(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY, color);
        poseStack.popPose();
        return true;
    }

    private static boolean isBabyBackpack(ItemStack stack) {
        // Inmis.BACKPACKS is a list of Supplier<BackpackItem> on NeoForge, not of items (the Fabric build
        // this addon came from stored plain items there, which is what crashed with a ClassCastException).
        return !Inmis.BACKPACKS.isEmpty() && stack.is(Inmis.BACKPACKS.get(0).get());
    }
}
