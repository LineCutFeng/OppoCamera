package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CopyResourceFileToDataDirTask.kt */
/* loaded from: classes10.dex */
public final class qv4 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.LongRef $tagFlags;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qv4(Ref.LongRef longRef) {
        super(0);
        this.$tagFlags = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[processTagFlags] tagFlag = " + rr4.a(Long.valueOf(this.$tagFlags.element));
    }
}
