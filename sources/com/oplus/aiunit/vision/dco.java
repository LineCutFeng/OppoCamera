package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.oplus.cardwidget.util.Logger;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes7.dex */
public final class dco {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f3199a = LazyKt.lazy(a.f3200a);

    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<ExecutorService> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f3200a = new a();

        public a() {
            super(0);
        }

        /* renamed from: a */
        public final ExecutorService invoke() {
            return Executors.newFixedThreadPool(2, new yao());
        }
    }

    public static final <T> T a(String str, Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, NotificationCompat.CATEGORY_CALL);
        try {
            return (T) function0.invoke();
        } catch (Throwable th) {
            Throwable c = vp1.c(th);
            if (c == null) {
                return null;
            }
            Logger.INSTANCE.e(Intrinsics.stringPlus(str, "_ERR"), Intrinsics.stringPlus("run action has error:", c.getMessage()));
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean b() {
        /*
            r0 = 0
            int r1 = com.oplus.os.OplusBuild.VERSION.SDK_VERSION     // Catch: all -> 0x0013
            r2 = 30
            if (r1 < r2) goto L_0x0009
            r1 = 1
            goto L_0x000a
        L_0x0009:
            r1 = r0
        L_0x000a:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0011
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x0011
            goto L_0x001d
        L_0x0011:
            r2 = move-exception
            goto L_0x0015
        L_0x0013:
            r2 = move-exception
            r1 = r0
        L_0x0015:
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
        L_0x001d:
            java.lang.Throwable r2 = kotlin.Result.m102exceptionOrNullimpl(r2)
            if (r2 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r0 = r1
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dco.b():boolean");
    }

    public static final boolean c(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("com.oplus.pantanal.ums", "packageName");
        Intrinsics.checkNotNullParameter("isCardServiceSupport", "key");
        Logger.INSTANCE.d("AppUtils", "getBooleanMetaValue: ");
        boolean z2 = false;
        try {
            z = context.getPackageManager().getApplicationInfo("com.oplus.pantanal.ums", 128).metaData.getBoolean("isCardServiceSupport");
        } catch (Exception e) {
            Logger.INSTANCE.e("AppUtils", Intrinsics.stringPlus("getMetaInt NameNotFoundException:", e.getMessage()));
            z = false;
        }
        boolean b = b();
        if (z && b) {
            z2 = true;
        }
        Logger logger = Logger.INSTANCE;
        StringBuilder b2 = nx9.b("isUmsRunCardService, isUmsCardService=", z2, ",isUmsSupportCardService=", z, ", isAboveOSVersion14=");
        b2.append(b);
        logger.i("Utils", b2.toString());
        return z2;
    }
}
