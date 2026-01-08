package com.oplus.aiunit.vision;

import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MobileDataConsumeDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class f1d extends Lambda implements Function0<a> {
    final /* synthetic */ g1d this$0;

    /* compiled from: MobileDataConsumeDialogInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a implements y2a {

        /* renamed from: a  reason: collision with root package name */
        public AlertDialog f3925a;
        public final /* synthetic */ g1d b;

        public a(g1d g1d) {
            this.b = g1d;
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final void dismiss() {
            AlertDialog alertDialog = this.f3925a;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final void show() {
            boolean z;
            g1d g1d;
            vn0<D> vn0;
            DocType docType;
            AlertDialog alertDialog = this.f3925a;
            if (alertDialog == null || !alertDialog.isShowing()) {
                z = false;
            } else {
                z = true;
            }
            if (!z && (vn0 = (g1d = this.b).d) != 0 && (docType = (DocType) vn0.f11335a) != null) {
                this.f3925a = new COUIAlertDialogBuilder(g1d.e).setCancelable(false).mo84setTitle(docType.getMobileDataConsumeTitleId()).setNegativeButton(R$string.common_cancel, new ird(g1d, 1)).setPositiveButton(com.support.preference.R$string.dialog_ok, new e1d(g1d, 0)).show();
            }
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final int type() {
            return -1;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f1d(g1d g1d) {
        super(0);
        this.this$0 = g1d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a invoke() {
        return new a(this.this$0);
    }
}
