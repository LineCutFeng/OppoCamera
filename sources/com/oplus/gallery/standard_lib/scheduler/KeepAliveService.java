package com.oplus.gallery.standard_lib.scheduler;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import com.oplus.aiunit.vision.b73;
import com.oplus.aiunit.vision.kg8;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: KeepAliveService.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/standard_lib/scheduler/KeepAliveService;", "Landroid/app/Service;", "<init>", "()V", "libtaskscheduling_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KeepAliveService extends Service {
    public static final /* synthetic */ int b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15555a = LazyKt.lazy(new a(this));

    /* compiled from: KeepAliveService.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ KeepAliveService this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(KeepAliveService keepAliveService) {
            super(0);
            this.this$0 = keepAliveService;
        }

        /* JADX WARNING: Removed duplicated region for block: B:11:0x0043  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x005f  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String invoke() {
            /*
                r3 = this;
                com.oplus.gallery.standard_lib.scheduler.KeepAliveService r3 = r3.this$0
                kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x002e
                android.content.Context r0 = r3.getApplicationContext()     // Catch: all -> 0x002e
                android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: all -> 0x002e
                java.lang.String r3 = r3.getPackageName()     // Catch: all -> 0x002e
                r1 = 0
                android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo(r3, r1)     // Catch: all -> 0x002e
                java.lang.String r1 = "getApplicationInfo(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)     // Catch: all -> 0x002e
                java.lang.CharSequence r3 = r0.getApplicationLabel(r3)     // Catch: all -> 0x002e
                java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)     // Catch: all -> 0x002e
                java.lang.String r3 = (java.lang.String) r3     // Catch: all -> 0x002e
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x002c
                java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x002c
                goto L_0x003b
            L_0x002c:
                r0 = move-exception
                goto L_0x0031
            L_0x002e:
                r3 = move-exception
                r0 = r3
                r3 = 0
            L_0x0031:
                kotlin.Result$Companion r1 = kotlin.Result.Companion
                java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
            L_0x003b:
                java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
                java.lang.String r1 = "KeepAliveService"
                if (r0 == 0) goto L_0x0048
                java.lang.String r2 = "getApplicationName e:"
                com.oplus.aiunit.vision.kg8.o(r1, r2, r0)
            L_0x0048:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "getApplicationName, name = "
                r0.<init>(r2)
                r0.append(r3)
                java.lang.String r0 = r0.toString()
                com.oplus.aiunit.vision.kg8.A(r1, r0)
                boolean r0 = android.text.TextUtils.isEmpty(r3)
                if (r0 == 0) goto L_0x0061
                java.lang.String r3 = "Gallery"
            L_0x0061:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.scheduler.KeepAliveService.a.invoke():java.lang.String");
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        kg8.e("KeepAliveService", "onBind", null);
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        kg8.e("KeepAliveService", "onCreate", null);
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        kg8.e("KeepAliveService", "onDestroy", null);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Object obj;
        NotificationManager notificationManager;
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        kg8.e("KeepAliveService", "onStartCommand", null);
        try {
            Result.Companion companion = Result.Companion;
            Object systemService = getSystemService("notification");
            if (systemService instanceof NotificationManager) {
                notificationManager = (NotificationManager) systemService;
            } else {
                notificationManager = null;
            }
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(new NotificationChannel(getPackageName(), (String) this.f15555a.getValue(), 1));
            } else {
                kg8.o("KeepAliveService", "onStartCommand startForeground manager is null !!", null);
            }
            Notification.Builder contentText = new Notification.Builder(getApplicationContext(), getPackageName()).setContentTitle("").setContentText("");
            Intrinsics.checkNotNullExpressionValue(contentText, "setContentText(...)");
            Notification build = contentText.build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            kg8.A("KeepAliveService", "onStartCommand, startForeground start");
            startForeground(1, build);
            kg8.A("KeepAliveService", "onStartCommand, startForeground end");
            obj = Result.m99constructorimpl(Boolean.valueOf(new Handler().postDelayed(new b73(this, 4), 100)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 == null) {
            return 2;
        }
        kg8.o("KeepAliveService", "onStartCommand, e:", r4);
        return 2;
    }
}
