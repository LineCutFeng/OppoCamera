package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.coui.appcompat.cardview.COUICardView;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoCastingDeviceListDialog.kt */
/* loaded from: classes9.dex */
public final class cbf extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoCastingDeviceListDialog f2709a;

    public cbf(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
        this.f2709a = photoCastingDeviceListDialog;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        COUICardView cOUICardView;
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationEnd(animator, z);
        if (z && (cOUICardView = this.f2709a.o) != null) {
            cOUICardView.setVisibility(8);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationStart(animator, z);
        if (!z) {
            PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.f2709a;
            COUICardView cOUICardView = photoCastingDeviceListDialog.o;
            if (cOUICardView != null) {
                cOUICardView.setAlpha(0.0f);
            }
            COUICardView cOUICardView2 = photoCastingDeviceListDialog.o;
            if (cOUICardView2 != null) {
                cOUICardView2.setVisibility(0);
            }
        }
    }
}
