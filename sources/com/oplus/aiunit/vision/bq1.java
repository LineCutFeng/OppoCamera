package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
/* loaded from: classes8.dex */
public final class bq1 extends Lambda implements Function2<Integer, Integer, ColorSpace> {
    public static final bq1 INSTANCE = new bq1();

    public bq1() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ ColorSpace invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }

    public final ColorSpace invoke(int i, int i2) {
        if (i != 6) {
            return null;
        }
        if (i2 == 1) {
            return (ColorSpace.Rgb) yk4.r.getValue();
        }
        if (i2 != 7) {
            return null;
        }
        return yk4.a();
    }
}
