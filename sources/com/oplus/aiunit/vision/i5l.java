package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SqliteRequestBuilder.kt */
/* loaded from: classes7.dex */
public final class i5l extends Lambda implements Function1<Integer, Boolean> {
    public static final i5l INSTANCE = new i5l();

    public i5l() {
        super(1);
    }

    public final Boolean invoke(int i) {
        return Boolean.valueOf((i & 3840) > 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }
}
