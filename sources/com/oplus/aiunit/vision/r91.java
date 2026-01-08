package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.q91;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentFactory.kt */
/* loaded from: classes8.dex */
public final class r91 extends Lambda implements Function0<String> {
    final /* synthetic */ q91.e $currentLoaderRecord;
    final /* synthetic */ q91.d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r91(q91.d dVar, q91.e eVar) {
        super(0);
        this.this$0 = dVar;
        this.$currentLoaderRecord = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[LoaderListener] ignore, loaderRecord has changed, old=" + this.this$0.b + ", current=" + this.$currentLoaderRecord;
    }
}
