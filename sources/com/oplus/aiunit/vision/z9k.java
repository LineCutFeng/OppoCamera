package com.oplus.aiunit.vision;

import android.content.Context;
import android.transition.Transition;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.addon.app.OplusJankWrapper;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: Transition.kt */
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 ShareViewBinding.kt\ncom/oplus/gallery/sharepage/view/ShareViewBinding\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$4\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$5\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$3\n+ 6 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$2\n*L\n1#1,86:1\n783#2,4:87\n73#3:91\n74#4:92\n72#5:93\n71#6:94\n*E\n"})
/* loaded from: classes10.dex */
public final class z9k implements Transition.TransitionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareViewBinding f12897a;
    public final /* synthetic */ Context b;

    public z9k(ShareViewBinding shareViewBinding, Context context) {
        this.f12897a = shareViewBinding;
        this.b = context;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        jce jce;
        ShareInnerViewModel shareInnerViewModel = this.f12897a.T;
        if (shareInnerViewModel != null) {
            shareInnerViewModel.g0 = false;
        }
        if (!(shareInnerViewModel == null || (jce = shareInnerViewModel.T) == null)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(jce.f5837a), tfj.f(Dispatchers.INSTANCE), null, new ice(jce, null), 2, null);
        }
        boolean z = OplusJankWrapper.f13292a;
        OplusJankWrapper.b(15, this.b);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
    }
}
