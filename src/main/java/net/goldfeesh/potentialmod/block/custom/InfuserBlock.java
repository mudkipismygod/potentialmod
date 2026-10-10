package net.goldfeesh.potentialmod.block.custom;

import com.mojang.serialization.MapCodec;
import net.goldfeesh.potentialmod.block.entity.custom.InfuserBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

//reotation imports

import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;



public class InfuserBlock extends BaseEntityBlock {


    public static final VoxelShape SHAPE = Block.box(0, 0, 0,16, 16, 16);
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;

    private static MapCodec<InfuserBlock> CODEC = simpleCodec(InfuserBlock::new);

    public InfuserBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new InfuserBlockEntity(worldPosition, blockState);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack destroyedWith) {

        if(level.getBlockEntity(pos) instanceof InfuserBlockEntity infuserBlockEntity){
            infuserBlockEntity.drops();
            level.updateNeighbourForOutputSignal(pos, this);
        }
        super.playerDestroy(level, player, pos, state, blockEntity, destroyedWith);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
     if(level.getBlockEntity(pos) instanceof InfuserBlockEntity infuserBlockEntity){

         if(player.isCrouching()){

        player.openMenu(infuserBlockEntity);
        return InteractionResult.SUCCESS;

         }

        boolean isInfuserEmpty = infuserBlockEntity.isEmpty();

        //Insert
        if(isInfuserEmpty && !itemStack.isEmpty()){
            infuserBlockEntity.setTheItem(itemStack);
            itemStack.shrink(1);

            level.playSound(player, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM , SoundSource.BLOCKS, 1f, 2f);
        }

         //Extract
        else if (!infuserBlockEntity.isEmpty()) {

         ItemStack stackInInfuser = infuserBlockEntity.getTheItem();
         infuserBlockEntity.clearContent();


        if (!player.getInventory().add(stackInInfuser)){
            player.drop(stackInInfuser, false);
        }
            level.playSound(player, pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 1f, 2f);



        }

     }

        return InteractionResult.SUCCESS;


    }

    //rotation stuffs
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }
}
