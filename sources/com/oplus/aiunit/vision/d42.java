package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapExt.kt */
/* loaded from: classes9.dex */
public final class d42 extends Lambda implements Function0<String> {
    final /* synthetic */ int $cropHeight;
    final /* synthetic */ int $cropWidth;
    final /* synthetic */ int $height;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d42(int i, int i2, int i3, int i4) {
        super(0);
        this.$width = i;
        this.$height = i2;
        this.$cropWidth = i3;
        this.$cropHeight = i4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "cropCenterRectangle: with: " + this.$width + ", height: " + this.$height + ", cropWidth:" + this.$cropWidth + " cropHeight:" + this.$cropHeight;
    }
}
