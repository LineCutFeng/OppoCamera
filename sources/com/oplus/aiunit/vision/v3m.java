package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLayoutManager.kt */
/* loaded from: classes9.dex */
public final class v3m extends Lambda implements Function0<String> {
    public static final v3m INSTANCE = new v3m();

    public v3m() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateAndDispatchSelectionChanged]skip update selection changed , cause new selection is not valid.";
    }
}
