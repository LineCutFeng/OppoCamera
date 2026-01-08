package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ga1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifContentFactory.kt */
/* loaded from: classes10.dex */
public final class ha1 extends Lambda implements Function0<String> {
    final /* synthetic */ ga1.b $currentLoaderRecord;
    final /* synthetic */ ga1.c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ha1(ga1.c cVar, ga1.b bVar) {
        super(0);
        this.this$0 = cVar;
        this.$currentLoaderRecord = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[LoaderBitmapListener] ignore, loaderRecord has changed, old=" + this.this$0.b + ", current=" + this.$currentLoaderRecord;
    }
}
