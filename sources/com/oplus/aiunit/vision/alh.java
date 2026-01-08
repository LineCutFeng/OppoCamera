package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreInflateViewHelper.kt */
/* loaded from: classes9.dex */
public final class alh extends Lambda implements Function0<String> {
    public static final alh INSTANCE = new alh();

    public alh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearViewPool, preLoadCount = " + elh.b + ", hitCount = " + elh.c;
    }
}
