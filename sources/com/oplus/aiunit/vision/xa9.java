package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAnimationManager.kt */
/* loaded from: classes10.dex */
public final class xa9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $height;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xa9(int i, int i2) {
        super(0);
        this.$width = i;
        this.$height = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[setOriginImageSize] input width=");
        sb.append(this.$width);
        sb.append(", height=");
        return cic.a(sb, this.$height, ", sth wrong will happen in animation!");
    }
}
