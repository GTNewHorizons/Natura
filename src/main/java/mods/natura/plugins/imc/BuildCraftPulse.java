package mods.natura.plugins.imc;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLInterModComms;
import mantle.pulsar.pulse.Handler;
import mantle.pulsar.pulse.Pulse;
import mods.natura.common.NContent;
import mods.natura.common.PHNatura;
import mods.natura.plugins.Mods;

@Pulse(id = "Natura BuildCraft Compatibility", modsRequired = Mods.ModIDs.BUILDCRAFT_TRANSPORT)
public class BuildCraftPulse {

    @Handler
    public void init(FMLInitializationEvent evt) {
        if (PHNatura.enableNetherBerryBushes) {
            for (int i = 0; i < 4; i++) {
                addFacade(NContent.netherBerryBush, i);
            }
        }
        if (PHNatura.enableBerryBushes) {
            for (int i = 0; i < 4; i++) {
                addFacade(NContent.berryBush, i);
            }
        }
        addFacade(NContent.saguaro, 0);
    }

    private void addFacade(Block b, int meta) {
        FMLInterModComms.sendMessage(Mods.BUILDCRAFT_TRANSPORT.ID, "add-facade", new ItemStack(b, 1, meta));
    }
}
