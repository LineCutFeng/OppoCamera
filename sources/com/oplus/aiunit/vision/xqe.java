package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PagingStage.kt */
/* loaded from: classes9.dex */
public final class xqe extends Lambda implements Function0<String> {
    public static final xqe INSTANCE = new xqe();

    public xqe() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateLoadingRange] failed , cause active range is empty";
    }
}
