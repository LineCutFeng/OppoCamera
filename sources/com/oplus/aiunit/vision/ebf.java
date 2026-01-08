package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoCastingDeviceListDialog.kt */
/* loaded from: classes9.dex */
public final class ebf extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoCastingDeviceListDialog f3620a;

    public ebf(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
        this.f3620a = photoCastingDeviceListDialog;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationEnd(animator, z);
        if (z && (frameLayout = this.f3620a.n) != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationStart(animator, z);
        if (!z) {
            PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.f3620a;
            FrameLayout frameLayout = photoCastingDeviceListDialog.n;
            if (frameLayout != null) {
                frameLayout.setAlpha(0.0f);
            }
            FrameLayout frameLayout2 = photoCastingDeviceListDialog.n;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
        }
    }
}
