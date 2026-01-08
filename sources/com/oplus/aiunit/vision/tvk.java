package com.oplus.aiunit.vision;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.gallery.timelinepage.slotcarouse.SlotCarouselView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlotCarouselController.kt */
/* loaded from: classes10.dex */
public final class tvk extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SlotCarouselView f10552a;
    public final /* synthetic */ float b;

    public tvk(SlotCarouselView slotCarouselView, float f) {
        this.f10552a = slotCarouselView;
        this.b = f;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        SlotCarouselView slotCarouselView = this.f10552a;
        outline.setRoundRect(0, 0, slotCarouselView.getWidth(), slotCarouselView.getHeight(), this.b);
    }
}
