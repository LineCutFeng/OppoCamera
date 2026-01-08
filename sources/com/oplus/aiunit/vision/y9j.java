package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.animation.LinearInterpolator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SafeBoxProgressDialog.kt */
/* loaded from: classes8.dex */
public final class y9j extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $progress;
    final /* synthetic */ v9j this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y9j(v9j v9j, int i) {
        super(0);
        this.this$0 = v9j;
        this.$progress = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        v9j.a(this.this$0);
        if (this.this$0.c()) {
            z8j z8j = this.this$0.b;
            if (z8j != null) {
                int i = this.$progress;
                z8j.j = i;
                int i2 = z8j.k;
                long uptimeMillis = SystemClock.uptimeMillis() - z8j.u;
                long j = (700 / ((long) z8j.h)) * ((long) i);
                if (uptimeMillis < j) {
                    long j2 = j - uptimeMillis;
                    ValueAnimator valueAnimator = z8j.l;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(i2, i);
                    ofInt.setInterpolator(new LinearInterpolator());
                    ofInt.setDuration(j2);
                    ofInt.addUpdateListener(new ll2(z8j, 2));
                    Intrinsics.checkNotNull(ofInt);
                    ofInt.addListener(new e9j(z8j));
                    ofInt.addListener(new f9j(z8j));
                    z8j.l = ofInt;
                    ofInt.start();
                    return;
                }
                z8j.p(i);
                return;
            }
            return;
        }
        h6i h6i = this.this$0.f11155a;
        if (h6i != null) {
            h6i.o(this.$progress);
        }
    }
}
