package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateRequester.kt */
/* loaded from: classes10.dex */
public final class jb extends Lambda implements Function0<Boolean> {
    public static final jb INSTANCE = new jb();

    public jb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("is_interactive_segment_support", false, 6));
    }
}
