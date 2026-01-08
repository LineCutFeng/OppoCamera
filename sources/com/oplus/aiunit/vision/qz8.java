package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class qz8 extends Lambda implements Function1<Float, Float> {
    public static final qz8 INSTANCE = new qz8();

    public qz8() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Float invoke(Float f) {
        return invoke(f.floatValue());
    }

    public final Float invoke(float f) {
        float f2 = f % 360.0f;
        int abs = (int) (Math.abs(f2) / 90.0f);
        float signum = Math.signum(f);
        float f3 = ((float) (abs * 90)) * signum;
        float f4 = ((float) ((abs + 1) * 90)) * signum;
        return Float.valueOf(Math.abs(f2 - f3) < Math.abs(f2 - f4) ? f3 % 360.0f : f4 % 360.0f);
    }
}
