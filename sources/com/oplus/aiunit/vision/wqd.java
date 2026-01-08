package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveTrimView.kt */
/* loaded from: classes10.dex */
public final class wqd extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $boxBitmap;
    final /* synthetic */ Bitmap $currentBitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wqd(Bitmap bitmap, Bitmap bitmap2) {
        super(0);
        this.$boxBitmap = bitmap;
        this.$currentBitmap = bitmap2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[drawSelectView] bitmap is not ready. boxBitmap: " + this.$boxBitmap + ", currentBitmap: " + this.$currentBitmap;
    }
}
