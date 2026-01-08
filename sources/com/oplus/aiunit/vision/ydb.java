package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.Expose;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.videoeditor.requestconverter.utils.TimeUtil;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* compiled from: JsonUtil.java */
/* loaded from: classes9.dex */
public final class ydb {

    /* renamed from: a  reason: collision with root package name */
    public static final Gson f12510a;

    /* compiled from: JsonUtil.java */
    /* loaded from: classes9.dex */
    public class a implements ExclusionStrategy {
        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipClass(Class<?> cls) {
            return false;
        }

        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipField(FieldAttributes fieldAttributes) {
            Expose expose = (Expose) fieldAttributes.getAnnotation(Expose.class);
            if (expose == null || expose.deserialize()) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: JsonUtil.java */
    /* loaded from: classes9.dex */
    public class b implements ExclusionStrategy {
        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipClass(Class<?> cls) {
            return false;
        }

        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipField(FieldAttributes fieldAttributes) {
            Expose expose = (Expose) fieldAttributes.getAnnotation(Expose.class);
            if (expose == null || expose.serialize()) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: JsonUtil.java */
    /* loaded from: classes9.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12511a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f12511a = iArr;
            try {
                iArr[JsonToken.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12511a[JsonToken.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12511a[JsonToken.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12511a[JsonToken.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12511a[JsonToken.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12511a[JsonToken.BEGIN_ARRAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setDateFormat(TimeUtil.FULL_FORMAT);
        gsonBuilder.serializeSpecialFloatingPointValues();
        gsonBuilder.addSerializationExclusionStrategy(new b()).addDeserializationExclusionStrategy(new a());
        f12510a = gsonBuilder.create();
    }

    public static <T> T a(InputStream inputStream, TypeToken<T> typeToken) {
        try {
            return (T) f12510a.fromJson(new InputStreamReader(inputStream, Charset.defaultCharset()), typeToken.getType());
        } catch (Exception e) {
            kg8.o("JsonUtil", "parseJson", e);
            return null;
        }
    }

    public static <T> T b(String str, TypeToken<T> typeToken) {
        try {
            return (T) f12510a.fromJson(str, typeToken.getType());
        } catch (Exception e) {
            kg8.o("JsonUtil", "parseJson", e);
            return null;
        }
    }

    public static <T> T c(String str, Class<T> cls) {
        try {
            return (T) f12510a.fromJson(str, (Class<Object>) cls);
        } catch (Exception e) {
            kg8.o("JsonUtil", "fromJson", e);
            return null;
        }
    }

    public static <T> T d(String str, Type type) {
        return (T) f12510a.fromJson(str, type);
    }

    public static HashMap e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() > 1) {
            trim = trim.substring(1, trim.length() - 1).trim();
        }
        String[] split = trim.split(",");
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            String[] split2 = str2.split(EventType.EventAssociationExtra.JOINT);
            if (split2.length == 2) {
                String trim2 = split2[0].trim();
                String trim3 = split2[1].trim();
                if (trim2.startsWith("\"") && trim2.endsWith("\"")) {
                    trim2 = trim2.substring(1, trim2.length() - 1);
                }
                if (trim3.startsWith("\"") && trim3.endsWith("\"")) {
                    trim3 = trim3.substring(1, trim3.length() - 1);
                }
                hashMap.put(trim2, trim3);
            }
        }
        return hashMap;
    }

    public static JsonArray f(JsonReader jsonReader) {
        JsonArray jsonArray = new JsonArray();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            switch (c.f12511a[jsonReader.peek().ordinal()]) {
                case 1:
                    jsonArray.add(jsonReader.nextString());
                    break;
                case 2:
                    try {
                        jsonArray.add(Long.valueOf(jsonReader.nextLong()));
                        break;
                    } catch (NumberFormatException unused) {
                        jsonArray.add(Double.valueOf(jsonReader.nextDouble()));
                        break;
                    }
                case 3:
                    jsonArray.add(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case 4:
                    jsonReader.nextNull();
                    jsonArray.add((String) null);
                    break;
                case 5:
                    jsonArray.add(g(jsonReader));
                    break;
                case 6:
                    jsonArray.add(f(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endArray();
        return jsonArray;
    }

    public static JsonObject g(JsonReader jsonReader) {
        JsonObject jsonObject = new JsonObject();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            switch (c.f12511a[jsonReader.peek().ordinal()]) {
                case 1:
                    jsonObject.addProperty(nextName, jsonReader.nextString());
                    break;
                case 2:
                    try {
                        jsonObject.addProperty(nextName, Long.valueOf(jsonReader.nextLong()));
                        break;
                    } catch (NumberFormatException unused) {
                        jsonObject.addProperty(nextName, Double.valueOf(jsonReader.nextDouble()));
                        break;
                    }
                case 3:
                    jsonObject.addProperty(nextName, Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case 4:
                    jsonReader.nextNull();
                    jsonObject.addProperty(nextName, (String) null);
                    break;
                case 5:
                    jsonObject.add(nextName, g(jsonReader));
                    break;
                case 6:
                    jsonObject.add(nextName, f(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return jsonObject;
    }

    public static String h(Object obj) {
        try {
            return f12510a.toJson(obj);
        } catch (Exception e) {
            kg8.o("JsonUtil", "toJson", e);
            return "";
        }
    }

    public static void i(JsonWriter jsonWriter, JsonElement jsonElement) {
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
            if (asJsonPrimitive.isString()) {
                jsonWriter.value(asJsonPrimitive.getAsString());
            } else if (asJsonPrimitive.isNumber()) {
                jsonWriter.value(asJsonPrimitive.getAsNumber());
            } else if (asJsonPrimitive.isBoolean()) {
                jsonWriter.value(asJsonPrimitive.getAsBoolean());
            }
        } else if (jsonElement.isJsonArray()) {
            jsonWriter.beginArray();
            for (JsonElement jsonElement2 : jsonElement.getAsJsonArray().asList()) {
                i(jsonWriter, jsonElement2);
            }
            jsonWriter.endArray();
        } else if (jsonElement.isJsonObject()) {
            jsonWriter.beginObject();
            for (Map.Entry<String, JsonElement> entry : jsonElement.getAsJsonObject().entrySet()) {
                jsonWriter.name(entry.getKey());
                i(jsonWriter, entry.getValue());
            }
            jsonWriter.endObject();
        } else if (jsonElement.isJsonNull()) {
            jsonWriter.nullValue();
        }
    }
}
