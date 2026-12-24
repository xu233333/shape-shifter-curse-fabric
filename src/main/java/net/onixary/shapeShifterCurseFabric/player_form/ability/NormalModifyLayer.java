package net.onixary.shapeShifterCurseFabric.player_form.ability;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;

public class NormalModifyLayer implements IModifyLayer {
    protected Identifier id = null;
    protected final HashMap<Identifier, Integer> powerMap = new HashMap<>();
    protected int priority = Integer.MIN_VALUE;
    protected boolean override = true;

    private NormalModifyLayer() {
        this(null);
    };

    public NormalModifyLayer(@NotNull Identifier id) {
        this.id = id;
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

    public void loadFormJson(@NotNull Identifier idFromLoader, @NotNull JsonObject json) throws JsonParseException {
        if (!json.has("data")) throw new JsonParseException("data is not found");
        powerMap.clear();  // 其实理论上不用写这个
        for (String id : json.get("data").getAsJsonObject().keySet()) {
            powerMap.put(new Identifier(id), json.get("data").getAsJsonObject().get(id).getAsInt());
        }
        priority = json.has("priority") ? json.get("priority").getAsInt() : 0;
        override = json.has("override") ? json.get("override").getAsBoolean() : true;
        id = json.has("id") ? new Identifier(json.get("id").getAsString()) : idFromLoader;
    }

    public static NormalModifyLayer loadFormJson_STATIC(@NotNull Identifier idFromLoader, JsonObject json) throws JsonParseException {
        NormalModifyLayer layer = new NormalModifyLayer();
        layer.loadFormJson(idFromLoader, json);
        return layer;
    }

    public void applyNonOverride(NormalModifyLayer other) {
        for (Identifier id : other.powerMap.keySet()) {
            powerMap.put(id, powerMap.getOrDefault(id, 0) + other.powerMap.get(id));
        }
    }
}
