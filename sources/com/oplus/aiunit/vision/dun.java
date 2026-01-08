package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.widget.ImageView;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkMasterStyleAdapter.kt */
/* loaded from: classes10.dex */
public final class dun extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageView f3425a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ View c;
    public final /* synthetic */ WatermarkMasterStyleAdapter d;

    public dun(ImageView imageView, boolean z, View view, WatermarkMasterStyleAdapter watermarkMasterStyleAdapter) {
        this.f3425a = imageView;
        this.b = z;
        this.c = view;
        this.d = watermarkMasterStyleAdapter;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        View view;
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationEnd(animator);
        ImageView imageView = this.f3425a;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (this.b && (view = this.c) != null) {
            view.setVisibility(8);
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = this.d;
        AnimatorSet animatorSet = watermarkMasterStyleAdapter.v;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        watermarkMasterStyleAdapter.v = null;
    }
}
