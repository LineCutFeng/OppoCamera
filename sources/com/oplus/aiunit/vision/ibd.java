package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.coui.component.privacypolicy.R$attr;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MultiFunctionSpan.kt */
/* loaded from: classes5.dex */
public class ibd extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5418a;
    public boolean b;

    public ibd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5418a = context;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "widget");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        textPaint.setUnderlineText(false);
        int themeAttrColor = COUIThemeUtils.getThemeAttrColor(this.f5418a, R$attr.couiColorLink);
        if (this.b) {
            themeAttrColor = ColorUtils.setAlphaComponent(themeAttrColor, 77);
        }
        textPaint.setColor(themeAttrColor);
    }
}
