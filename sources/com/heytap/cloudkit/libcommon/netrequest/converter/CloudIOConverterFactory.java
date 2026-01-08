package com.heytap.cloudkit.libcommon.netrequest.converter;

import androidx.annotation.Keep;
import androidx.webkit.internal.AssetHelper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudIOConverter;
import com.oplus.aiunit.vision.iu4;
import com.oplus.aiunit.vision.u4j;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

@Keep
/* loaded from: classes6.dex */
public class CloudIOConverterFactory extends iu4.a {
    private static final MediaType sMEDIA_TYPE = MediaType.parse(AssetHelper.DEFAULT_MIME_TYPE);
    private Gson gson;

    /* loaded from: classes6.dex */
    public class a implements iu4<byte[], RequestBody> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.iu4
        public final RequestBody convert(byte[] bArr) {
            return RequestBody.create(CloudIOConverterFactory.sMEDIA_TYPE, bArr);
        }
    }

    private CloudIOConverterFactory(Gson gson) {
        this.gson = gson;
    }

    public static CloudIOConverterFactory create() {
        return create(new GsonBuilder().create());
    }

    private boolean isIOConverter(Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (annotation instanceof CloudIOConverter) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.iu4.a
    public iu4<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, u4j u4j) {
        if (isIOConverter(annotationArr2)) {
            return new a();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.iu4.a
    public iu4<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, u4j u4j) {
        if (!isIOConverter(annotationArr)) {
            return null;
        }
        return new CloudIOResponseBodyConverter(this.gson, this.gson.getAdapter(TypeToken.get(type)), type);
    }

    public static CloudIOConverterFactory create(Gson gson) {
        return new CloudIOConverterFactory(gson);
    }
}
