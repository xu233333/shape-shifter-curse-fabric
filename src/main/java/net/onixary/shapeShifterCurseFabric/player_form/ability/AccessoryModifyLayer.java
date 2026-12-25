package net.onixary.shapeShifterCurseFabric.player_form.ability;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.onixary.shapeShifterCurseFabric.ShapeShifterCurseFabric;
import net.onixary.shapeShifterCurseFabric.player_form.IForm;
import net.onixary.shapeShifterCurseFabric.player_form.utils.FormUtils;

public class AccessoryModifyLayer implements IModifyLayer {
    public static final Identifier ID = ShapeShifterCurseFabric.identifier("accessory");
    public static final AccessoryModifyLayer INSTANCE = new AccessoryModifyLayer();

    @Override
    public void modify(PowerCalcContext context, PlayerEntity player) {
        IForm form = FormUtils.getPlayerForm(player);
        // 和Perk一样 而且未设计完成(准备所有修改能力的都用这套系统 旧方案顺带重构了) 还是TODO
    }

    public static void mountEvents() {
        PlayerAbilityUtils.MODIFY_LAYER_ADD_STAGE.register(PlayerAbilityUtils.ON_PHASE, ((context, player) -> {
            context.addLayer(INSTANCE, ID, 3000);
        }));
    }
}
