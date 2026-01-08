package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.f47;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class k57 extends Lambda implements Function0<String> {
    final /* synthetic */ f47.i.a $cacheData;
    final /* synthetic */ String $key;
    final /* synthetic */ byte[] $segmentMaskArray;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k57(String str, f47.i.a aVar, byte[] bArr, long j) {
        super(0);
        this.$key = str;
        this.$cacheData = aVar;
        this.$segmentMaskArray = bArr;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("get: key=");
        sb.append(this.$key);
        sb.append(", found, cacheData = ");
        sb.append(this.$cacheData);
        sb.append(", segmentMaskArray = ");
        sb.append(this.$segmentMaskArray);
        sb.append(", cost=");
        return lh0.a(System.currentTimeMillis(), this.$time, sb, "ms");
    }
}
