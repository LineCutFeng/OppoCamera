package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrExtendRequester.kt */
/* loaded from: classes9.dex */
public final class wo9 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $grayImage;
    final /* synthetic */ byte[] $metaData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wo9(Bitmap bitmap, byte[] bArr) {
        super(0);
        this.$grayImage = bitmap;
        this.$metaData = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "requestLocalHdrResource grayImage:" + a42.v(this.$grayImage) + " hdrInfo:" + this.$metaData.length;
    }
}
