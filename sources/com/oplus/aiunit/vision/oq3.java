package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.internal.connection.RealCall;

/* compiled from: CloudRsaUtils.java */
/* loaded from: classes6.dex */
public final class oq3 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile String f8163a = "30819f300d06092a864886f70d010101050003818d00308189028181009a65130c66c81177a1f26f53baebba4f261c2b3c690833d537ae1bfcccc0402125cddb6da79b20130e4ad1292fed2ed68d5e1a84f92114cd1d4ec58da13bb0cefdaa49049f46c6e3f3ce586c1729f59704380aef6a6b6988fc7e1efe21a1faae0b0ca90b6aba829cbe092de15e17a6cf6704f28d66e6bc05384a3583d238a3b50203010001";
    public static volatile boolean b = false;

    public static synchronized String a() {
        synchronized (oq3.class) {
            if (b) {
                el3.d("Interceptor.CloudRsaUtils", "getNetRequestRsaPublicKey from memory:" + Thread.currentThread());
                return f8163a;
            }
            String f = jd3.f(CloudAcrossProcDataProvider.CLOUD_SP_KEY_RSA_PUB_KEY);
            if (!TextUtils.isEmpty(f)) {
                el3.d("Interceptor.CloudRsaUtils", "refresh rsa public key:" + Thread.currentThread());
                f8163a = f;
            }
            b = true;
            el3.d("Interceptor.CloudRsaUtils", "getNetRequestRsaPublicKey at last  " + Thread.currentThread());
            return f8163a;
        }
    }

    @JvmStatic
    public static final void b(OkHttpClient okHttpClient, RealCall realCall, Exception exc) {
        Intrinsics.checkNotNullParameter(okHttpClient, "client");
        Intrinsics.checkNotNullParameter(realCall, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(exc, "e");
        uw2 c = vw4.c(realCall);
        if (c != null) {
            StringBuilder sb = c.d.f;
            sb.append(exc.getClass().getName());
            sb.append(EventType.EventAssociationExtra.JOINT);
            sb.append(exc.getMessage());
        }
    }
}
