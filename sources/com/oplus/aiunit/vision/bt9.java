package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrThumbnailDrawable.kt */
/* loaded from: classes8.dex */
public final class bt9 extends f5m implements rba {
    public final Bitmap m;
    public final IHdrMetadataPack n;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bt9(Bitmap bitmap, int i, Bitmap bitmap2, IHdrMetadataPack iHdrMetadataPack) {
        super(bitmap, i);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "grayImage");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, TtmlNode.TAG_METADATA);
        this.m = bitmap2;
        this.n = iHdrMetadataPack;
    }

    @Override // com.oplus.aiunit.vision.rba
    public final Bitmap f() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.rba
    public final IHdrMetadataPack getMetadata() {
        return this.n;
    }
}
