package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class g8m extends Lambda implements Function0<String> {
    final /* synthetic */ e9m $it;
    final /* synthetic */ Bitmap $thumbnail;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g8m(e9m e9m, Bitmap bitmap) {
        super(0);
        this.$it = e9m;
        this.$thumbnail = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onCreateLoadJob]  shouldLoadHdrDrawable is false drawable:");
        sb.append(this.$it.hashCode());
        sb.append(" photoTileAdapter's thumbnail  hash:");
        Bitmap bitmap = this.$thumbnail;
        sb.append(bitmap != null ? Integer.valueOf(bitmap.hashCode()) : null);
        sb.append(" thumbnail:");
        sb.append(this.$thumbnail);
        return sb.toString();
    }
}
