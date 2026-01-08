package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.support.dialog.R$style;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseAnchorDialog.kt */
/* loaded from: classes9.dex */
public abstract class an1<T> extends tm1<T> {
    public final a<? extends an1<T>> e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public an1(a<? extends an1<T>> aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "anchorBuilder");
        this.e = aVar;
        int i = d().getResources().getConfiguration().smallestScreenWidthDp;
    }

    public static void n(an1 an1) {
        an1.getClass();
        kg8.e("BaseAnchorDialog", "update: false", null);
    }

    @Override // com.oplus.aiunit.vision.tm1
    public final void k() {
        boolean z;
        int i;
        AlertDialog alertDialog;
        Window window;
        s6o.a();
        a<? extends an1<T>> aVar = this.e;
        Context c = aVar.c();
        Intrinsics.checkNotNullExpressionValue(c, "<get-context>(...)");
        Activity b = pn1.b(c);
        boolean z2 = true;
        if (b == null || !b.isFinishing()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (b == null || !b.isDestroyed()) {
                z2 = false;
            }
            if (!z2) {
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                cOUIAlertDialogBuilder.setWindowGravity(80);
                Integer num = aVar.e;
                if (num != null) {
                    i = num.intValue();
                } else {
                    i = R$style.Animation_COUI_Dialog;
                }
                cOUIAlertDialogBuilder.setWindowAnimStyle(i);
                l();
                AlertDialog show = aVar.d().show(null);
                Boolean bool = aVar.d;
                if (bool != null) {
                    show.setCanceledOnTouchOutside(bool.booleanValue());
                }
                Intrinsics.checkNotNullExpressionValue(show, "apply(...)");
                this.b = show;
                if (!(!csd.b(34) || (alertDialog = this.b) == null || (window = alertDialog.getWindow()) == null)) {
                    window.addFlags(Integer.MIN_VALUE);
                }
                aVar.getClass();
                g();
                return;
            }
        }
        kg8.l("BaseAnchorDialog", 3, "[show] activity is destroyed", null);
    }

    public final void m() {
        this.e.getClass();
        n(this);
    }

    /* compiled from: BaseAnchorDialog.kt */
    /* loaded from: classes9.dex */
    public static abstract class a<T extends an1<?>> extends pn1<T> {
        public Integer e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, int i) {
            super(i, context, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public final void k(View view) {
            kg8.e("BaseAnchorDialog", "setAnchorView src:null,set:" + view, null);
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(@StyleRes int i, Context context, @StyleRes Integer num) {
            super(i, context, num);
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    public void l() {
    }
}
