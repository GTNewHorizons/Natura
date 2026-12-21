package mods.natura.plugins;

import java.util.Locale;

import com.gtnewhorizon.gtnhlib.util.data.IMod;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.Optional;

@Optional.Interface(iface = "com.gtnewhorizon.gtnhlib.util.data.IMod", modid = Mods.ModIDs.GTNHLIB)
public enum Mods implements IMod {

    BIOMES_O_PLENTY(ModIDs.BIOMES_O_PLENTY),
    BUILDCRAFT_TRANSPORT(ModIDs.BUILDCRAFT_TRANSPORT),
    DREAMCRAFT(ModIDs.DREAMCRAFT),
    EXTRA_TIC(ModIDs.EXTRA_TIC),
    FORESTRY(ModIDs.FORESTRY),
    FORGE_MULTIPART(ModIDs.FORGE_MULTIPART),
    GTNHLIB(ModIDs.GTNHLIB),
    MANTLE(ModIDs.MANTLE),
    MINE_FACTORY_RELOADED(ModIDs.MINE_FACTORY_RELOADED),
    NATURA(ModIDs.NATURA),
    NOT_ENOUGH_ITEMS(ModIDs.NOT_ENOUGH_ITEMS),
    THAUMCRAFT(ModIDs.THAUMCRAFT),
    THERMAL_EXPANSION(ModIDs.THERMAL_EXPANSION),
    TINKERS_CONSTRUCT(ModIDs.TINKERS_CONSTRUCT),
    TREECAPITATOR(ModIDs.TREECAPITATOR),
    WAILA(ModIDs.WAILA);

    public final String ID;
    public final String resourceDomain;
    private boolean checked;
    private boolean modLoaded;

    Mods(final String ID) {
        this.ID = ID;
        this.resourceDomain = ID.toLowerCase(Locale.ENGLISH);
    }

    @Override
    public final boolean isModLoaded() {
        if (!this.checked) {
            this.modLoaded = Loader.isModLoaded(this.ID);
            this.checked = true;
        }
        return this.modLoaded;
    }

    @Override
    public String getID() {
        return this.ID;
    }

    @Override
    public String getResourceLocation() {
        return this.resourceDomain;
    }

    public static class ModIDs {

        public static final String BIOMES_O_PLENTY = "BiomesOPlenty";
        public static final String BUILDCRAFT_TRANSPORT = "BuildCraft|Transport";
        public static final String DREAMCRAFT = "dreamcraft";
        public static final String EXTRA_TIC = "ExtraTiC";
        public static final String FORESTRY = "Forestry";
        public static final String FORGE_MULTIPART = "ForgeMultipart";
        public static final String GTNHLIB = "gtnhlib";
        public static final String MANTLE = "Mantle";
        public static final String MINE_FACTORY_RELOADED = "MineFactoryReloaded";
        public static final String NATURA = "Natura";
        public static final String NOT_ENOUGH_ITEMS = "NotEnoughItems";
        public static final String THAUMCRAFT = "Thaumcraft";
        public static final String THERMAL_EXPANSION = "ThermalExpansion";
        public static final String TINKERS_CONSTRUCT = "TConstruct";
        public static final String TREECAPITATOR = "Treecapitator";
        public static final String WAILA = "Waila";
    }
}
