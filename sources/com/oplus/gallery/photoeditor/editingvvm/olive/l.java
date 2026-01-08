package com.oplus.gallery.photoeditor.editingvvm.olive;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class l extends Lambda implements Function0<String> {
    final /* synthetic */ int $previewAreaMarginBottom;
    final /* synthetic */ Rect $size;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(Rect rect, int i) {
        super(0);
        this.$size = rect;
        this.$previewAreaMarginBottom = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[previewSizeRep] oldSize: " + this.$size + ", previewAreaMarginBottom: " + this.$previewAreaMarginBottom;
    }
}
