package com.oplus.aiunit.vision;

import android.content.Context;
import android.transition.Transition;
import com.oplus.gallery.addon.app.OplusJankWrapper;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Transition.kt */
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$1\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$4\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$5\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$3\n+ 6 ShareViewBinding.kt\ncom/oplus/gallery/sharepage/view/ShareViewBinding\n*L\n1#1,86:1\n70#2:87\n73#3:88\n74#4:89\n72#5:90\n780#6,2:91\n*E\n"})
/* loaded from: classes10.dex */
public final class aak implements Transition.TransitionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f1842a;

    public aak(Context context) {
        this.f1842a = context;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        boolean z = OplusJankWrapper.f13292a;
        OplusJankWrapper.a(this.f1842a, "ENTER_SHARE_ANIMATION", true, 15);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }
}
