package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterSelector.kt */
/* loaded from: classes10.dex */
public final class n08 extends Lambda implements Function0<String> {
    public static final n08 INSTANCE = new n08();

    public n08() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onCenterViewChanged. isScrollingFromUser is false, skip.";
    }
}
