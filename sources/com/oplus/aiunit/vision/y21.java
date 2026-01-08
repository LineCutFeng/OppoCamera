package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.client.platform.opensdk.pay.PayResponse;
import com.oplus.aiunit.vision.dd7;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: AppLifeManager.kt */
/* loaded from: classes11.dex */
public final class y21 implements Application.ActivityLifecycleCallbacks, dd7.a {

    /* renamed from: a  reason: collision with root package name */
    public int f12364a;
    public Application b;
    public final Lazy c = LazyKt.lazy(new c(this));
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public final Lazy e = LazyKt.lazy(new d(this));
    public final CopyOnWriteArraySet f = new CopyOnWriteArraySet();
    public static final /* synthetic */ KProperty[] g = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(y21.class), "mDbAdapter", "getMDbAdapter()Lcom/oplus/nearx/track/internal/storage/data/adapter/DbAdapter;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(y21.class), "mHandler", "getMHandler()Landroid/os/Handler;"))};
    public static final b i = new b();
    public static final Lazy h = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AppLifeManager.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<y21> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final y21 invoke() {
            return new y21();
        }
    }

    /* compiled from: AppLifeManager.kt */
    /* loaded from: classes11.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ KProperty[] f12365a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "instance", "getInstance()Lcom/oplus/nearx/track/internal/common/AppLifeManager;"))};
    }

    /* compiled from: AppLifeManager.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<y65> {
        final /* synthetic */ y21 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(y21 y21) {
            super(0);
            this.this$0 = y21;
        }

        @Override // kotlin.jvm.functions.Function0
        public final y65 invoke() {
            Application application = this.this$0.b;
            if (application == null) {
                Intrinsics.throwUninitializedPropertyAccessException("application");
            }
            Application application2 = this.this$0.b;
            if (application2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("application");
            }
            String packageName = application2.getPackageName();
            if (y65.c == null) {
                y65.c = new y65(application, packageName);
            }
            return y65.c;
        }
    }

    /* compiled from: AppLifeManager.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<a> {
        final /* synthetic */ y21 this$0;

        /* compiled from: AppLifeManager.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ d f12366a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar, Looper looper) {
                super(looper);
                this.f12366a = dVar;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:82:0x01f7, code lost:
                if (r0.size() == 0) goto L_0x020e;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:83:0x01f9, code lost:
                com.oplus.aiunit.vision.t21.e = r0.get(0);
             */
            @Override // android.os.Handler
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void handleMessage(android.os.Message r19) {
                /*
                // Method dump skipped, instructions count: 867
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y21.d.a.handleMessage(android.os.Message):void");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(y21 y21) {
            super(0);
            this.this$0 = y21;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this, de3.a("START_END_EVENT_DATA_THREAD").getLooper());
        }
    }

    @Override // com.oplus.aiunit.vision.dd7.a
    public final void a() {
        b().a(0);
    }

    public final y65 b() {
        KProperty kProperty = g[0];
        return (y65) this.c.getValue();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        CopyOnWriteArraySet copyOnWriteArraySet = this.f;
        if (activity != null) {
            z = copyOnWriteArraySet.contains(Integer.valueOf(activity.hashCode()));
        } else {
            z = false;
        }
        if (!z) {
            KProperty[] kPropertyArr = g;
            KProperty kProperty = kPropertyArr[1];
            Lazy lazy = this.e;
            Message obtainMessage = ((Handler) lazy.getValue()).obtainMessage();
            Intrinsics.checkExpressionValueIsNotNull(obtainMessage, "mHandler.obtainMessage()");
            obtainMessage.what = PayResponse.ERROR_PAY_FAIL;
            obtainMessage.obj = activity;
            KProperty kProperty2 = kPropertyArr[1];
            ((Handler) lazy.getValue()).sendMessage(obtainMessage);
            if (activity != null) {
                copyOnWriteArraySet.add(Integer.valueOf(activity.hashCode()));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        CopyOnWriteArraySet copyOnWriteArraySet = this.f;
        if (activity != null) {
            z = copyOnWriteArraySet.contains(Integer.valueOf(activity.hashCode()));
        } else {
            z = false;
        }
        if (z) {
            KProperty[] kPropertyArr = g;
            KProperty kProperty = kPropertyArr[1];
            Lazy lazy = this.e;
            Message obtainMessage = ((Handler) lazy.getValue()).obtainMessage();
            Intrinsics.checkExpressionValueIsNotNull(obtainMessage, "mHandler.obtainMessage()");
            obtainMessage.what = 1200;
            obtainMessage.obj = activity;
            KProperty kProperty2 = kPropertyArr[1];
            ((Handler) lazy.getValue()).sendMessage(obtainMessage);
            if (activity != null) {
                copyOnWriteArraySet.remove(Integer.valueOf(activity.hashCode()));
            }
        }
    }
}
