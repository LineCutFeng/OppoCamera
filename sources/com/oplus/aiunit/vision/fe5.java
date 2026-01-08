package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.aiunit.vision.ae5;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class fe5 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ae5 f4094a;

    /* compiled from: DetailInfoViewWrapper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ae5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ae5 ae5) {
            super(0);
            this.this$0 = ae5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAnimationEnd transition finish targetState: " + this.this$0.i;
        }
    }

    public fe5(ae5 ae5) {
        this.f4094a = ae5;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        ae5 ae5 = this.f4094a;
        ae5.h = ae5.i;
        Lazy<Boolean> lazy = ae5.q;
        if (ae5.b.a()) {
            kg8.c("DetailInfoViewWrapper", 3, new a(ae5));
        }
        hy0 hy0 = ae5.i;
        if (ae5.b.a()) {
            kg8.c("DetailInfoViewWrapper", 3, new de5(hy0));
        }
    }
}
