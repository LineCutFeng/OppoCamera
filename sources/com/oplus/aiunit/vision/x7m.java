package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDrawable.kt */
/* loaded from: classes10.dex */
public final class x7m extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x7m(Bitmap bitmap) {
        super(0);
        this.$this_apply = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("drawThumbnail, thumbnail isRecycled. hashCode ");
        sb.append(this.$this_apply.hashCode());
        sb.append("thumbnail:");
        return lg2.b(sb, this.$this_apply, ' ');
    }
}
