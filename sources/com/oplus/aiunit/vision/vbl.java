package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: StickerVM.kt */
/* loaded from: classes10.dex */
public final class vbl extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $size;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vbl(Rect rect) {
        super(0);
        this.$size = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[previewSizeRep] size: " + this.$size;
    }
}
