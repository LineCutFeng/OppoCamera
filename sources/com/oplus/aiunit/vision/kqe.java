package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PagingPipeline.kt */
/* loaded from: classes9.dex */
public final class kqe extends Lambda implements Function0<String> {
    public static final kqe INSTANCE = new kqe();

    public kqe() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[close] already close ! should not close it again .";
    }
}
