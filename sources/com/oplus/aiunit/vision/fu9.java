package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrYuvDrawable.kt */
/* loaded from: classes8.dex */
public final class fu9 extends v9o implements rba {
    public final Bitmap d;
    public final IHdrMetadataPack e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fu9(t9o t9o, Bitmap bitmap, IHdrMetadataPack iHdrMetadataPack) {
        super(t9o);
        Intrinsics.checkNotNullParameter(bitmap, "grayImage");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, TtmlNode.TAG_METADATA);
        this.d = bitmap;
        this.e = iHdrMetadataPack;
    }

    @Override // com.oplus.aiunit.vision.rba
    public final Bitmap f() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.rba
    public final IHdrMetadataPack getMetadata() {
        return this.e;
    }
}
