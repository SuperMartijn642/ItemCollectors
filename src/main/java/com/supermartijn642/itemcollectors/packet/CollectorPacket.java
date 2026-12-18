package com.supermartijn642.itemcollectors.packet;

import com.supermartijn642.core.network.BlockEntityBasePacket;
import com.supermartijn642.core.network.PacketContext;
import com.supermartijn642.itemcollectors.CollectorBlockEntity;
import com.supermartijn642.itemcollectors.screen.AdvancedCollectorContainer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

public abstract class CollectorPacket extends BlockEntityBasePacket<CollectorBlockEntity> {

    public CollectorPacket(){
    }

    public CollectorPacket(BlockPos pos){
        super(pos);
    }

    @Override
    protected void handle(BlockPos pos, PacketContext context){
        Player player = context.getSendingPlayer();
        if(player == null)
            return;

        // Get the collector in the player's own level
        Level level = player.level();
        if(!level.isLoaded(pos))
            return;
        BlockEntity entity = level.getBlockEntity(pos);
        if(!(entity instanceof CollectorBlockEntity collector))
            return;

        // Check the player has the collector open or is close enough
        if(collector.hasFilter()){
            if(!(player.containerMenu instanceof AdvancedCollectorContainer container) || !container.getCollectorPosition().equals(pos))
                return;
        }else if(this.requiresFilter() || player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > 64)
            return;

        this.handle(collector, context);
    }

    protected boolean requiresFilter(){
        return false;
    }
}
