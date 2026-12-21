package mods.natura.plugins.minefactoryreloaded;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import mantle.pulsar.pulse.Handler;
import mantle.pulsar.pulse.Pulse;
import mods.natura.Natura;
import mods.natura.plugins.Mods;

@Pulse(id = "Natura MFR Compatibility", modsRequired = Mods.ModIDs.MINE_FACTORY_RELOADED)
public class MFRPulse {

    @Handler
    public void init(FMLInitializationEvent evt) {
        try {
            Natura.logger.debug("[MFR] Registering Natura trees/plants/crops with MFR Farming Registry.");
            MRFRegistering.registerWithMFR();
        } catch (Throwable t) {
            Natura.logger.warn("Something went wrong in Natura plugin MineFactoryReloaded.", t);
        }
    }
}
