package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class puh implements vba {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewSection f8693a;

    public /* synthetic */ puh(PreviewSection previewSection) {
        this.f8693a = previewSection;
    }

    @Override // com.oplus.aiunit.vision.vba
    public final void a(boolean z, float f, Integer num) {
        doj doj = PreviewSection.e0;
        PreviewSection previewSection = this.f8693a;
        Intrinsics.checkNotNullParameter(previewSection, "this$0");
        kg8.b("PreviewSection", 3, "onBrightnessScale: toggle " + z + ", scale " + f);
        han.e(previewSection.j, "PreviewVM/HdrSdrRatio", Float.valueOf(f));
        EditingSurfaceView editingSurfaceView = previewSection.r;
        if (editingSurfaceView != null) {
            editingSurfaceView.c(seb.d.a(pkd.d, "deviceHdrSdrRatio"), Float.valueOf(f));
        }
    }
}
