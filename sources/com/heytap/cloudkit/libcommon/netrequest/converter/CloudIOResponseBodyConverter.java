package com.heytap.cloudkit.libcommon.netrequest.converter;

import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.oplus.aiunit.vision.iu4;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;

@Keep
/* loaded from: classes6.dex */
public class CloudIOResponseBodyConverter<T> implements iu4<ResponseBody, T> {
    private static final String TAG = "CloudGsonResponseBodyConverter";
    private final TypeAdapter<T> adapter;
    private Gson gson;
    private Type type;

    public CloudIOResponseBodyConverter(Gson gson, TypeAdapter<T> typeAdapter, Type type) {
        this.gson = gson;
        this.adapter = typeAdapter;
        this.type = type;
    }

    public T convert(ResponseBody responseBody) {
        try {
            JsonReader newJsonReader = this.gson.newJsonReader(responseBody.charStream());
            T read = this.adapter.read(newJsonReader);
            if (newJsonReader.peek() == JsonToken.END_DOCUMENT) {
                return read;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
