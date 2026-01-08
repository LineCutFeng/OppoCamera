package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.view.Display;
import androidx.annotation.RequiresApi;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: HdrSdrManagerOs14.kt */
@RequiresApi(34)
/* loaded from: classes6.dex */
public final class at9 implements uba {

    /* renamed from: a  reason: collision with root package name */
    public final Display f2073a;
    public final HashSet<vba> b = new HashSet<>();
    public final zs9 c = new zs9(this);

    public at9(Display display) {
        this.f2073a = display;
    }

    public static void e(at9 at9, Display display) {
        Intrinsics.checkNotNullParameter(at9, "this$0");
        synchronized (at9.b) {
            Iterator<vba> it = at9.b.iterator();
            while (it.hasNext()) {
                it.next().a(at9.d(), display.getHdrSdrRatio(), at9.a());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.uba
    public final Integer a() {
        Integer num;
        Ref.IntRef intRef = new Ref.IntRef();
        int i = 0;
        Display display = this.f2073a;
        if (display == null) {
            return 0;
        }
        try {
            Result.Companion companion = Result.Companion;
            Object invoke = display.getClass().getMethod("getBacklightType", new Class[0]).invoke(display, new Object[0]);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Int");
            num = Result.m99constructorimpl(Integer.valueOf(((Integer) invoke).intValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            q8j.f("HdrSdrManager", "[getBacklightType] return EDR_TYPE_NORMAL, failed with exception: ", r1);
        }
        if (!Result.m105isFailureimpl(num)) {
            i = num;
        }
        int intValue = i.intValue();
        intRef.element = intValue;
        return Integer.valueOf(intValue);
    }

    @Override // com.oplus.aiunit.vision.uba
    public final void b(vba vba) {
        Display display;
        Intrinsics.checkNotNullParameter(vba, "listener");
        synchronized (this.b) {
            this.b.remove(vba);
            if (this.b.isEmpty() && (display = this.f2073a) != null) {
                display.unregisterHdrSdrRatioChangedListener(this.c);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x001f A[Catch: all -> 0x004b, TryCatch #0 {, blocks: (B:4:0x0008, B:6:0x0010, B:8:0x0014, B:13:0x001f, B:14:0x002e), top: B:24:0x0008 }] */
    @Override // com.oplus.aiunit.vision.uba
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.oplus.aiunit.vision.vba r5) {
        /*
            r4 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.HashSet<com.oplus.aiunit.vision.vba> r0 = r4.b
            monitor-enter(r0)
            java.util.HashSet<com.oplus.aiunit.vision.vba> r1 = r4.b     // Catch: all -> 0x004b
            boolean r1 = r1.isEmpty()     // Catch: all -> 0x004b
            if (r1 == 0) goto L_0x002e
            android.view.Display r1 = r4.f2073a     // Catch: all -> 0x004b
            if (r1 == 0) goto L_0x001c
            boolean r1 = r1.isHdrSdrRatioAvailable()     // Catch: all -> 0x004b
            r2 = 1
            if (r1 != r2) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r2 = 0
        L_0x001d:
            if (r2 == 0) goto L_0x002e
            android.view.Display r1 = r4.f2073a     // Catch: all -> 0x004b
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: all -> 0x004b
            java.util.concurrent.Executor r2 = kotlinx.coroutines.ExecutorsKt.asExecutor(r2)     // Catch: all -> 0x004b
            com.oplus.aiunit.vision.zs9 r3 = r4.c     // Catch: all -> 0x004b
            r1.registerHdrSdrRatioChangedListener(r2, r3)     // Catch: all -> 0x004b
        L_0x002e:
            java.util.HashSet<com.oplus.aiunit.vision.vba> r1 = r4.b     // Catch: all -> 0x004b
            r1.add(r5)     // Catch: all -> 0x004b
            monitor-exit(r0)
            android.view.Display r0 = r4.f2073a
            if (r0 == 0) goto L_0x003d
            float r0 = r0.getHdrSdrRatio()
            goto L_0x003f
        L_0x003d:
            r0 = 1065353216(0x3f800000, float:1.0)
        L_0x003f:
            boolean r1 = r4.d()
            java.lang.Integer r4 = r4.a()
            r5.a(r1, r0, r4)
            return
        L_0x004b:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.at9.c(com.oplus.aiunit.vision.vba):void");
    }

    @Override // com.oplus.aiunit.vision.uba
    @TargetApi(34)
    public final boolean d() {
        Display display = this.f2073a;
        if (display != null) {
            float hdrSdrRatio = display.getHdrSdrRatio();
            if (hdrSdrRatio <= 1.001f) {
                q8j.j("<isBrightnessHdrSdrEnabled> just SDR ratio(" + hdrSdrRatio + "), return false!");
                return false;
            } else if (hdrSdrRatio > 1.001f) {
                return true;
            } else {
                return false;
            }
        } else {
            q8j.j("<isBrightnessHdrSdrEnabled> hdrSdrRatio is null, return false!");
            return false;
        }
    }
}
