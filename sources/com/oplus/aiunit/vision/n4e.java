package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class n4e extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $newGainmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n4e(Bitmap bitmap) {
        super(0);
        this.$newGainmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[doUpdateCover] newGainmap is ");
        Bitmap bitmap = this.$newGainmap;
        sb.append(bitmap != null ? Boolean.valueOf(bitmap.isRecycled()) : null);
        return sb.toString();
    }
}
