package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelinePreLoader.kt */
/* loaded from: classes8.dex */
public final class scm extends Lambda implements Function0<String> {
    public static final scm INSTANCE = new scm();

    public scm() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "TimelinePreLoader stop working, preloadCount=" + rcm.c + ", hitCount=" + rcm.d;
    }
}
