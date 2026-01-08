package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.os.CountDownTimer;
import android.widget.Button;
import com.support.dialog.R$color;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class cb2 extends CountDownTimer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Button f2702a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Resources c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cb2(Resources resources, Button button, String str) {
        super(5000, 1000);
        this.f2702a = button;
        this.b = str;
        this.c = resources;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        String str = this.b;
        Button button = this.f2702a;
        button.setText(str);
        button.setTextColor(this.c.getColor(R$color.coui_bottom_alert_dialog_button_warning_color, null));
        button.setEnabled(true);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        StringBuilder sb = new StringBuilder(this.b);
        sb.append(" (" + ((j / 1000) + 1) + ')');
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        this.f2702a.setText(sb2);
    }
}
