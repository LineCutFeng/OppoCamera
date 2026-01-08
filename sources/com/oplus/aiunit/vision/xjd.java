package com.oplus.aiunit.vision;

import android.content.res.ColorStateList;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NoLineClickSpan.kt */
/* loaded from: classes10.dex */
public class xjd extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f12148a;

    public xjd(ColorStateList colorStateList) {
        Intrinsics.checkNotNullParameter(colorStateList, "linkColorStateList");
        this.f12148a = colorStateList;
    }

    public final boolean a(TextView textView, MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(textView, "widget");
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        boolean z2 = true;
        boolean z3 = false;
        if (motionEvent.getY() >= 0.0f && motionEvent.getY() < ((float) textView.getHeight())) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Integer valueOf = Integer.valueOf(motionEvent.getAction());
            if ((valueOf == null || valueOf.intValue() != 0) && (valueOf == null || valueOf.intValue() != 2)) {
                if ((valueOf == null || valueOf.intValue() != 3) && valueOf != null) {
                    valueOf.intValue();
                }
                z2 = false;
            }
            z3 = z2;
        }
        textView.setPressed(z3);
        TextPaint paint = textView.getPaint();
        if (paint != null) {
            updateDrawState(paint);
            textView.invalidate();
        }
        return z;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "widget");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        textPaint.setTypeface(c2n.b());
        textPaint.setColor(this.f12148a.getColorForState(textPaint.drawableState, 0));
        textPaint.setUnderlineText(false);
    }
}
