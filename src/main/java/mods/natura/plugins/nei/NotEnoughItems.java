package mods.natura.plugins.nei;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import codechicken.nei.api.API;
import codechicken.nei.recipe.DefaultOverlayHandler;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.relauncher.Side;
import mods.natura.common.NContent;
import mods.natura.common.PHNatura;
import mods.natura.gui.WorkbenchGui;
import mods.natura.items.BowlStew;
import mods.natura.plugins.Mods;

public class NotEnoughItems {

    // NEI builds before 2.9.3-GTNH have no collapsible item groups (NotEnoughItems #1113).
    private static final boolean HAS_COLLAPSIBLE_GROUPS = hasCollapsibleGroups();

    public static void registerNEICompat() {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
            API.registerGuiOverlay(WorkbenchGui.class, "crafting");
            API.registerGuiOverlayHandler(WorkbenchGui.class, new DefaultOverlayHandler(), "crafting");
            API.hideItem(new ItemStack(NContent.crops));
            if (PHNatura.enableWoodenDoors) {
                API.hideItem(new ItemStack(NContent.redwoodDoor));
                API.hideItem(new ItemStack(NContent.eucalyptusDoor));
                API.hideItem(new ItemStack(NContent.hopseedDoor));
                API.hideItem(new ItemStack(NContent.sakuraDoor));
                API.hideItem(new ItemStack(NContent.ghostDoor));
                API.hideItem(new ItemStack(NContent.bloodDoor));
                API.hideItem(new ItemStack(NContent.redwoodBarkDoor));
            }
            if (!Mods.DREAMCRAFT.isModLoaded() && HAS_COLLAPSIBLE_GROUPS) registerCollapsibleGroups();
        }
    }

    private static void registerCollapsibleGroups() {
        final List<ItemStack> bowls = new ArrayList<>();
        bowls.add(new ItemStack(Items.bowl));
        NContent.bowlEmpty.getSubItems(NContent.bowlEmpty, null, bowls);
        API.addCollapsibleGroup(bowls);

        final List<ItemStack> stews = new ArrayList<>();
        NContent.bowlStew.getSubItems(NContent.bowlStew, null, stews);

        final List<ItemStack> mushroomStews = new ArrayList<>();
        mushroomStews.add(new ItemStack(Items.mushroom_stew));
        final List<ItemStack> glowshroomStews = new ArrayList<>();
        for (ItemStack stew : stews) {
            if (stew.getItemDamage() / BowlStew.VARIANTS_PER_STEW == BowlStew.GLOWSHROOM_STEW)
                glowshroomStews.add(stew);
            else mushroomStews.add(stew);
        }
        API.addCollapsibleGroup(mushroomStews);
        API.addCollapsibleGroup(glowshroomStews);
    }

    private static boolean hasCollapsibleGroups() {
        try {
            API.class.getMethod("addCollapsibleGroup", Iterable.class);
            return true;
        } catch (NoSuchMethodException e) {
            return false;
        }
    }
}
