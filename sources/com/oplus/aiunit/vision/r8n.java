package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.statement.COUILinkMovementMethod;
import com.oplus.aiunit.vision.n2l;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserAgreementDialogChainAlert.kt */
/* loaded from: classes8.dex */
public final class r8n implements y2a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9332a;
    public final int b;
    public int c;
    public int d;
    public int e;
    public n2l f = new n2l(0, (int[]) null, (n2l.a[]) null, 14);
    public b3a<r8n> g;
    public d3a<r8n> h;
    public pca<r8n> i;
    public AlertDialog j;

    public r8n(Context context, int i) {
        this.f9332a = context;
        this.b = i;
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void dismiss() {
        AlertDialog alertDialog;
        AlertDialog alertDialog2 = this.j;
        boolean z = false;
        if (alertDialog2 != null && alertDialog2.isShowing()) {
            z = true;
        }
        if (z && (alertDialog = this.j) != null) {
            alertDialog.dismiss();
        }
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void show() {
        TextView textView;
        Context context = this.f9332a;
        AlertDialog create = new COUIAlertDialogBuilder(context).mo84setTitle(this.c).setMessage(this.f.a(context)).setNegativeButton(this.d, (DialogInterface.OnClickListener) new xve(this, 1)).setPositiveButton(this.e, (DialogInterface.OnClickListener) new ak8(this, 2)).create();
        this.j = create;
        if (create != null) {
            create.setCanceledOnTouchOutside(false);
        }
        AlertDialog alertDialog = this.j;
        if (alertDialog != null) {
            alertDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.q8n
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    r8n r8n = r8n.this;
                    Intrinsics.checkNotNullParameter(r8n, "this$0");
                    pca<r8n> pca = r8n.i;
                    if (pca != null) {
                        return pca.a(r8n, i, keyEvent);
                    }
                    return false;
                }
            });
        }
        AlertDialog alertDialog2 = this.j;
        if (alertDialog2 != null) {
            alertDialog2.show();
        }
        AlertDialog alertDialog3 = this.j;
        if (alertDialog3 != null) {
            textView = (TextView) alertDialog3.findViewById(16908299);
        } else {
            textView = null;
        }
        if (textView != null) {
            textView.setMovementMethod(COUILinkMovementMethod.INSTANCE);
        }
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final int type() {
        return this.b;
    }
}
