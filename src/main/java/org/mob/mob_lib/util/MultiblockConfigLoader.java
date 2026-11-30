package org.mob.mob_lib.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.loading.FMLPaths;

import java.io.File;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class MultiblockConfigLoader {

    public static MultiblockPattern loadFromConfig(String mod, String fileName) {
        MultiblockPattern.Builder builder = MultiblockPattern.builder();

        Path configDir = FMLPaths.CONFIGDIR.get().resolve(mod);
        File file = configDir.resolve(fileName).toFile();

        try {
            if (!Files.exists(configDir)) {
                Files.createDirectories(configDir);
            }

            if (!file.exists()) {
                throw new RuntimeException("Missing required blueprint! Place " + fileName + " in " + configDir);
            }

            try (FileReader reader = new FileReader(file)) {
                JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
                JsonObject layout = json.getAsJsonObject("layout");

                // Parse layers
                JsonArray layersArray = layout.getAsJsonArray("layers");
                for (JsonElement layerElement : layersArray) {
                    JsonArray rowArray = layerElement.getAsJsonArray();
                    String[] rowStrings = new String[rowArray.size()];

                    for (int r = 0; r < rowArray.size(); r++) {
                        rowStrings[r] = rowArray.get(r).getAsString();
                    }
                    builder.layer(rowStrings);
                }

                // Parse the 'key' dictionary
                JsonObject keyObj = layout.getAsJsonObject("key");
                for (Map.Entry<String, JsonElement> entry : keyObj.entrySet()) {
                    String keyStr = entry.getKey();
                    if (keyStr.isEmpty()) {
                        continue;
                    }
                    char character = keyStr.charAt(0);
                    String blockId = entry.getValue().getAsJsonObject().get("block").getAsString();

                    ResourceLocation res = ResourceLocation.parse(blockId);

                    // BuiltInRegistries.BLOCK is a DefaultedRegistry<Block>, defaulting to Blocks.AIR if absent
                    Block block = BuiltInRegistries.BLOCK.get(res);
                    if (block != Blocks.AIR || "minecraft:air".equals(blockId)) {
                        builder.where(character,
                                state -> state.is(block),
                                block.defaultBlockState()
                        );
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return builder.build();
    }
}