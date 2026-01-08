package com.oplus.aiunit.vision;

import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import com.oplus.aiunit.vision.ea4;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class uv4 implements PanelDialog.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10989a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uv4(Object obj, int i) {
        this.f10989a = i;
        this.b = obj;
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog.f
    public final void onDismiss() {
        int i = this.f10989a;
        Object obj = this.b;
        switch (i) {
            case 0:
                zv4 zv4 = (zv4) obj;
                Intrinsics.checkNotNullParameter(zv4, "this$0");
                kg8.e("CopyToOperation", "setOnDismissListener", null);
                if (zv4.y == null) {
                    kg8.e("CopyToOperation", "setOnDismissListener: callbackBundle is null", null);
                    zv4.B(BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, 0)));
                    return;
                }
                return;
            default:
                ea4 ea4 = (ea4) obj;
                Lazy<Long> lazy = ea4.k;
                Intrinsics.checkNotNullParameter(ea4, "this$0");
                ea4.i = ea4.c.a(ea4.i, null, null, 0, false, null, 23);
                return;
        }
    }
}
