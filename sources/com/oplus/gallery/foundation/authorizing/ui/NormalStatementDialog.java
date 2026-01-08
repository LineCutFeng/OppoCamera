package com.oplus.gallery.foundation.authorizing.ui;

import android.app.Activity;
import android.content.Context;
import com.oplus.gallery.foundation.ui.dialog.base.GalleryUserStatementDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NormalStatementDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/foundation/authorizing/ui/NormalStatementDialog;", "Lcom/oplus/gallery/foundation/ui/dialog/base/GalleryUserStatementDialog;", "libauthorizing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nNormalStatementDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalStatementDialog.kt\ncom/oplus/gallery/foundation/authorizing/ui/NormalStatementDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
/* loaded from: classes9.dex */
public class NormalStatementDialog extends GalleryUserStatementDialog {
    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (!q()) {
            super.dismiss();
        }
    }

    public final boolean q() {
        Activity activity;
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null) {
            return false;
        }
        if (activity.isFinishing() || activity.isDestroyed()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.foundation.ui.dialog.base.GalleryUserStatementDialog, com.coui.appcompat.statement.COUIUserStatementDialog, com.coui.appcompat.panel.COUIBottomSheetDialog, android.app.Dialog
    public final void show() {
        if (!q()) {
            super.show();
        }
    }
}
