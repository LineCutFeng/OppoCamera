package com.heytap.cloudkit.libcommon.netrequest.converter;

import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.iu4;
import com.oplus.aiunit.vision.u4j;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

@Keep
/* loaded from: classes6.dex */
public class CloudGsonConverterFactory extends iu4.a {
    private Gson gson;

    private CloudGsonConverterFactory(Gson gson) {
        this.gson = gson;
    }

    public static CloudGsonConverterFactory create() {
        return create(new GsonBuilder().create());
    }

    @Override // com.oplus.aiunit.vision.iu4.a
    public iu4<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, u4j u4j) {
        return new CloudGsonRequestBodyConverter(this.gson, this.gson.getAdapter(TypeToken.get(type)));
    }

    @Override // com.oplus.aiunit.vision.iu4.a
    public iu4<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, u4j u4j) {
        return new CloudGsonResponseBodyConverter(this.gson, type);
    }

    public static CloudGsonConverterFactory create(Gson gson) {
        return new CloudGsonConverterFactory(gson);
    }
}
