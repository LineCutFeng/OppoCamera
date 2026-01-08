package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveOliveFileTask.kt */
/* loaded from: classes11.dex */
public final class zbj extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zbj(Integer num) {
        super(0);
        this.$type = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[writeHdrTransformDataIfNeed] type: " + this.$type + ", not hlg, return";
    }
}
