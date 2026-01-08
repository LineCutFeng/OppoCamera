package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class pwk extends Lambda implements Function2<Integer, Integer, Float> {
    public static final pwk INSTANCE = new pwk();

    public pwk() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Float invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }

    public final Float invoke(int i, int i2) {
        return Float.valueOf(i2 != 0 ? ((float) i) / ((float) i2) : 0.0f);
    }
}
