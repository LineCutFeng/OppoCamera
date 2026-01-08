package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Rect;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.ui.widget.GalleryLineTextView;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ktn implements qpm {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6470a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ktn(Object obj, int i) {
        this.f6470a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.qpm
    public final void a(Matrix matrix) {
        int i;
        int i2;
        int i3 = this.f6470a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                WatermarkMasterSection watermarkMasterSection = (WatermarkMasterSection) obj;
                int i4 = WatermarkMasterSection.F0;
                Intrinsics.checkNotNullParameter(watermarkMasterSection, "this$0");
                Intrinsics.checkNotNullParameter(matrix, "it");
                watermarkMasterSection.getClass();
                float f = matrix.getMatrix()[13];
                GalleryLineTextView galleryLineTextView = watermarkMasterSection.A;
                if (galleryLineTextView != null && galleryLineTextView.getVisibility() != 8) {
                    if (watermarkMasterSection.t0 == 0) {
                        int C = watermarkMasterSection.C(watermarkMasterSection.c.Y().k());
                        Resources resources = watermarkMasterSection.g;
                        if (resources != null) {
                            i = resources.getDimensionPixelSize(R$dimen.photo_editor_xpan_watermark_camera_desc_line_height);
                        } else {
                            i = 0;
                        }
                        if (C == WatermarkMasterSection.F0) {
                            if (resources != null) {
                                i2 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_master_xpan_title_margin_top);
                                watermarkMasterSection.t0 = i + i2;
                            }
                            i2 = 0;
                            watermarkMasterSection.t0 = i + i2;
                        } else {
                            if (resources != null) {
                                i2 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_master_preview_margin_top_land);
                                watermarkMasterSection.t0 = i + i2;
                            }
                            i2 = 0;
                            watermarkMasterSection.t0 = i + i2;
                        }
                    }
                    float f2 = (float) watermarkMasterSection.t0;
                    if (f < f2) {
                        galleryLineTextView.setClipBounds(new Rect(0, 0, galleryLineTextView.getWidth(), galleryLineTextView.getHeight() - ((int) (f2 - f))));
                        return;
                    }
                    galleryLineTextView.setClipBounds(null);
                    return;
                }
                return;
            default:
                rsh rsh = (rsh) obj;
                Intrinsics.checkNotNullParameter(rsh, "this$0");
                Intrinsics.checkNotNullParameter(matrix, "contentTransform");
                if (rsh.i.get()) {
                    rsh.c(matrix, rsh.f, false);
                    return;
                }
                return;
        }
    }
}
