package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.preview.LayoutChaneAnimationType;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ouh implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewSection f8230a;

    public /* synthetic */ ouh(PreviewSection previewSection) {
        this.f8230a = previewSection;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        LayoutChaneAnimationType layoutChaneAnimationType;
        RectF rectF;
        doj doj = PreviewSection.e0;
        PreviewSection previewSection = this.f8230a;
        Intrinsics.checkNotNullParameter(previewSection, "this$0");
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        int i11 = i3 - i;
        int i12 = i4 - i2;
        if (i9 != i11 || i10 != i12) {
            mx0 mx0 = previewSection.s;
            if (mx0 == null || (rectF = mx0.v) == null || rectF.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                layoutChaneAnimationType = LayoutChaneAnimationType.EVOLUTION;
            } else {
                layoutChaneAnimationType = LayoutChaneAnimationType.REVERT;
            }
            vpa vpa = previewSection.j;
            han.e(vpa, "PreviewVM/PreviewExeType", layoutChaneAnimationType);
            han.e(vpa, "PreviewVM/ReplySurfaceSize", new Size(i11, i12));
            mx0 mx02 = previewSection.s;
            if (mx02 != null) {
                mx02.q(new RectF((float) i, (float) i2, (float) i3, (float) i4));
            }
        }
    }
}
