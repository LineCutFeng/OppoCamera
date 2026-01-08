package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class h8m extends Lambda implements Function0<String> {
    final /* synthetic */ Drawable $resultDrawable;
    final /* synthetic */ Bitmap $thumbnail;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h8m(Drawable drawable, Bitmap bitmap) {
        super(0);
        this.$resultDrawable = drawable;
        this.$thumbnail = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onCreateLoadJob] ThumbnailDrawable (new):");
        sb.append(this.$resultDrawable);
        sb.append("  hash:");
        sb.append(this.$resultDrawable.hashCode());
        sb.append(" photoTileAdapter's thumbnail  hash:");
        Bitmap bitmap = this.$thumbnail;
        sb.append(bitmap != null ? Integer.valueOf(bitmap.hashCode()) : null);
        sb.append(" thumbnail:");
        sb.append(this.$thumbnail);
        return sb.toString();
    }
}
