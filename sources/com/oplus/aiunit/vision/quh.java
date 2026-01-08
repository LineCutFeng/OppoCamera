package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class quh implements qpm {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewSection f9176a;

    public /* synthetic */ quh(PreviewSection previewSection) {
        this.f9176a = previewSection;
    }

    @Override // com.oplus.aiunit.vision.qpm
    public final void a(Matrix matrix) {
        doj doj = PreviewSection.e0;
        PreviewSection previewSection = this.f9176a;
        Intrinsics.checkNotNullParameter(previewSection, "this$0");
        Intrinsics.checkNotNullParameter(matrix, "it");
        mth i0 = previewSection.i0();
        EditingSurfaceView editingSurfaceView = previewSection.r;
        if (editingSurfaceView != null) {
            editingSurfaceView.setDatasAndRender(new PreviewSection.e(matrix, i0, previewSection));
        }
    }
}
