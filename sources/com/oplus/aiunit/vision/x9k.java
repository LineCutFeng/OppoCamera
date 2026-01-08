package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.coui.appcompat.panel.COUIViewMarginUtil;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.widget.RoundLinearLayout;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 ShareViewBinding.kt\ncom/oplus/gallery/sharepage/view/ShareViewBinding\n*L\n1#1,432:1\n1417#2,15:433\n*E\n"})
/* loaded from: classes10.dex */
public final class x9k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f12021a;
    public final /* synthetic */ ShareViewBinding b;

    public x9k(View view, ShareViewBinding shareViewBinding) {
        this.f12021a = view;
        this.b = shareViewBinding;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        ShareViewBinding shareViewBinding = this.b;
        RoundLinearLayout roundLinearLayout = shareViewBinding.f;
        if (roundLinearLayout != null) {
            View view = this.f12021a;
            boolean isSmallScreen = COUIPanelMultiWindowUtils.isSmallScreen(view.getContext(), null);
            int margin = COUIViewMarginUtil.getMargin(roundLinearLayout, 3) + roundLinearLayout.getMeasuredHeight();
            if (isSmallScreen) {
                roundLinearLayout.setTranslationY((float) margin);
            }
            jbk jbk = new jbk();
            shareViewBinding.b0 = jbk;
            y9k y9k = new y9k(shareViewBinding);
            Intrinsics.checkNotNullParameter(roundLinearLayout, "view");
            Intrinsics.checkNotNullParameter(view, "backgroundView");
            Intrinsics.checkNotNullParameter(y9k, "listener");
            AnimatorSet animatorSet = jbk.f5828a;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
            }
            AnimatorSet animatorSet2 = jbk.f5828a;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            jbk.f5828a = null;
            jbk.f5828a = new AnimatorSet();
            if (isSmallScreen) {
                list = CollectionsKt.listOf((Object[]) new ValueAnimator[]{jbk.c(margin, 0, roundLinearLayout), jbk.a(true, 400, view)});
            } else {
                list = CollectionsKt.listOf((Object[]) new ValueAnimator[]{jbk.a(true, 167, view), jbk.b(true, roundLinearLayout)});
            }
            AnimatorSet animatorSet3 = jbk.f5828a;
            if (animatorSet3 != null) {
                animatorSet3.playTogether(list);
            }
            AnimatorSet animatorSet4 = jbk.f5828a;
            if (animatorSet4 != null) {
                animatorSet4.addListener(y9k);
            }
            AnimatorSet animatorSet5 = jbk.f5828a;
            if (animatorSet5 != null) {
                animatorSet5.start();
            }
        }
    }
}
