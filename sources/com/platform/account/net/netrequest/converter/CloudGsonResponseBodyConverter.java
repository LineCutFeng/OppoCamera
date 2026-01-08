package com.platform.account.net.netrequest.converter;

import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.iu4;
import com.oplus.aiunit.vision.jn3;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;

@Keep
/* loaded from: classes4.dex */
public class CloudGsonResponseBodyConverter<T> implements iu4<ResponseBody, T> {
    private static final String TAG = "CloudGsonResponseBodyConverter";
    private Gson gson;
    private Type type;

    public CloudGsonResponseBodyConverter(Gson gson, Type type) {
        this.gson = gson;
        this.type = type;
    }

    /* JADX INFO: finally extract failed */
    public T convert(ResponseBody responseBody) {
        try {
            try {
                T t = (T) this.gson.fromJson(responseBody.string(), this.type);
                responseBody.close();
                return t;
            } catch (Exception e) {
                jn3.a(TAG, "convert Exception " + e.getMessage());
                responseBody.close();
                return null;
            }
        } catch (Throwable th) {
            responseBody.close();
            throw th;
        }
    }
}
