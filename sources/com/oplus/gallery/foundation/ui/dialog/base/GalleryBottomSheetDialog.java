package com.oplus.gallery.foundation.ui.dialog.base;

import android.content.Context;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.oplus.aiunit.vision.s6o;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryBottomSheetDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/foundation/ui/dialog/base/GalleryBottomSheetDialog;", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class GalleryBottomSheetDialog extends COUIBottomSheetDialog {
    @JvmOverloads
    public GalleryBottomSheetDialog() {
        throw null;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryBottomSheetDialog(Context context, int i) {
        super(context, i, 0.0f, 0.0f);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, android.app.Dialog
    public void show() {
        super.show();
        s6o.a();
    }
}
