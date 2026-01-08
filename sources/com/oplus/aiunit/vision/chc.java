package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: MatrixUtil.kt */
/* loaded from: classes11.dex */
public final class chc extends Lambda implements Function1<Float, String> {
    public static final chc INSTANCE = new chc();

    public chc() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Float f) {
        return invoke(f.floatValue());
    }

    public final String invoke(float f) {
        return gg8.b(new Object[]{Float.valueOf(f)}, 1, "%.2f", "format(...)");
    }
}
