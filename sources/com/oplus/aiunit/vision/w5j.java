package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.mtb;
import com.oplus.gallery.basebiz.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RotateDialogChainAlert.kt */
/* loaded from: classes8.dex */
public final class w5j implements y2a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11571a;
    public final String b;
    public final int c;
    public final boolean d;
    public final boolean e = false;
    public String f;
    public b3a<w5j> g;
    public pca<w5j> h;
    public mtb i;

    public w5j(Context context, String str, int i, boolean z) {
        this.f11571a = context;
        this.b = str;
        this.c = i;
        this.d = z;
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void dismiss() {
        mtb mtb;
        mtb mtb2 = this.i;
        boolean z = false;
        if (mtb2 != null && mtb2.f()) {
            z = true;
        }
        if (z && (mtb = this.i) != null) {
            mtb.b();
        }
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void show() {
        mtb.a aVar;
        String str;
        boolean z = this.d;
        String str2 = this.b;
        boolean z2 = false;
        Context context = this.f11571a;
        if (z) {
            yj8 yj8 = new yj8(this, 2);
            String str3 = this.f;
            if (str3 == null || str3.length() == 0) {
                z2 = true;
            }
            if (z2) {
                str = context.getString(R$string.common_cancel);
            } else {
                str = this.f;
            }
            aVar = new mtb.a(context, true);
            aVar.f8573a.setNegativeButton((CharSequence) str, (DialogInterface.OnClickListener) yj8);
            aVar.e = str2;
        } else {
            aVar = new mtb.a(context, false);
            aVar.e = str2;
            aVar.e(false);
        }
        aVar.f(this.e);
        aVar.h(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.v5j
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                w5j w5j = w5j.this;
                Intrinsics.checkNotNullParameter(w5j, "this$0");
                Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
                Intrinsics.checkNotNullParameter(keyEvent, NotificationCompat.CATEGORY_EVENT);
                pca<w5j> pca = w5j.h;
                if (pca != null) {
                    return pca.a(w5j, i, keyEvent);
                }
                return false;
            }
        });
        mtb mtb = (mtb) aVar.a();
        mtb.k();
        this.i = mtb;
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final int type() {
        return this.c;
    }
}
