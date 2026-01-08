package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.AiIDPhotoSizeMenuDataAdapter;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.c;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class gc6 implements PanelDialog.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f4525a;

    public /* synthetic */ gc6(c cVar) {
        this.f4525a = cVar;
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog.f
    public final void onDismiss() {
        c cVar = this.f4525a;
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter = cVar.B;
        if (aiIDPhotoSizeMenuDataAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aiIDPhotoSizeMenuDataAdapter = null;
        }
        aiIDPhotoSizeMenuDataAdapter.f = null;
    }
}
