package com.oplus.aiunit.vision;

import android.graphics.Paint;
import androidx.core.view.ViewCompat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextRender.kt */
/* loaded from: classes5.dex */
public final class fjl extends Lambda implements Function0<Paint> {
    public static final fjl INSTANCE = new fjl();

    public fjl() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Paint invoke() {
        Paint paint = new Paint(5);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStrokeWidth(2.0f);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }
}
