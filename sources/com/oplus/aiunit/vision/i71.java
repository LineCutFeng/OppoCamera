package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetFrameAccessor.kt */
/* loaded from: classes9.dex */
public final class i71 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ String $mimeType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i71(Bitmap bitmap, String str) {
        super(0);
        this.$bitmap = bitmap;
        this.$mimeType = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[saveBitmap] bitmap:" + this.$bitmap + " mimeType:" + this.$mimeType;
    }
}
