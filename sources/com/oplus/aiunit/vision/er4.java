package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AlertDialog;
import androidx.preference.R;
import com.support.dialog.R$style;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfirmDialog.kt */
/* loaded from: classes9.dex */
public final class er4 extends tm1<er4> {
    public final a e;

    public er4(a aVar) {
        super(aVar);
        this.e = aVar;
    }

    public final Button l(int i) {
        AlertDialog alertDialog = this.b;
        if (alertDialog != null) {
            return alertDialog.getButton(i);
        }
        return null;
    }

    /* renamed from: m */
    public final void k() {
        View c;
        super.k();
        if (this.e.e != null && (c = c(R.id.customPanel)) != null) {
            zln.n(c);
        }
    }

    /* compiled from: ConfirmDialog.kt */
    /* loaded from: classes9.dex */
    public static final class a extends pn1<er4> {
        public View e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, int i) {
            super(i, context, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* Return type fixed from 'com.oplus.aiunit.vision.pn1' to match base method */
        @Override // com.oplus.aiunit.vision.pn1
        public final pn1<er4> h(DialogInterface.OnKeyListener onKeyListener) {
            this.f8573a.setOnKeyListener(onKeyListener);
            return this;
        }

        /* renamed from: k */
        public final er4 a() {
            this.f8573a.setBlurBackgroundDrawable(false);
            return new er4(this);
        }

        public final void l(int i) {
            this.f8573a.setMessage(i);
        }

        public final void m(CharSequence charSequence) {
            this.f8573a.setMessage(charSequence);
        }

        public final void n(int i, DialogInterface.OnClickListener onClickListener) {
            this.f8573a.setNegativeButton(i, onClickListener);
        }

        public final void o(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.f8573a.setNeutralButton(charSequence, onClickListener);
        }

        public final void p(int i, DialogInterface.OnClickListener onClickListener) {
            this.f8573a.setPositiveButton(i, onClickListener);
        }

        public final void q(View view) {
            this.e = view;
            this.f8573a.setView(view);
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(@StyleRes int i, Context context, @StyleRes Integer num) {
            super(i, context, num);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            this(context, R$style.COUIAlertDialog_BottomWarning);
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }
}
