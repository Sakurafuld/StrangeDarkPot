package com.sakurafuld.strangedarkpot.content.strangedarkpot;

import com.sakurafuld.strangedarkpot.StrangeCommonConfig;
import com.sakurafuld.strangedarkpot.content.StrangeBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.IEnergyStorage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

public class StrangeDarkPotBlockEntity extends BlockEntity {
    private final Capacitor storage = new Capacitor();
    private LazyOptional<IEnergyStorage> capability = LazyOptional.of(() -> this.storage);

    public StrangeDarkPotBlockEntity(BlockPos pPos, BlockState pBlockState) {
        super(StrangeBlockEntities.STRANGE_DARK_POT.get(), pPos, pBlockState);
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        if (!level.isClientSide() && this.storage.getEnergyStored() >= StrangeCommonConfig.REQUIRED.get()) {
            Consumer<StrangeDarkPotBlockEntity> handler = StrangeDarkPotHandler.makeStrange(level.getRandom());
            if (handler != null) {
                this.storage.consume();
                handler.accept(this);
                level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1, 0.4f + level.getRandom().nextFloat() * 0.2f);
            }
        }
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        return cap == ForgeCapabilities.ENERGY ? this.capability.cast() : super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        this.capability.invalidate();
    }

    @Override
    public void reviveCaps() {
        super.reviveCaps();
        this.capability = LazyOptional.of(() -> this.storage);
    }

    @Override
    protected void saveAdditional(CompoundTag pTag) {
        super.saveAdditional(pTag);
        pTag.putInt("Energy", this.storage.getEnergyStored());
    }

    @Override
    public void load(CompoundTag pTag) {
        super.load(pTag);
        this.storage.energy = pTag.getInt("Energy");
    }

    static class Capacitor implements IEnergyStorage {
        private int energy = 0;

        @Override
        public int receiveEnergy(int maxReceive, boolean simulate) {
            int received = Math.min(this.getMaxEnergyStored() - this.getEnergyStored(), maxReceive);
            if (!simulate) {
                this.energy += received;
            }
            return received;
        }

        @Override
        public int extractEnergy(int maxExtract, boolean simulate) {
            return 0;
        }

        @Override
        public int getEnergyStored() {
            return this.energy;
        }

        @Override
        public int getMaxEnergyStored() {
            return StrangeCommonConfig.REQUIRED.get();
        }

        @Override
        public boolean canExtract() {
            return false;
        }

        @Override
        public boolean canReceive() {
            return true;
        }

        private void consume() {
            this.energy = Math.max(0, this.energy - StrangeCommonConfig.REQUIRED.get());
        }
    }
}
