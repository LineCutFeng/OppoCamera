package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.heytap.cloudkit.libpay.R$color;

/* compiled from: CloudLinkClickableSpan.java */
/* loaded from: classes6.dex */
public final class gl3 extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    public final int f4623a;
    public final int b;
    public boolean c;
    public final bq3 d;

    public gl3(Context context, bq3 bq3) {
        this.f4623a = ContextCompat.getColor(context, R$color.cloudkit_color_link);
        this.b = ContextCompat.getColor(context, R$color.cloudkit_color_press_link);
        this.d = bq3;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(@NonNull View view) {
        bq3 bq3 = this.d;
        if (bq3 != null) {
            bq3.onClick(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NonNull TextPaint textPaint) {
        int i;
        if (this.c) {
            i = this.b;
        } else {
            i = this.f4623a;
        }
        textPaint.setColor(i);
    }
}
