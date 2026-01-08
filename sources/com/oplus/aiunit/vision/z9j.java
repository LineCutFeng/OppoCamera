package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SafeBoxProgressDialog.kt */
/* loaded from: classes8.dex */
public final class z9j extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $failedCount;
    final /* synthetic */ v9j this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z9j(v9j v9j, int i) {
        super(0);
        this.this$0 = v9j;
        this.$failedCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.this$0.c()) {
            v9j.a(this.this$0);
            z8j z8j = this.this$0.b;
            if (z8j != null) {
                int i = this.$failedCount;
                if (z8j.w) {
                    kg8.K("SafeBoxAlertDialog", "[taskFinished] failed:" + z8j.w, null);
                    return;
                }
                boolean z = true;
                z8j.w = true;
                z8j.t = i;
                if (!(i > 0)) {
                    ValueAnimator valueAnimator = z8j.l;
                    h9j h9j = new h9j(z8j);
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        z = false;
                    }
                    if (z) {
                        valueAnimator.addListener(new a9j(h9j));
                    } else {
                        h9j.invoke();
                    }
                } else if (z8j.s) {
                    ValueAnimator valueAnimator2 = z8j.l;
                    if (valueAnimator2 != null) {
                        valueAnimator2.end();
                    }
                    z8j.o(false);
                } else {
                    ValueAnimator valueAnimator3 = z8j.l;
                    if (valueAnimator3 != null) {
                        valueAnimator3.end();
                    }
                    TextView textView = z8j.m;
                    if (textView != null) {
                        z8j.l(textView, 1.0f, 0.0f, new g9j(textView, z8j)).start();
                    }
                }
            }
        } else {
            v9j v9j = this.this$0;
            if (!v9j.f) {
                t3c.a().removeCallbacks(this.this$0.g);
                return;
            }
            h6i h6i = v9j.f11155a;
            if (h6i != null) {
                h6i.b();
            }
        }
    }
}
