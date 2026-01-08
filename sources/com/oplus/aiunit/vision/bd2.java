package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.gallery.foundation.util.ext.LiveDataExtKt$observeOnce$observer$1;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BreakpadUtil.kt */
/* loaded from: classes7.dex */
public final class bd2 implements hha {
    @JvmStatic
    public static final String b(ad2 ad2) {
        String str;
        Long l = null;
        if (ad2 != null) {
            str = ad2.f1871a;
        } else {
            str = null;
        }
        if (ad2 != null) {
            l = ad2.b;
        }
        return c(str, l);
    }

    @JvmStatic
    public static final String c(String str, Long l) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || l == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append("+" + str.hashCode());
        sb.append("+" + l);
        return String.valueOf(xw4.d(xw4.e(sb.toString())));
    }

    public static byte[] d(String str) {
        Intrinsics.checkParameterIsNotNull(str, MapBundleKey.MapObjKey.OBJ_SRC);
        if (str.length() < 1) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        int length = str.length() / 2;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            String substring = str.substring(i2, i3);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            int parseInt = Integer.parseInt(substring, 16);
            String substring2 = str.substring(i3, i2 + 2);
            Intrinsics.checkExpressionValueIsNotNull(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            bArr[i] = (byte) ((parseInt * 16) + Integer.parseInt(substring2, 16));
        }
        return bArr;
    }

    public static final kob e(LiveData liveData, LifecycleOwner lifecycleOwner, Function1 function1) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(function1, TrackHelper.KEY_ACTION_NAME);
        kg8.i("LiveDataExt.kt", lob.INSTANCE, 2);
        LiveDataExtKt$observeOnce$observer$1 liveDataExtKt$observeOnce$observer$1 = new LiveDataExtKt$observeOnce$observer$1(liveData, function1);
        liveData.observe(lifecycleOwner, liveDataExtKt$observeOnce$observer$1);
        return new kob(liveData, liveDataExtKt$observeOnce$observer$1);
    }

    public static final void f(MutableLiveData mutableLiveData, Object obj) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        if (s6o.j()) {
            mutableLiveData.setValue(obj);
        } else {
            mutableLiveData.postValue(obj);
        }
    }

    public static final void g(MutableLiveData mutableLiveData, Object obj) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        if (!Intrinsics.areEqual(mutableLiveData.getValue(), obj)) {
            f(mutableLiveData, obj);
        }
    }

    @Override // com.oplus.aiunit.vision.hha
    public List a(CopyOnWriteArrayList copyOnWriteArrayList) {
        boolean z;
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "inetAddresses");
        ArrayList arrayList = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            InetAddress inetAddress = (InetAddress) obj;
            if (!(inetAddress instanceof Inet6Address) || ((Inet6Address) inetAddress).isLoopbackAddress()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
