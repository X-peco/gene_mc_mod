package good.modid.block;

import good.modid.item.ModItems;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemConvertible;

public class SoybeanCropBlock extends CropBlock {
    public SoybeanCropBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected ItemConvertible getSeedsItem() {
        return ModItems.SOYBEAN_SEEDS;
    }
}
