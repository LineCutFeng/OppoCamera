package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class suh implements ege {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewSection f10088a;

    public /* synthetic */ suh(PreviewSection previewSection) {
        this.f10088a = previewSection;
    }

    @Override // com.oplus.aiunit.vision.ege
    public final void a(zw0 zw0) {
        doj doj = PreviewSection.e0;
        PreviewSection previewSection = this.f10088a;
        Intrinsics.checkNotNullParameter(previewSection, "this$0");
        Intrinsics.checkNotNullParameter(zw0, "it");
        mth i0 = previewSection.i0();
        iy0 iy0 = new iy0(zw0);
        Intrinsics.checkNotNullParameter(iy0, "<set-?>");
        i0.f = iy0;
        han.e(previewSection.j, "PreviewVM/CurrentOperation", zw0);
    }
}
