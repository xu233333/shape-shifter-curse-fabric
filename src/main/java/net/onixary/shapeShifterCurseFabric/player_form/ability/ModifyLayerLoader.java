package net.onixary.shapeShifterCurseFabric.player_form.ability;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.onixary.shapeShifterCurseFabric.ShapeShifterCurseFabric;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ModifyLayerLoader implements SimpleSynchronousResourceReloadListener {
    @Override
    public Identifier getFabricId() {
        return ShapeShifterCurseFabric.identifier("ssc_modify_layer");
    }

    @Override
    public void reload(ResourceManager manager) {
        RegModifyLayers.layersDP.clear();
        Map<Identifier, List<NormalModifyLayer>> rawLayerMap = new HashMap<>();
        manager.findResources("ssc_modify_layer", identifier -> identifier.getPath().endsWith(".json")).forEach((identifier, resource) -> {
            // shape-shifter-curse:ssc_modify_layer/example.json -> shape-shifter-curse:example
            Identifier layerID = new Identifier(identifier.getNamespace(), identifier.getPath().replace(".json", "").substring(17));
            JsonObject layerData;
            try {
                layerData = JsonParser.parseString(new String(resource.getInputStream().readAllBytes())).getAsJsonObject();
            } catch (IOException e) {
                ShapeShifterCurseFabric.LOGGER.error("Failed to load modify layer data for " + layerID);
                return;
            }
            try {
                NormalModifyLayer layer = NormalModifyLayer.loadFormJson_STATIC(layerID, layerData);
                rawLayerMap.computeIfAbsent(layer.id, id -> new ArrayList<>()).add(layer);
            } catch (Exception e) {
                ShapeShifterCurseFabric.LOGGER.error("Failed to load modify layer data for " + layerID);
                return;
            }
        });
        for (Map.Entry<Identifier, List<NormalModifyLayer>> entry : rawLayerMap.entrySet()) {
            Identifier layerID = entry.getKey();
            List<NormalModifyLayer> layers = entry.getValue();
            NormalModifyLayer nowLayer = new NormalModifyLayer(layerID);
            int nowPriority = nowLayer.priority;
            for (NormalModifyLayer layer : layers) {
                if (layer.override && layer.priority > nowPriority) {
                    nowLayer = layer;
                    nowPriority = layer.priority;
                }
            }
            for (NormalModifyLayer layer : layers) {
                if (!layer.override && layer.priority >= nowPriority) {
                    nowLayer.applyNonOverride(layer);
                }
            }
            RegModifyLayers.layersDP.put(layerID, nowLayer);
        }
    }
}
