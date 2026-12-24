package dev.krcvillagers.mixin;

import com.kelco.kamenridercraft.item.base_items.NewBaseBlasterItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = NewBaseBlasterItem.class, remap = false)
public interface NewBlasterAccess {
    @Accessor("firingRate") int kv$rate();
    @Accessor("reloadTimePerShot") int kv$reloadPerShot();
    @Accessor("maxAmmo") int kv$ammo();
    @Accessor("drawTime") int kv$drawTime();
    @Accessor("drawTick") int kv$drawTick();
    @Accessor("drawTick") void kv$drawTick(int value);
    @Accessor("meterCost") int kv$meterCost();
    @Accessor("projectile") String kv$projectile();
}
