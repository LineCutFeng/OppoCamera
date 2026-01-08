package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrExtendRequester.kt */
/* loaded from: classes9.dex */
public final class cp9 extends Lambda implements Function0<String> {
    final /* synthetic */ UltraHdrInfo $config;
    final /* synthetic */ Bitmap $grayImage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cp9(Bitmap bitmap, UltraHdrInfo ultraHdrInfo) {
        super(0);
        this.$grayImage = bitmap;
        this.$config = ultraHdrInfo;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "requestUhdrDrawable grayImage:" + a42.v(this.$grayImage) + " hdrInfo:" + this.$config.toDetailString();
    }
}
