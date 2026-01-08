package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterRecommendHelper.kt */
/* loaded from: classes10.dex */
public final class b08 extends Lambda implements Function0<String> {
    public static final b08 INSTANCE = new b08();

    public b08() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getFilterRecommendList. filterEffectInfo is null. skip.";
    }
}
