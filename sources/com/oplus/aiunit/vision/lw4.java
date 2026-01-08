package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.CountDownTimer;
import android.widget.Button;

/* compiled from: CountdownAlertDialog.kt */
/* loaded from: classes9.dex */
public final class lw4 extends CountDownTimer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kw4 f6941a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lw4(kw4 kw4, long j, long j2) {
        super(j, j2);
        this.f6941a = kw4;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        kw4 kw4 = this.f6941a;
        Button button = kw4.f;
        if (button != null) {
            button.setText(kw4.g);
        }
        Button button2 = kw4.f;
        if (button2 != null) {
            button2.setEnabled(true);
        }
    }

    @Override // android.os.CountDownTimer
    @SuppressLint({"SetTextI18n"})
    public final void onTick(long j) {
        kw4 kw4 = this.f6941a;
        long j2 = j / kw4.i;
        Button button = kw4.f;
        if (button != null) {
            button.setText(((Object) kw4.g) + " (" + j2 + "s)");
        }
    }
}
