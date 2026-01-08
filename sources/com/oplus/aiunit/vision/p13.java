package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.o13;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionRequestBuilder.kt */
/* loaded from: classes7.dex */
public final class p13 extends Lambda implements Function1<o13.a, CharSequence> {
    public static final p13 INSTANCE = new p13();

    public p13() {
        super(1);
    }

    public final CharSequence invoke(o13.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return aVar.f7863a;
    }
}
