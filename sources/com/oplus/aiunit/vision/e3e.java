package com.oplus.aiunit.vision;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveSlowMotionRecommendDialog.kt */
/* loaded from: classes9.dex */
public final class e3e extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OliveSlowMotionRecommendDialog f3525a;

    public e3e(OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog) {
        this.f3525a = oliveSlowMotionRecommendDialog;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f3525a.f14392a.getResources().getDimension(R$dimen.common_video_guide_radius));
    }
}
