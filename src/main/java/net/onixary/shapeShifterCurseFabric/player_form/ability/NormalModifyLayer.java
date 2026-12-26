package net.onixary.shapeShifterCurseFabric.player_form.ability;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.onixary.shapeShifterCurseFabric.util.util.PriorityLoadableData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;

public class NormalModifyLayer implements IModifyLayer, PriorityLoadableData<NormalModifyLayer> {
    protected Identifier id = null;
    protected int priority = Integer.MIN_VALUE;
    protected boolean override = true;

    public Identifier getID() { return id; }

    public int getPriority() { return priority; }

    public boolean isOverride() { return override; }

    public void setID(Identifier id) { this.id = id; }

    public void setPriority(int priority, boolean setDefault) throws JsonParseException {
        if (setDefault) this.priority = 0;
        else this.priority = priority;
    }

    public void setOverride(boolean override, boolean setDefault) throws JsonParseException {
        if (setDefault) this.override = true;
        else this.override = override;
    }

    // 上面之后写差不多的可以直接CV 下面的复制后得改

    protected final HashMap<Identifier, Integer> powerMap = new HashMap<>();

    @Override
    public NormalModifyLayer createBase(@Nullable Identifier id) {
        NormalModifyLayer layer = new NormalModifyLayer();
        layer.id = id;
        return layer;
    }

    @Override
    public void modify(PowerCalcContext context, PlayerEntity player) {
        for (Identifier id : powerMap.keySet()) {
            context.powerMap.put(id, powerMap.get(id) + context.powerMap.getOrDefault(id, 0));
        }
    }

    /*
    {
        "id": "shape-shifter-curse:example",
        "data": {
            "shape-shifter-curse:no_render_arm": 1,
            "shape-shifter-curse:form_meat_food_down": -1
        },
        "priority": 0,
        "override": false
    }
     */

    public void loadData(@NotNull JsonObject json) throws JsonParseException {
        if (!json.has("data")) throw new JsonParseException("data is not found");
        powerMap.clear();  // 其实理论上不用写这个
        for (String id : json.get("data").getAsJsonObject().keySet()) {
            powerMap.put(new Identifier(id), json.get("data").getAsJsonObject().get(id).getAsInt());
        }
    }

    public void applyNonOverride(NormalModifyLayer other) {
        for (Identifier id : other.powerMap.keySet()) {
            powerMap.put(id, powerMap.getOrDefault(id, 0) + other.powerMap.get(id));
        }
    }
}
