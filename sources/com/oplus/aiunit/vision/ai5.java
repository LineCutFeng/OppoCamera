package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.widget.Button;
import androidx.lifecycle.LifecycleOwner;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.uikit.responsiveui.c;
import com.support.dialog.R$style;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DialogChainAlert.kt */
/* loaded from: classes8.dex */
public final class ai5 implements y2a, c {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1941a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public b3a<ai5> i;
    public d3a<ai5> j;
    public c3a<ai5> k;
    public pca<ai5> l;
    public er4 m;

    public ai5(Context context, String str, String str2, int i, String str3, String str4, String str5, int i2) {
        BaseActivity baseActivity;
        this.f1941a = context;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = i2;
        if (context instanceof BaseActivity) {
            baseActivity = (BaseActivity) context;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            baseActivity.w((LifecycleOwner) context, this);
        }
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void dismiss() {
        BaseActivity baseActivity;
        er4 er4 = this.m;
        boolean z = false;
        if (er4 != null && er4.f()) {
            z = true;
        }
        if (z) {
            er4 er42 = this.m;
            if (er42 != null) {
                er42.b();
            }
            Context context = this.f1941a;
            if (context instanceof BaseActivity) {
                baseActivity = (BaseActivity) context;
            } else {
                baseActivity = null;
            }
            if (baseActivity != null) {
                baseActivity.l(this);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void show() {
        boolean z;
        boolean z2;
        Button l;
        er4.a aVar = new er4.a(this.f1941a, R$style.COUIAlertDialog_List_Bottom);
        String str = this.c;
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setMessage((CharSequence) str);
        aVar.q(null);
        boolean z3 = false;
        aVar.e(false);
        aVar.j(this.b);
        String str2 = this.e;
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            cOUIAlertDialogBuilder.setNegativeButton((CharSequence) str2, (DialogInterface.OnClickListener) new iwe(this, 1));
        }
        String str3 = this.f;
        if (str3 == null || str3.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            cOUIAlertDialogBuilder.setPositiveButton((CharSequence) str3, (DialogInterface.OnClickListener) new jwe(this, 1));
        }
        String str4 = this.g;
        if (str4 == null || str4.length() == 0) {
            z3 = true;
        }
        if (!z3) {
            aVar.o(str4, new kwe(this, 1));
        }
        if (this.l != null) {
            cOUIAlertDialogBuilder.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.zh5
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    ai5 ai5 = ai5.this;
                    Intrinsics.checkNotNullParameter(ai5, "this$0");
                    pca<ai5> pca = ai5.l;
                    if (pca != null) {
                        return pca.a(ai5, i, keyEvent);
                    }
                    return false;
                }
            });
        }
        er4 k = aVar.a();
        k.k();
        int i = this.h;
        if (!(i == 0 || (l = k.l(-3)) == null)) {
            l.setTextColor(i);
        }
        this.m = k;
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final int type() {
        return this.d;
    }
}
