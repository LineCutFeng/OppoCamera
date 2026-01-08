package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class im9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5554a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ im9(int i, int i2, Object obj) {
        this.f5554a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorLinearListView editorLinearListView;
        int i = this.f5554a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                mm9 mm9 = (mm9) obj;
                Intrinsics.checkNotNullParameter(mm9, "this$0");
                mm9.getClass();
                t3c.a().post(new b9(mm9, 1));
                if (i2 == 1) {
                    kim.g(R$string.common_collage_low_memory_to_save);
                } else if (i2 == 2) {
                    kim.g(R$string.base_heif_convert_fail_content);
                } else if (i2 == 3) {
                    kim.g(R$string.base_heif_convert_fail_content);
                }
                gxc.m(mm9, "result_failed", null, new gxc.c("failed_unknown", null), false, 10);
                return;
            default:
                cc6 cc6 = (cc6) obj;
                Intrinsics.checkNotNullParameter(cc6, "this$0");
                cc6.V.b();
                BeautyFeatureType beautyFeatureType = BeautyFeatureType.LOCAL;
                n4a n4a = cc6.V;
                if (((n4a.b() == BeautyFeatureType.IPU && !cc6.B0().contains(Integer.valueOf(i2))) || n4a.b() == BeautyFeatureType.LOCAL) && (editorLinearListView = cc6.o) != null) {
                    editorLinearListView.scrollToPosition(i2);
                    return;
                }
                return;
        }
    }
}
