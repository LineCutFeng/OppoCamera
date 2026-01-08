package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageSelfSplittingManager.kt */
/* loaded from: classes8.dex */
public final class ilg extends Lambda implements Function0<String> {
    public static final ilg INSTANCE = new ilg();

    public ilg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestSplitScreen] fail, selfSplitter is not prepare.";
    }
}
