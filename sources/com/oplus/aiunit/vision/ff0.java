package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataOperationProcessor.kt */
/* loaded from: classes9.dex */
public final class ff0 extends Lambda implements Function0<String> {
    public static final ff0 INSTANCE = new ff0();

    public ff0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "filterOutBatchDataIfNeed: batch empty,no filter out";
    }
}
