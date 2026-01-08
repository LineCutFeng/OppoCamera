package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PagingStage.kt */
/* loaded from: classes9.dex */
public final class yqe extends Lambda implements Function0<String> {
    public static final yqe INSTANCE = new yqe();

    public yqe() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateLoadingRange] failed , cause cache range is empty";
    }
}
