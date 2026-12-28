package net.inmisaddon.mixin;

import org.spongepowered.asm.mixin.Mixin;

import draylar.inmis.ui.BackpackHandledScreen;
import draylar.inmis.ui.BackpackScreenHandler;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

/** Pressing the "open backpack" key while the backpack screen is open closes it. */
@Mixin(BackpackHandledScreen.class)
public abstract class BackpackHandledScreenMixin extends AbstractContainerScreen<BackpackScreenHandler> {

    public BackpackHandledScreenMixin(BackpackScreenHandler menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (InmisKeybindsAccessor.getOpenBackpackKeyBinding().matches(keyCode, scanCode)) {
            this.onClose();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
