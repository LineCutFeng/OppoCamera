package com.oplus.aiunit.vision;

import android.graphics.Paint;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSDragShadowBuilder.kt */
/* loaded from: classes8.dex */
public final class spb extends Lambda implements Function0<Paint> {
    public static final spb INSTANCE = new spb();

    public spb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Paint invoke() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setAlpha(255);
        return paint;
    }
}
