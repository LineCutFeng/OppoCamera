package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.q91;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentFactory.kt */
/* loaded from: classes8.dex */
public final class t91 extends Lambda implements Function0<String> {
    final /* synthetic */ q91.c $loaderKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t91(q91.c cVar) {
        super(0);
        this.$loaderKey = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[cacheContentAndReleaseOld] loaderKey " + this.$loaderKey + " content is null, will do nothing.";
    }
}
