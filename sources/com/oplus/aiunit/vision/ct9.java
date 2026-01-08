package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.graphics.Insets;
import com.oplus.gallery.photopager.renderer.content.tile.TileDrawable;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrTileDrawable.kt */
/* loaded from: classes8.dex */
public final class ct9 extends e9m implements rba {
    public final Bitmap E;
    public final IHdrMetadataPack F;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ct9(c7m c7m, Insets insets, int i, TileDrawable.ProgressiveDisplayType progressiveDisplayType, boolean z, Bitmap bitmap, IHdrMetadataPack iHdrMetadataPack) {
        super(c7m, 1024, insets, 1, i, progressiveDisplayType, false, z);
        Intrinsics.checkNotNullParameter(c7m, "tileAdapter");
        Intrinsics.checkNotNullParameter(insets, "tilePadding");
        Intrinsics.checkNotNullParameter(progressiveDisplayType, "progressiveDisplayType");
        Intrinsics.checkNotNullParameter(bitmap, "grayImage");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, TtmlNode.TAG_METADATA);
        this.E = bitmap;
        this.F = iHdrMetadataPack;
    }

    @Override // com.oplus.aiunit.vision.rba
    public final Bitmap f() {
        return this.E;
    }

    @Override // com.oplus.aiunit.vision.rba
    public final IHdrMetadataPack getMetadata() {
        return this.F;
    }

    @Override // com.oplus.aiunit.vision.e9m, java.lang.Object
    public final String toString() {
        return "HdrTileDrawable@" + hashCode() + "(tileAdapter=" + this.w + ')';
    }
}
