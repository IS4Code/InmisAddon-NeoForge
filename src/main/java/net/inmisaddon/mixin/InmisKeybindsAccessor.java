package net.inmisaddon.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import draylar.inmis.client.InmisKeybinds;
import net.minecraft.client.KeyMapping;

@Mixin(InmisKeybinds.class)
public interface InmisKeybindsAccessor {

    @Accessor("OPEN_BACKPACK")
    static KeyMapping getOpenBackpackKeyBinding() {
        throw new AssertionError("This should not occur!");
    }
}
