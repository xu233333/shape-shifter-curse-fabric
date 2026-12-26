package net.onixary.shapeShifterCurseFabric.player_form.ability;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Pair;
import net.onixary.shapeShifterCurseFabric.ShapeShifterCurseFabric;
import net.onixary.shapeShifterCurseFabric.items.accessory.AccessoryItem;
import net.onixary.shapeShifterCurseFabric.player_form.IForm;
import net.onixary.shapeShifterCurseFabric.player_form.utils.FormUtils;
import net.onixary.shapeShifterCurseFabric.util.TrinketUtils;

import java.util.List;

public class AccessoryModifyLayer implements IModifyLayer {
    public static final Identifier ID = ShapeShifterCurseFabric.identifier("accessory");
    public static final AccessoryModifyLayer INSTANCE = new AccessoryModifyLayer();

    @Override
    public void modify(PowerCalcContext context, PlayerEntity player) {
        IForm form = FormUtils.getPlayerForm(player);
        List<Pair<AccessoryItem.SlotData, ItemStack>> allAccessory = TrinketUtils.getAllAccessory(player);
        for (Pair<AccessoryItem.SlotData, ItemStack> accessoryPair : allAccessory) {
            AccessoryItem.SlotData slot = accessoryPair.getLeft();
            ItemStack stack = accessoryPair.getRight();
            if (stack.getItem() instanceof TrinketUtils.CustomPowerTrinketInterface cpti) {

            } else {

            }
        }
    }

    public static void mountEvents() {
        PlayerAbilityUtils.MODIFY_LAYER_ADD_STAGE.register(PlayerAbilityUtils.ON_PHASE, ((context, player) -> {
            context.addLayer(INSTANCE, ID, 3000);
        }));
    }
}
