package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class k8f implements yia {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoBrightenSectionCompatLHDR f6219a;

    public k8f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        this.f6219a = photoBrightenSectionCompatLHDR;
    }

    @Override // com.oplus.aiunit.vision.yia
    public final void a(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
        d g0 = this.f6219a.g0();
        if (g0 != null) {
            g0.j(rect);
        }
    }

    @Override // com.oplus.aiunit.vision.yia
    public final void b(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "location");
        COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
        d g0 = this.f6219a.g0();
        if (g0 != null) {
            g0.i(iArr);
        }
    }
}
