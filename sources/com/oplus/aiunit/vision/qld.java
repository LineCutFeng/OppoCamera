package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import androidx.appcompat.app.AlertDialog;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NormalStatementDialogChainAlert.kt */
/* loaded from: classes8.dex */
public final class qld implements y2a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9048a;
    public final int b;
    public int c;
    public int d;
    public int e;
    public n2l f = new n2l(0, (int[]) null, (n2l.a[]) null, 14);
    public n2l g = new n2l(0, (int[]) null, (n2l.a[]) null, 14);
    public b3a<qld> h;
    public d3a<qld> i;
    public pca<qld> j;
    public AlertDialog k;

    public qld(Context context, int i) {
        this.f9048a = context;
        this.b = i;
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void dismiss() {
        AlertDialog alertDialog;
        AlertDialog alertDialog2 = this.k;
        boolean z = false;
        if (alertDialog2 != null && alertDialog2.isShowing()) {
            z = true;
        }
        if (z && (alertDialog = this.k) != null) {
            alertDialog.dismiss();
        }
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void show() {
        Context context = this.f9048a;
        NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(context);
        normalStatementBuilder.a(this.f.a(context));
        normalStatementBuilder.b(this.g.a(context));
        this.k = normalStatementBuilder.mo84setTitle(this.c).setPositiveButton(this.e, (DialogInterface.OnClickListener) new nld(this, 0)).setNegativeButton(this.d, (DialogInterface.OnClickListener) new old(this, 0)).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.pld
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                qld qld = qld.this;
                Intrinsics.checkNotNullParameter(qld, "this$0");
                pca<qld> pca = qld.j;
                if (pca != null) {
                    return pca.a(qld, i, keyEvent);
                }
                return false;
            }
        }).show();
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final int type() {
        return this.b;
    }
}
