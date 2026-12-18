package com.supermartijn642.itemcollectors.packet;

import com.supermartijn642.core.network.PacketContext;
import com.supermartijn642.itemcollectors.CollectorBlockEntity;
import net.minecraft.util.math.BlockPos;

/**
 * Created 7/15/2020 by SuperMartijn642
 */
public class PacketToggleDurability extends CollectorPacket {

    public PacketToggleDurability(){
    }

    public PacketToggleDurability(BlockPos pos){
        super(pos);
    }

    @Override
    protected void handle(CollectorBlockEntity entity, PacketContext context){
        entity.toggleFilterDurability();
    }

    @Override
    protected boolean requiresFilter(){
        return true;
    }
}
