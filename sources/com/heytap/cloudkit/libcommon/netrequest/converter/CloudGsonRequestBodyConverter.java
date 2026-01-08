package com.heytap.cloudkit.libcommon.netrequest.converter;

import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import com.oplus.aiunit.vision.iu4;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;

@Keep
/* loaded from: classes6.dex */
public class CloudGsonRequestBodyConverter<T> implements iu4<T, RequestBody> {
    private static final MediaType sMEDIA_TYPE = MediaType.parse("application/json; charset=UTF-8");
    private static final Charset sUTF_8 = Charset.forName("UTF-8");
    private TypeAdapter<T> adapter;
    private Gson gson;

    public CloudGsonRequestBodyConverter(Gson gson, TypeAdapter<T> typeAdapter) {
        this.gson = gson;
        this.adapter = typeAdapter;
    }

    @Override // com.oplus.aiunit.vision.iu4
    public RequestBody convert(T t) {
        Buffer buffer = new Buffer();
        JsonWriter newJsonWriter = this.gson.newJsonWriter(new OutputStreamWriter(buffer.outputStream(), sUTF_8));
        this.adapter.write(newJsonWriter, t);
        newJsonWriter.close();
        return RequestBody.create(sMEDIA_TYPE, buffer.readByteArray());
    }
}
