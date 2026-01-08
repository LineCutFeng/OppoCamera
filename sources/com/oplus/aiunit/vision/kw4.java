package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.os.CountDownTimer;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CountdownAlertDialog.kt */
/* loaded from: classes9.dex */
public final class kw4 extends tm1<kw4> {
    public CountDownTimer e;
    public Button f;
    public CharSequence g;
    public long h = 4000;
    public long i = 1000;

    /* compiled from: CountdownAlertDialog.kt */
    /* loaded from: classes9.dex */
    public static final class a extends pn1<kw4> {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, int i) {
            super(i, context, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* Return type fixed from 'com.oplus.aiunit.vision.tm1' to match base method */
        @Override // com.oplus.aiunit.vision.pn1
        public final kw4 a() {
            return new kw4(this);
        }

        /* Return type fixed from 'com.oplus.aiunit.vision.pn1' to match base method */
        @Override // com.oplus.aiunit.vision.pn1
        public final pn1<kw4> h(DialogInterface.OnKeyListener onKeyListener) {
            throw null;
        }
    }

    public kw4(a aVar) {
        super(aVar);
    }

    @Override // com.oplus.aiunit.vision.tm1
    public final void b() {
        CountDownTimer countDownTimer = this.e;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        super.b();
    }

    /* renamed from: l */
    public final void k() {
        Button button;
        super.k();
        AlertDialog alertDialog = this.b;
        CharSequence charSequence = null;
        if (alertDialog != null) {
            button = alertDialog.getButton(-2);
        } else {
            button = null;
        }
        this.f = button;
        if (button != null) {
            charSequence = button.getText();
        }
        this.g = charSequence;
        Button button2 = this.f;
        if (button2 != null) {
            button2.setEnabled(false);
        }
        CountDownTimer countDownTimer = this.e;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.e = new lw4(this, this.h, this.i).start();
    }
}
