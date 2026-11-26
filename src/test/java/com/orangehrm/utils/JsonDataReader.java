package com.orangehrm.utils;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

/** Loads rows from testdata.json (using Gson) for TestNG DataProviders. */
public final class JsonDataReader {

    private static final Gson GSON = new Gson();
    private static final Type ROW_LIST = new TypeToken<List<Map<String, String>>>() { }.getType();
    private static final com.google.gson.JsonObject ROOT = load();

    private JsonDataReader() {
    }

    private static com.google.gson.JsonObject load() {
        try (InputStream in = JsonDataReader.class.getClassLoader().getResourceAsStream("testdata.json")) {
            if (in == null) {
                throw new IllegalStateException("testdata.json not found on classpath");
            }
            return GSON.fromJson(new InputStreamReader(in, StandardCharsets.UTF_8),
                    com.google.gson.JsonObject.class);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read testdata.json", e);
        }
    }

    /** Returns each JSON object under the given key as one row of values, in the order of {@code fields}. */
    public static Object[][] rows(String key, String... fields) {
        JsonElement el = ROOT.get(key);
        if (el == null || !el.isJsonArray()) {
            throw new IllegalArgumentException("No array named '" + key + "' in testdata.json");
        }
        JsonArray arr = el.getAsJsonArray();
        List<Map<String, String>> list = GSON.fromJson(arr, ROW_LIST);
        Object[][] data = new Object[list.size()][fields.length];
        for (int i = 0; i < list.size(); i++) {
            for (int j = 0; j < fields.length; j++) {
                data[i][j] = list.get(i).get(fields[j]);
            }
        }
        return data;
    }
}
