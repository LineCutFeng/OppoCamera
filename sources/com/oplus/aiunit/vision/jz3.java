package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportReply.kt */
/* loaded from: classes8.dex */
public final class jz3 extends Lambda implements Function1<Float, Unit> {
    public static final jz3 INSTANCE = new jz3();

    public jz3() {
        super(1);
    }

    public final void invoke(float f) {
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }
}
