package mods.natura.plugins.waila;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLInterModComms;
import mantle.pulsar.pulse.Handler;
import mantle.pulsar.pulse.Pulse;
import mods.natura.Natura;
import mods.natura.plugins.Mods;

@Pulse(id = "Natura Waila Compatibility", modsRequired = Mods.ModIDs.WAILA)
public class WailaPulse {

    @Handler
    public void init(FMLInitializationEvent evt) {
        Natura.logger.info("Waila detected.");
        FMLInterModComms
                .sendMessage(Mods.WAILA.ID, "register", "mods.natura.plugins.waila.WailaRegistrar.wailaCallback");
    }
}
