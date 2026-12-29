package net.blay09.mods.kuma.fabric.mixin;

import net.blay09.mods.kuma.ManagedKeyMappingRegistry;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public class KeyboardHandlerMixin {

    @Final
    @Shadow
    private Minecraft minecraft;

    @Inject(method = "keyPress(JILnet/minecraft/client/input/KeyEvent;)V", at = @At("HEAD"), cancellable = true)
    public void keyPress(long handle, int action, KeyEvent event, CallbackInfo callbackInfo) {
        if (handle == minecraft.getWindow().handle()
                && minecraft.gui.screen() == null
                && ManagedKeyMappingRegistry.handleWorldKey(action, event)) {
            callbackInfo.cancel();
        }
    }

}
