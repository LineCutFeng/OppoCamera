package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.SpringFestivalWatermarkStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorWatermarkUIController.kt */
/* loaded from: classes10.dex */
public final class ox6 implements CustomInfoEditDialogHelper.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dx6 f8261a;
    public final /* synthetic */ int b;

    public ox6(dx6 dx6, int i) {
        this.f8261a = dx6;
        this.b = i;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void a() {
        ArrayList<sl6> arrayList;
        dx6 dx6 = this.f8261a;
        CustomInfoEditDialogHelper customInfoEditDialogHelper = dx6.r0;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        SpringFestivalWatermarkStyleAdapter springFestivalWatermarkStyleAdapter = dx6.V;
        int i = this.b;
        if (springFestivalWatermarkStyleAdapter != null) {
            springFestivalWatermarkStyleAdapter.L(i);
        }
        if (i == SpringFestivalStyle.LOTS.ordinal() && (arrayList = dx6.z0) != null) {
            arrayList.get(i).setTextId(R$string.picture_editor_text_watermark_spring_festival_lots_again);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void c(String str) {
        String str2;
        jsn jsn;
        k4l k4l;
        jsn jsn2;
        jsn jsn3;
        k4l k4l2;
        k4l g;
        dx6 dx6 = this.f8261a;
        CustomInfoEditDialogHelper customInfoEditDialogHelper = dx6.r0;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        int ordinal = SpringFestivalStyle.CUSTOM.ordinal();
        isn C0 = dx6.C0();
        if (C0 != null) {
            isn C02 = dx6.C0();
            if (C02 == null || (jsn3 = C02.e) == null) {
                jsn2 = null;
            } else {
                isn C03 = dx6.C0();
                if (C03 == null || (g = C03.g()) == null) {
                    k4l2 = null;
                } else {
                    k4l2 = new k4l(g.f6150a, g.b, str);
                }
                jsn2 = jsn.a(jsn3, null, null, null, null, null, null, null, k4l2, null, null, null, false, 8063);
            }
            C0.e = jsn2;
        }
        x9e x9e = dx6.W;
        if (x9e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onEditorStateIconListener");
            x9e = null;
        }
        x9e.f(ordinal);
        StringBuilder sb = new StringBuilder("[setSpringWatermarkCustomInfo] customInfo");
        isn C04 = dx6.C0();
        if (C04 == null || (jsn = C04.e) == null || (k4l = jsn.h) == null) {
            str2 = null;
        } else {
            str2 = k4l.c;
        }
        zr2.e(sb, str2, "EditorWatermarkUIController", null);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void b(String str) {
    }
}
