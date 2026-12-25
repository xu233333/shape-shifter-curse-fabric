package net.onixary.shapeShifterCurseFabric.player_form.ability;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.onixary.shapeShifterCurseFabric.ShapeShifterCurseFabric;
import net.onixary.shapeShifterCurseFabric.player_form.IForm;
import net.onixary.shapeShifterCurseFabric.player_form.utils.FormUtils;

public class PerkModifyLayer implements IModifyLayer {
    public static final Identifier ID = ShapeShifterCurseFabric.identifier("perk");
    public static final PerkModifyLayer INSTANCE = new PerkModifyLayer();

    @Override
    public void modify(PowerCalcContext context, PlayerEntity player) {
        IForm form = FormUtils.getPlayerForm(player);
        // 读取Perk列表 逐个应用ModifyLayer 由于需要改Perk逻辑 先TODO
    }

    public static void mountEvents() {
        PlayerAbilityUtils.MODIFY_LAYER_ADD_STAGE.register(PlayerAbilityUtils.ON_PHASE, ((context, player) -> {
            context.addLayer(INSTANCE, ID, 2000);
        }));
    }
}
