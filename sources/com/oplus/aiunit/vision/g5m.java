package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailDrawable.kt */
/* loaded from: classes10.dex */
public final class g5m extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $value;
    final /* synthetic */ f5m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g5m(f5m f5m, Bitmap bitmap) {
        super(0);
        this.this$0 = f5m;
        this.$value = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setBitmap], thumbnailDrawable:" + this.this$0 + ", hash:" + this.this$0.hashCode() + ", bitmap:" + this.$value;
    }
}
