package com.platform.usercenter.common.util;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.Gson;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcJsonUtils.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0007\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u0002H\u0007\u0018\u00010\nH\u0007J/\u0010\u000b\u001a\u0004\u0018\u0001H\u0007\"\u0004\b\u0000\u0010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u0002H\u0007\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u000eJ\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/platform/usercenter/common/util/AcJsonUtils;", "", "()V", "TAG", "", "jsonToList", "", ExifInterface.GPS_DIRECTION_TRUE, "jsonString", "cls", "Ljava/lang/Class;", "stringToClass", "json", "tClass", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "toJson", MapBundleKey.MapObjKey.OBJ_SL_OBJ, "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcJsonUtils {
    public static final AcJsonUtils INSTANCE = new AcJsonUtils();
    private static final String TAG = "AcJsonUtils";

    private AcJsonUtils() {
    }

    @JvmStatic
    public static final <T> List<T> jsonToList(String str, Class<T> cls) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return (List) new Gson().fromJson(str, new AcParameterizedType(cls));
            }
        } catch (Exception e) {
            AcLogUtil.e(TAG, "jsonToList: " + e.getMessage());
        }
        return null;
    }

    @JvmStatic
    public static final <T> T stringToClass(String str, Class<T> cls) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return (T) new Gson().fromJson(str, (Class<Object>) cls);
        } catch (Throwable th) {
            AcLogUtil.e(TAG, "stringToClass error: " + th.getMessage());
            return null;
        }
    }

    @JvmStatic
    public static final String toJson(Object obj) {
        String json;
        if (obj == null) {
            json = "";
        } else {
            try {
                json = new Gson().toJson(obj);
            } catch (Throwable th) {
                AcLogUtil.e(TAG, "toJson error: " + th.getMessage());
                return "";
            }
        }
        Intrinsics.checkNotNullExpressionValue(json, "{\n            if (obj ==…n().toJson(obj)\n        }");
        return json;
    }
}
