package com.heytap.cloudkit.libcommon.netrequest.converter;

import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.iu4;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;

@Keep
/* loaded from: classes6.dex */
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
                el3.b(TAG, "convert Exception " + e.getMessage());
                responseBody.close();
                return null;
            }
        } catch (Throwable th) {
            responseBody.close();
            throw th;
        }
    }
}
