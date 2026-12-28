package mods.natura.blocks.crops;

import net.minecraft.block.Block;
import net.minecraft.block.BlockVine;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.util.DamageSource;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import mods.natura.Natura;
import mods.natura.common.NaturaTab;

public class ThornVines extends BlockVine {

    public ThornVines() {
        super();
        this.setCreativeTab(NaturaTab.tab);
        setHardness(1.0F);
        setStepSound(soundTypeGrass);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public int getBlockColor() {
        return 0xFFFFFF;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public int getRenderColor(int par1) {
        return 0xFFFFFF;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(IBlockAccess blockAccess, int x, int y, int z) {
        return 0xFFFFFF;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister iconRegister) {
        this.blockIcon = iconRegister.registerIcon("natura:thornvine");
    }

    @Override
    public void onNeighborBlockChange(World world, int x, int y, int z, Block neighbor) {
        if (world.isRemote || canPlaceBlockOnSide(world, x, y, z, 1)) {
            return;
        }

        int previousMeta = world.getBlockMetadata(x, y, z);
        super.onNeighborBlockChange(world, x, y, z, neighbor);
        if (world.getBlock(x, y, z) == this && world.getBlockMetadata(x, y, z) != previousMeta
                && world.getBlock(x, y - 1, z) == this) {
            onNeighborBlockChange(world, x, y - 1, z, this);
        }
    }

    @Override
    public void onEntityCollidedWithBlock(World world, int x, int y, int z, Entity entity) {
        // entity.motionY *= 1.5D;
        if (!(entity instanceof EntityItem) && !(entity instanceof EntityGhast) && Natura.random.nextInt(30) == 0) {
            DamageSource source = Natura.random.nextBoolean() ? DamageSource.cactus : DamageSource.lava;
            entity.attackEntityFrom(source, 1);
        }
    }

    /*
     * public int onBlockPlaced(World world, int par2, int par3, int par4, int par5, float par6, float par7, float par8,
     * int par9) { return 15; }
     */

}
