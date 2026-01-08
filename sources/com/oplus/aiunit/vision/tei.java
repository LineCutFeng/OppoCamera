package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RandomUtil.kt */
/* loaded from: classes6.dex */
public final class tei extends Lambda implements Function1<String, Integer> {
    public static final tei INSTANCE = new tei();

    public tei() {
        super(1);
    }

    public final int invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return 0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(String str) {
        return Integer.valueOf(invoke(str));
    }
}
