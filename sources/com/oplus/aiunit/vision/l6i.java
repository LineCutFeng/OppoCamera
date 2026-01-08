package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.h6i;
import com.oplus.gallery.basebiz.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProgressDialogChainAlert.kt */
/* loaded from: classes8.dex */
public final class l6i implements y2a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6646a;
    public final String b;
    public final int c;
    public final boolean d;
    public final int e;
    public final boolean f = false;
    public String g;
    public String h;
    public b3a<l6i> i;
    public d3a<l6i> j;
    public pca<l6i> k;
    public h6i l;

    public l6i(Context context, String str, int i, boolean z, int i2) {
        this.f6646a = context;
        this.b = str;
        this.c = i;
        this.d = z;
        this.e = i2;
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void dismiss() {
        h6i h6i;
        h6i h6i2 = this.l;
        boolean z = false;
        if (h6i2 != null && h6i2.f()) {
            z = true;
        }
        if (z && (h6i = this.l) != null) {
            h6i.b();
        }
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void show() {
        h6i.a aVar;
        boolean z;
        String str;
        boolean z2 = this.d;
        Context context = this.f6646a;
        if (z2) {
            boolean z3 = true;
            vve vve = new vve(this, 1);
            String str2 = this.g;
            if (str2 == null || str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str = context.getString(R$string.common_cancel);
            } else {
                str = this.g;
            }
            aVar = new h6i.a(context, true);
            String str3 = this.h;
            if (!(str3 == null || str3.length() == 0)) {
                z3 = false;
            }
            if (!z3) {
                aVar.l(this.h, new j6i(this, 0));
            }
            aVar.f8573a.setNegativeButton((CharSequence) str, (DialogInterface.OnClickListener) vve);
        } else {
            aVar = new h6i.a(context, false);
            aVar.e(false);
        }
        aVar.j(this.b);
        aVar.f(this.f);
        aVar.h(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.k6i
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                l6i l6i = l6i.this;
                Intrinsics.checkNotNullParameter(l6i, "this$0");
                Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
                Intrinsics.checkNotNullParameter(keyEvent, NotificationCompat.CATEGORY_EVENT);
                pca<l6i> pca = l6i.k;
                if (pca != null) {
                    return pca.a(l6i, i, keyEvent);
                }
                return false;
            }
        });
        h6i k = aVar.a();
        k.k();
        this.l = k;
        k.n(this.e);
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final int type() {
        return this.c;
    }
}
