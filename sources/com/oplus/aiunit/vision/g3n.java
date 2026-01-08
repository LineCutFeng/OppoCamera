package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UhdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class g3n extends Lambda implements Function0<String> {
    final /* synthetic */ long $decodeStart;
    final /* synthetic */ Bitmap $gainContents;
    final /* synthetic */ Rect $gainDecodeRegion;
    final /* synthetic */ Bitmap $newGainContents;
    final /* synthetic */ BitmapFactory.Options $options;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g3n(Rect rect, Bitmap bitmap, Bitmap bitmap2, long j, BitmapFactory.Options options) {
        super(0);
        this.$gainDecodeRegion = rect;
        this.$gainContents = bitmap;
        this.$newGainContents = bitmap2;
        this.$decodeStart = j;
        this.$options = options;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("decodeGainRegion. success. decodeRegion=");
        sb.append(this.$gainDecodeRegion);
        sb.append(", gain#");
        sb.append(a42.v(this.$gainContents));
        sb.append(", newGainContents#");
        sb.append(a42.v(this.$newGainContents));
        sb.append(", decodeTime=");
        long j = this.$decodeStart;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", inSampleSize=");
        sb.append(this.$options.inSampleSize);
        return sb.toString();
    }
}
