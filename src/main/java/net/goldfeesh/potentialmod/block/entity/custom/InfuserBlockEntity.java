package net.goldfeesh.potentialmod.block.entity.custom;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.goldfeesh.potentialmod.block.entity.ModBlockEntities;
import net.goldfeesh.potentialmod.menu.custom.InfuserMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.ticks.ContainerSingleItem;
import org.jspecify.annotations.Nullable;

public class InfuserBlockEntity extends BlockEntity implements ContainerSingleItem.
        BlockContainerSingleItem, ExtendedMenuProvider<BlockPos> {

    public NonNullList<ItemStack> inventory = NonNullList.withSize(1, ItemStack.EMPTY);


    public InfuserBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.INFUSER_BE, worldPosition, blockState);
    }

    @Override
    public BlockEntity getContainerBlockEntity() {
        return this;
    }

    @Override
    public ItemStack getTheItem() {
      return inventory.get(0);
    }

    @Override
    public void setTheItem(ItemStack itemStack) {
    setChanged();
    inventory.set(0, itemStack.copyWithCount(1));
    }

    @Override
    public void clearContent() {
        inventory.set(0, ItemStack.EMPTY);
    }
    public void drops() {
        Containers.dropContents(this.level, this.worldPosition, this.inventory);
    }


    /*saving data, whyd we do this before sync but then put it before*/

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.inventory);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        ContainerHelper.loadAllItems(input, this.inventory);
    }



    /*menu stuff*/



    @Override
    public Component getDisplayName() {
        return Component.translatable("block.potentialmod.infuser");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new InfuserMenu(containerId, inventory, this);
    }


    /*sync methods or whatever idk what kapuenjoe is talking about since the start of this class*/

    @Override
    public void setChanged() {
        super.setChanged();
        if(!level.isClientSide()){
            level.sendBlockUpdated(worldPosition, this.getBlockState(), this.getBlockState(), 3);
        }
    }


    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public BlockPos getScreenOpeningData(ServerPlayer player) {
        return this.worldPosition;
    }

    //menu stuff

}
