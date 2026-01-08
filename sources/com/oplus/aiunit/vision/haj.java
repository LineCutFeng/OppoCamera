package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveAsStickerOperation.kt */
/* loaded from: classes8.dex */
public final class haj extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public haj(Bitmap bitmap) {
        super(0);
        this.$bitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[saveBitmapToSticker] saveBitmap return null, bitmap size: ");
        mqa.a(this.$bitmap, sb, " * ");
        sb.append(this.$bitmap.getHeight());
        return sb.toString();
    }
}
