package com.supermartijn642.itemcollectors.packet;

import com.supermartijn642.core.network.BlockEntityBasePacket;
import com.supermartijn642.core.network.PacketContext;
import com.supermartijn642.itemcollectors.CollectorBlockEntity;
import com.supermartijn642.itemcollectors.screen.AdvancedCollectorContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public abstract class CollectorPacket extends BlockEntityBasePacket<CollectorBlockEntity> {

    public CollectorPacket(){
    }

    public CollectorPacket(BlockPos pos){
        super(pos);
    }

    @Override
    protected void handle(BlockPos pos, PacketContext context){
        EntityPlayer player = context.getPlayer();
        if(player == null)
            return;

        // Get the collector in the player's own level
        World level = player.world;
        if(!level.isBlockLoaded(pos))
            return;
        TileEntity entity = level.getTileEntity(pos);
        if(!(entity instanceof CollectorBlockEntity))
            return;
        CollectorBlockEntity collector = (CollectorBlockEntity)entity;

        // Check the player has the collector open or is close enough
        if(collector.hasFilter()){
            if(!(player.openContainer instanceof AdvancedCollectorContainer) || !((AdvancedCollectorContainer)player.openContainer).getCollectorPosition().equals(pos))
                return;
        }else if(this.requiresFilter() || player.getDistanceSq(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > 64)
            return;

        this.handle(collector, context);
    }

    protected boolean requiresFilter(){
        return false;
    }
}
