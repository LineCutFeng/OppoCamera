package com.oplus.aiunit.vision;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import com.oplus.gallery.photoeditor.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterSelector.kt */
/* loaded from: classes10.dex */
public final class q08 extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f8769a;

    public q08(ViewGroup viewGroup) {
        this.f8769a = viewGroup;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        ViewGroup viewGroup = this.f8769a;
        outline.setRoundRect(new Rect(0, 0, viewGroup.getWidth(), viewGroup.getHeight()), viewGroup.getContext().getResources().getDimension(R$dimen.photo_editor_ai_composition_filter_title_corner_radius));
    }
}
