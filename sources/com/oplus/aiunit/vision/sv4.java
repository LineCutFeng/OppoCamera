package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CopyResourceFileToDataDirTask.kt */
/* loaded from: classes10.dex */
public final class sv4 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $contentBitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sv4(Bitmap bitmap) {
        super(0);
        this.$contentBitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[saveContentEditFileToProjectDir] contentBitmap = ");
        mqa.a(this.$contentBitmap, sb, " x ");
        sb.append(this.$contentBitmap.getHeight());
        return sb.toString();
    }
}
