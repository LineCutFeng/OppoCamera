package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailSeekBarLoader.kt */
/* loaded from: classes8.dex */
public final class l6m extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $panelBitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l6m(Bitmap bitmap) {
        super(0);
        this.$panelBitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initBitmap] create bitmap cache, panelBitmap.hashCode=" + this.$panelBitmap.hashCode();
    }
}
