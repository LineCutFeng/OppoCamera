package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.content.Context;
import android.transition.Fade;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.oplus.gallery.sharepage.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PanelBackgroundFadeTransition.kt */
/* loaded from: classes10.dex */
public final class fre extends Fade {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4255a;

    public fre(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4255a = context;
        addTarget(R$id.sharepage_panel_background);
        setInterpolator(new COUIEaseInterpolator());
    }

    @Override // android.transition.Fade, android.transition.Visibility
    public final Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        long j;
        Intrinsics.checkNotNullParameter(view, "view");
        Animator onAppear = super.onAppear(viewGroup, view, transitionValues, transitionValues2);
        if (onAppear == null) {
            return null;
        }
        if (COUIPanelMultiWindowUtils.isSmallScreen(this.f4255a, null)) {
            j = 400;
        } else {
            j = 167;
        }
        onAppear.setDuration(j);
        return onAppear;
    }

    @Override // android.transition.Fade, android.transition.Visibility
    public final Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        long j;
        Intrinsics.checkNotNullParameter(view, "view");
        Animator onDisappear = super.onDisappear(viewGroup, view, transitionValues, transitionValues2);
        if (onDisappear == null) {
            return null;
        }
        if (COUIPanelMultiWindowUtils.isSmallScreen(this.f4255a, null)) {
            j = 400;
        } else {
            j = 167;
        }
        onDisappear.setDuration(j);
        return onDisappear;
    }
}
