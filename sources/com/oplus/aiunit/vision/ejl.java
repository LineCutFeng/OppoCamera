package com.oplus.aiunit.vision;

import android.graphics.Paint;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextRender.kt */
/* loaded from: classes5.dex */
public final class ejl extends Lambda implements Function0<Paint> {
    public static final ejl INSTANCE = new ejl();

    public ejl() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Paint invoke() {
        Paint paint = new Paint(5);
        paint.setColor(-65536);
        paint.setStrokeWidth(2.0f);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }
}
