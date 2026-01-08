package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: HdrImageDrawableRequester.kt */
/* loaded from: classes9.dex */
public final class wp9 extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ Size $gainmapSize;
    final /* synthetic */ int $maxLength;
    final /* synthetic */ Ref.IntRef $sampleSize;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wp9(String str, Size size, int i, Ref.IntRef intRef, long j) {
        super(0);
        this.$filePath = str;
        this.$gainmapSize = size;
        this.$maxLength = i;
        this.$sampleSize = intRef;
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("adviseSampleSize. path=");
        xr4.c(que.b, this.$filePath, sb, ", gainmapSize=");
        sb.append(this.$gainmapSize);
        sb.append(", maxLength=");
        sb.append(this.$maxLength);
        sb.append(", simpleSize=");
        sb.append(this.$sampleSize.element);
        sb.append(". consume=");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
