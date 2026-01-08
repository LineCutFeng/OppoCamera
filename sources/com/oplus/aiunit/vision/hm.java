package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryMediaBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class hm extends Lambda implements Function0<String> {
    final /* synthetic */ String $ratioInfo;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hm(String str, long j) {
        super(0);
        this.$ratioInfo = str;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("cropBitmap, ratio:");
        sb.append(this.$ratioInfo);
        sb.append(", cost:");
        return gg8.a(System.currentTimeMillis(), this.$time, sb);
    }
}
