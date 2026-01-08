package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ViewAnimationExt.kt */
@SourceDebugExtension({"SMAP\nViewAnimationExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExt.kt\ncom/oplus/gallery/foundation/util/ext/ViewAnimationExtKt$fadeIn$listener$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,296:1\n262#2,2:297\n*S KotlinDebug\n*F\n+ 1 ViewAnimationExt.kt\ncom/oplus/gallery/foundation/util/ext/ViewAnimationExtKt$fadeIn$listener$1\n*L\n182#1:297,2\n*E\n"})
/* loaded from: classes9.dex */
public final class iln extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f5547a;
    public final /* synthetic */ Function1<Animator, Unit> b;
    public final /* synthetic */ Function1<Animator, Unit> c;

    public iln(TextView textView, Function1 function1, Function1 function12) {
        this.f5547a = textView;
        this.b = function1;
        this.c = function12;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.c.invoke(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f5547a.setVisibility(0);
        this.b.invoke(animator);
    }
}
