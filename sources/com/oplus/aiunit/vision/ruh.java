package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ruh implements pc3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewSection f9637a;

    public /* synthetic */ ruh(PreviewSection previewSection) {
        this.f9637a = previewSection;
    }

    @Override // com.oplus.aiunit.vision.pc3
    public final void a(RectF rectF) {
        doj doj = PreviewSection.e0;
        PreviewSection previewSection = this.f9637a;
        Intrinsics.checkNotNullParameter(previewSection, "this$0");
        Intrinsics.checkNotNullParameter(rectF, "it");
        han.e(previewSection.j, "PreviewVM/PreviewClipRect", rectF);
    }
}
