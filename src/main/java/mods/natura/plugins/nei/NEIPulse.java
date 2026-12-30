package mods.natura.plugins.nei;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import mantle.pulsar.pulse.Handler;
import mantle.pulsar.pulse.Pulse;
import mods.natura.Natura;
import mods.natura.plugins.Mods;

@Pulse(id = "Natura NEI Compatibility", modsRequired = Mods.ModIDs.NOT_ENOUGH_ITEMS)
public class NEIPulse {

    @Handler
    public void init(FMLInitializationEvent evt) {
        if (FMLCommonHandler.instance().getSide().isServer()) return;

        try {
            Natura.logger.debug("[NEI] Registering Natura NEI plugin.");
            NotEnoughItems.registerNEICompat();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
