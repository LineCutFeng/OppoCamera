package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UhdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class f3n extends Lambda implements Function0<String> {
    final /* synthetic */ int $desireHeight;
    final /* synthetic */ int $desireWidth;
    final /* synthetic */ Rect $imageDecodeRegion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f3n(Rect rect, int i, int i2) {
        super(0);
        this.$imageDecodeRegion = rect;
        this.$desireWidth = i;
        this.$desireHeight = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("decodeGainRegion. Invalid size. decodeRegion=");
        sb.append(this.$imageDecodeRegion);
        sb.append(". desire=");
        sb.append(this.$desireWidth);
        sb.append('x');
        return cic.a(sb, this.$desireHeight, ". Skip.");
    }
}
