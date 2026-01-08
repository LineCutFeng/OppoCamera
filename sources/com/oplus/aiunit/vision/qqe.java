package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PagingStage.kt */
/* loaded from: classes9.dex */
public final class qqe extends Lambda implements Function0<String> {
    public static final qqe INSTANCE = new qqe();

    public qqe() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[process] failed to process , cause paging is closed";
    }
}
