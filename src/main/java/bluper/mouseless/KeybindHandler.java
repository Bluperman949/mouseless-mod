package bluper.mouseless;

import org.lwjgl.input.Keyboard;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.settings.KeyBinding;

public class KeybindHandler {
  public static KeyBinding
    bindUp    = new KeyBinding("Look up"   , Keyboard.KEY_I, "Mouseless"),
    bindLeft  = new KeyBinding("Look left" , Keyboard.KEY_J, "Mouseless"),
    bindDown  = new KeyBinding("Look down" , Keyboard.KEY_K, "Mouseless"),
    bindRight = new KeyBinding("Look right", Keyboard.KEY_L, "Mouseless");
  public static KeyBinding[] binds = {bindUp, bindLeft, bindDown, bindRight};
  private static Minecraft mc;

  public static void init() {
    for (KeyBinding b : binds)
      ClientRegistry.registerKeyBinding(b);
    mc = Minecraft.getMinecraft();
  }

  @SubscribeEvent
  public void onClientTick(TickEvent.ClientTickEvent event) {
    if (event.side != Side.CLIENT) return;
    EntityClientPlayerMP player = mc.thePlayer;
    float sensitivity = mc.gameSettings.mouseSensitivity * 10;
    if (bindUp.getIsKeyPressed())
      player.rotationPitch -= sensitivity;
    if (bindLeft.getIsKeyPressed())
      player.rotationYaw -= sensitivity;
    if (bindDown.getIsKeyPressed())
      player.rotationPitch += sensitivity;
    if (bindRight.getIsKeyPressed())
      player.rotationYaw += sensitivity;
  }
}
