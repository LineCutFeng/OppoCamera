package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.SystemClock;
import com.oplus.aiunit.vision.m8d;
import com.oplus.aiunit.vision.v9d;
import com.oplus.aiunit.vision.y11;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseSafeBox.kt */
@SourceDebugExtension({"SMAP\nBaseSafeBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSafeBox.kt\ncom/oplus/gallery/business_lib/safebox/BaseSafeBox\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n1#2:327\n*E\n"})
/* loaded from: classes8.dex */
public abstract class gv1<T> implements pka {

    /* renamed from: a  reason: collision with root package name */
    public volatile T f4762a;
    public boolean b;
    public final Object c = new Object();
    public final AtomicInteger d = new AtomicInteger();
    public final Lazy e = LazyKt.lazy(new a(this));
    public final b f = new b(this);
    public IBinder g;
    public rka h;

    /* compiled from: BaseSafeBox.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<IBinder.DeathRecipient> {
        final /* synthetic */ gv1<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gv1<T> gv1) {
            super(0);
            this.this$0 = gv1;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(gv1 gv1) {
            Intrinsics.checkNotNullParameter(gv1, "this$0");
            kg8.e("BaseSafeBox", "binderDied, count:" + gv1.d.get(), null);
            gv1.b = true;
            gv1.l();
        }

        @Override // kotlin.jvm.functions.Function0
        public final IBinder.DeathRecipient invoke() {
            return new fv1(this.this$0);
        }
    }

    /* compiled from: BaseSafeBox.kt */
    /* loaded from: classes8.dex */
    public static final class b implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gv1<T> f4763a;

        public b(gv1<T> gv1) {
            this.f4763a = gv1;
        }

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            super.onBindingDied(componentName);
            gv1<T> gv1 = this.f4763a;
            if (!gv1.b) {
                gv1.l();
            }
            gv1.b = true;
            rka rka = gv1.h;
            if (rka != null) {
                rka.a();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Object obj;
            Intrinsics.checkNotNullParameter(componentName, "name");
            Intrinsics.checkNotNullParameter(iBinder, "binder");
            kg8.e("BaseSafeBox", "onServiceConnected, name=" + componentName, null);
            gv1<T> gv1 = this.f4763a;
            gv1.b = false;
            try {
                Result.Companion companion = Result.Companion;
                gv1.g = iBinder;
                gv1.f4762a = gv1.k(iBinder);
                iBinder.linkToDeath((IBinder.DeathRecipient) gv1.e.getValue(), 0);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.o("BaseSafeBox", "onServiceConnected, err=", r4);
            }
            gv1<T> gv12 = this.f4763a;
            synchronized (gv12.c) {
                gv12.c.notify();
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "name");
            StringBuilder sb = new StringBuilder("onServiceDisconnected, count:");
            gv1<T> gv1 = this.f4763a;
            sb.append(gv1.d.get());
            kg8.e("BaseSafeBox", sb.toString(), null);
            if (!gv1.b) {
                gv1.l();
            }
            gv1.b = false;
            rka rka = gv1.h;
            if (rka != null) {
                rka.a();
            }
        }
    }

    public static final void h(gv1 gv1) {
        gv1.getClass();
        SystemClock.elapsedRealtime();
    }

    @Override // com.oplus.aiunit.vision.pka
    public final synchronized boolean a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        if (!bq4.e("feature_is_support_safe_box_album", false, 6)) {
            return false;
        }
        int incrementAndGet = this.d.incrementAndGet();
        kg8.e("BaseSafeBox", "bindService, usageCounter:" + this.d.get(), null);
        if (this.f4762a == null) {
            if (incrementAndGet <= 1) {
                i(context);
            }
            synchronized (this.c) {
                this.c.wait(3000);
                Unit unit = Unit.INSTANCE;
            }
        }
        if (this.f4762a != null) {
            z = true;
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.pka
    public boolean b(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "srcFileUri");
        Intrinsics.checkNotNullParameter(str2, "editPath");
        return false;
    }

    @Override // com.oplus.aiunit.vision.pka
    public final int c(List list, m8d.a aVar) {
        Intrinsics.checkNotNullParameter(list, "albumInfoList");
        this.h = aVar;
        SystemClock.elapsedRealtime();
        return m(list, new hv1(this, aVar));
    }

    @Override // com.oplus.aiunit.vision.pka
    public final synchronized void e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.e("BaseSafeBox", "unbindService, usageCounter:" + this.d.get(), null);
        if (this.d.decrementAndGet() <= 0) {
            if (this.f4762a != null) {
                context.unbindService(this.f);
                l();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pka
    public final int f(List list, int[] iArr, v9d.a aVar) {
        Intrinsics.checkNotNullParameter(list, "sources");
        Intrinsics.checkNotNullParameter(iArr, "imageTypes");
        this.h = aVar;
        SystemClock.elapsedRealtime();
        return n(list, iArr, new iv1(this, aVar));
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0023  */
    @Override // com.oplus.aiunit.vision.pka
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.qka g(java.lang.String r6, long r7, java.lang.String r9, java.lang.String r10) {
        /*
            r5 = this;
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0010
            com.oplus.aiunit.vision.qka r1 = r5.j(r6, r7, r9, r10)     // Catch: all -> 0x0010
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x000e
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x000e
            goto L_0x001d
        L_0x000e:
            r2 = move-exception
            goto L_0x0013
        L_0x0010:
            r1 = move-exception
            r2 = r1
            r1 = r0
        L_0x0013:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
        L_0x001d:
            java.lang.Throwable r2 = kotlin.Result.m102exceptionOrNullimpl(r2)
            if (r2 == 0) goto L_0x007e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "getSafeFile error first time exception:"
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r4 = "  filePath:"
            r3.append(r4)
            com.oplus.aiunit.vision.que r4 = com.oplus.aiunit.vision.que.b
            java.lang.String r4 = r4.a(r6)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "BaseSafeBox"
            com.oplus.aiunit.vision.kg8.o(r4, r3, r0)
            boolean r2 = r2 instanceof android.os.DeadObjectException
            if (r2 != 0) goto L_0x0049
            return r0
        L_0x0049:
            r2 = 1
            r5.b = r2
            r5.l()
            android.content.Context r2 = com.oplus.aiunit.vision.zt4.f13129a
            if (r2 == 0) goto L_0x0054
            goto L_0x005a
        L_0x0054:
            java.lang.String r2 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r2 = r0
        L_0x005a:
            r5.a(r2)
            com.oplus.aiunit.vision.qka r1 = r5.j(r6, r7, r9, r10)     // Catch: all -> 0x0068
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0068
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x0068
            goto L_0x0073
        L_0x0068:
            r5 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x0073:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r5)
            if (r5 == 0) goto L_0x007e
            java.lang.String r6 = "getSafeFile error second time="
            com.oplus.aiunit.vision.jq.a(r6, r5, r4, r0)
        L_0x007e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gv1.g(java.lang.String, long, java.lang.String, java.lang.String):com.oplus.aiunit.vision.qka");
    }

    public final void i(Context context) {
        Object obj;
        boolean z;
        if (this.f4762a == null) {
            try {
                Result.Companion companion = Result.Companion;
                Intent intent = new Intent((String) y11.a.d.getValue());
                intent.setPackage((String) y11.f.g.getValue());
                if (h01.c()) {
                    z = context.bindService(intent, this.f, 513);
                } else {
                    z = context.bindService(intent, this.f, 1);
                }
                obj = Result.m99constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                this.d.set(0);
                kg8.o("BaseSafeBox", "bind, err=" + r4, null);
            }
        }
    }

    public abstract qka j(String str, long j, String str2, String str3);

    public abstract T k(IBinder iBinder);

    public final void l() {
        Object obj;
        Boolean bool;
        try {
            Result.Companion companion = Result.Companion;
            IBinder iBinder = this.g;
            if (iBinder != null) {
                bool = Boolean.valueOf(iBinder.unlinkToDeath((IBinder.DeathRecipient) this.e.getValue(), 0));
            } else {
                bool = null;
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.o("BaseSafeBox", "releaseBinder error:", r2);
        }
        this.f4762a = null;
        this.g = null;
        this.d.set(0);
    }

    public abstract int m(List list, hv1 hv1);

    public abstract int n(List list, int[] iArr, iv1 iv1);

    @Override // com.oplus.aiunit.vision.pka
    public boolean restoreEditPhoto(String str) {
        Intrinsics.checkNotNullParameter(str, "srcFileUri");
        return false;
    }

    @Override // com.oplus.aiunit.vision.pka
    public boolean saveEditVideo(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "srcFileUri");
        Intrinsics.checkNotNullParameter(str2, "editPath");
        return false;
    }
}
