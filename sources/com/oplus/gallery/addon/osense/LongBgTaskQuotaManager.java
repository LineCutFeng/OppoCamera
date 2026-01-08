package com.oplus.gallery.addon.osense;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.q8j;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.osense.OsenseResEventClient;
import com.oplus.osense.task.BgRunningCallback;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LongBgTaskQuotaManager.kt */
/* loaded from: classes6.dex */
public final class LongBgTaskQuotaManager {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f13303a = new Object();
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final boolean c;
    public static final Lazy d;
    public static int e;
    public static boolean f;
    public static int g;

    /* compiled from: LongBgTaskQuotaManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/addon/osense/LongBgTaskQuotaManager$LongBgRunningCallback;", "Lcom/oplus/osense/task/BgRunningCallback;", "()V", "cancelRunningTaskInfo", "", "requestId", "", AIAskManager.TRACE_EVENT_KEY_RESULT_CODE, "requestRunningTaskInfo", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class LongBgRunningCallback extends BgRunningCallback {
        public void cancelRunningTaskInfo(int i, int i2) {
            synchronized (LongBgTaskQuotaManager.f13303a) {
                q8j.e("LongBgTaskQuotaManager", "[cancelRunningTaskInfo]  requestId: " + i + " -> " + LongBgTaskQuotaManager.g + ", resultCode: " + i2);
                LongBgTaskQuotaManager.g = -1;
                LongBgTaskQuotaManager.f = false;
                Unit unit = Unit.INSTANCE;
            }
        }

        public void requestRunningTaskInfo(int i, int i2) {
            synchronized (LongBgTaskQuotaManager.f13303a) {
                q8j.e("LongBgTaskQuotaManager", "[requestRunningTaskInfo]  requestId: " + i + " -> " + LongBgTaskQuotaManager.g + ", resultCode: " + i2);
                LongBgTaskQuotaManager.g = i;
                LongBgTaskQuotaManager.f = false;
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* compiled from: LongBgTaskQuotaManager.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<LongBgRunningCallback> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final LongBgRunningCallback invoke() {
            return new LongBgRunningCallback();
        }
    }

    /* compiled from: LongBgTaskQuotaManager.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<OsenseResEventClient> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final OsenseResEventClient invoke() {
            return OsenseResEventClient.getInstance();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001e, code lost:
        if (com.oplus.aiunit.vision.cpl.c("debug.gallery.long.bgtask.support", true) != false) goto L_0x0022;
     */
    static {
        /*
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.oplus.gallery.addon.osense.LongBgTaskQuotaManager.f13303a = r0
            com.oplus.gallery.addon.osense.LongBgTaskQuotaManager$b r0 = com.oplus.gallery.addon.osense.LongBgTaskQuotaManager.b.INSTANCE
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            com.oplus.gallery.addon.osense.LongBgTaskQuotaManager.b = r0
            r0 = 34
            boolean r0 = com.oplus.aiunit.vision.csd.b(r0)
            if (r0 == 0) goto L_0x0021
            java.lang.String r0 = "debug.gallery.long.bgtask.support"
            r1 = 1
            boolean r0 = com.oplus.aiunit.vision.cpl.c(r0, r1)
            if (r0 == 0) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "isSupport = "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "LongBgTaskQuotaManager"
            com.oplus.aiunit.vision.q8j.e(r2, r0)
            com.oplus.gallery.addon.osense.LongBgTaskQuotaManager.c = r1
            com.oplus.gallery.addon.osense.LongBgTaskQuotaManager$a r0 = com.oplus.gallery.addon.osense.LongBgTaskQuotaManager.a.INSTANCE
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            com.oplus.gallery.addon.osense.LongBgTaskQuotaManager.d = r0
            r0 = -1
            com.oplus.gallery.addon.osense.LongBgTaskQuotaManager.g = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.addon.osense.LongBgTaskQuotaManager.<clinit>():void");
    }

    @WorkerThread
    public static void a(Context context, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (c && context != null) {
            synchronized (f13303a) {
                q8j.e("LongBgTaskQuotaManager", "[add]     count = " + e + ", requestId = " + g + ", hadRequested = " + f + " , " + str);
                e = e + 1;
                if (!f) {
                    if (g > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        f = true;
                        c().startBackgroundRunning(context.getApplicationContext(), 257, b());
                        q8j.e("LongBgTaskQuotaManager", "[add]     startBackgroundRunning");
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static BgRunningCallback b() {
        return (BgRunningCallback) d.getValue();
    }

    public static OsenseResEventClient c() {
        return (OsenseResEventClient) b.getValue();
    }

    @WorkerThread
    public static void d(Context context, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (c && context != null) {
            synchronized (f13303a) {
                q8j.e("LongBgTaskQuotaManager", "[remove]  count = " + e + ", requestId = " + g + ", hadRequested = " + f + " , " + str);
                int i = e;
                if (i == 0) {
                    q8j.f("LongBgTaskQuotaManager", "[remove]  some thing wrong here.", null);
                    return;
                }
                if (i > 0) {
                    e = i - 1;
                }
                if (e == 0) {
                    if (g > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        c().stopBackgroundRunning(context.getApplicationContext(), g);
                        g = -1;
                        q8j.e("LongBgTaskQuotaManager", "[remove]  stopBackgroundRunning");
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
