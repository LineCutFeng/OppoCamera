package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.ImageView;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkMasterStyleAdapter.kt */
/* loaded from: classes10.dex */
public final class cun extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageView f3000a;
    public final /* synthetic */ WatermarkMasterStyleAdapter b;

    public cun(ImageView imageView, WatermarkMasterStyleAdapter watermarkMasterStyleAdapter) {
        this.f3000a = imageView;
        this.b = watermarkMasterStyleAdapter;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationEnd(animator);
        ImageView imageView = this.f3000a;
        if (imageView != null) {
            imageView.setImageResource(R$drawable.picture3d_editor_ic_watermark_master_edit);
        }
        WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = this.b;
        AnimatorSet animatorSet = watermarkMasterStyleAdapter.u;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        watermarkMasterStyleAdapter.u = null;
    }
}
