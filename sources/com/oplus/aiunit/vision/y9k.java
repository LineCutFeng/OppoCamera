package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class y9k extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareViewBinding f12461a;

    public y9k(ShareViewBinding shareViewBinding) {
        this.f12461a = shareViewBinding;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        jce jce;
        Intrinsics.checkNotNullParameter(animator, "animation");
        ShareInnerViewModel shareInnerViewModel = this.f12461a.T;
        if (shareInnerViewModel != null && (jce = shareInnerViewModel.T) != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(jce.f5837a), tfj.f(Dispatchers.INSTANCE), null, new ice(jce, null), 2, null);
        }
    }
}
