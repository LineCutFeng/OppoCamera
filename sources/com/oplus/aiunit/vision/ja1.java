package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ga1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifContentFactory.kt */
/* loaded from: classes10.dex */
public final class ja1 extends Lambda implements Function0<String> {
    final /* synthetic */ ga1.b $loaderRecord;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ja1(ga1.b bVar) {
        super(0);
        this.$loaderRecord = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ga1.b bVar = this.$loaderRecord;
        fue fue = bVar.e.b;
        String valueOf = String.valueOf(bVar.d);
        String valueOf2 = String.valueOf(this.$loaderRecord.hashCode());
        return "[notifyBitmapResource] notify to resource=" + valueOf2 + ", dataId=" + fue + ", dataVersion=" + valueOf;
    }
}
