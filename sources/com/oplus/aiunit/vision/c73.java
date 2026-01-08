package com.oplus.aiunit.vision;

import android.view.Choreographer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CarouseTimer.kt */
/* loaded from: classes10.dex */
public final class c73 implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public long f2663a;
    public long b;
    public Function0<Unit> d;
    public long c = -1;
    public boolean e = true;

    public final void a(Function0 function0, long j) {
        Intrinsics.checkNotNullParameter(function0, "completeAction");
        kg8.e("Timer", "setTiming. time=" + j, null);
        this.f2663a = j;
        this.b = 0;
        this.c = -1;
        this.d = function0;
        if (!this.e) {
            Choreographer.getInstance().removeFrameCallback(this);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        long j2 = j / ((long) 1000000);
        if (this.c == -1) {
            this.c = j2;
        }
        long j3 = j2 - this.c;
        this.c = j2;
        long j4 = this.b + j3;
        this.b = j4;
        if (j4 >= this.f2663a) {
            Function0<Unit> function0 = this.d;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (!this.e) {
            Choreographer.getInstance().removeFrameCallback(this);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
