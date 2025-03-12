package bluper.mouseless;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.MinecraftForge;

public interface Proxy {

  class Common implements Proxy {

    @Override
    public void preInit(FMLPreInitializationEvent event) {
    }

    @Override
    public void init(FMLInitializationEvent event) {
    }

    @Override
    public void postInit(FMLPostInitializationEvent event) {
    }

  }

  class Client extends Common {

    @Override
    public void preInit(FMLPreInitializationEvent event) {
      KeybindHandler.init();
    }

    @Override
    public void init(FMLInitializationEvent event) {
      KeybindHandler handler = new KeybindHandler();
      MinecraftForge.EVENT_BUS.register(handler);
      FMLCommonHandler.instance().bus().register(handler);
    }

  }

  class Server extends Common {

  }

  void preInit(FMLPreInitializationEvent event);
  void init(FMLInitializationEvent event);
  void postInit(FMLPostInitializationEvent event);
}
