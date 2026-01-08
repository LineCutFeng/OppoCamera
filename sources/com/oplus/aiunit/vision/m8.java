package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class m8 extends Lambda implements Function0<String> {
    final /* synthetic */ float $scale;
    final /* synthetic */ Bitmap $thumbnail;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m8(Bitmap bitmap, float f) {
        super(0);
        this.$thumbnail = bitmap;
        this.$scale = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("scaleToThumbnail, thumbnail[");
        zgl.a(this.$thumbnail, sb, 'x');
        rpb.a(this.$thumbnail, sb, "] , scale:");
        return tue.b(sb, this.$scale, '}');
    }
}
