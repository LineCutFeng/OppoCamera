package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class l8o extends Lambda implements Function0<String> {
    public static final l8o INSTANCE = new l8o();

    public l8o() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "load disk cache, load data failed, itemList is empty.";
    }
}
