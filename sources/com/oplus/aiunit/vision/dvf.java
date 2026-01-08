package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IPhotoHdrImageContent.kt */
/* loaded from: classes8.dex */
public final class dvf implements iia {

    /* renamed from: a  reason: collision with root package name */
    public final String f3439a;
    public final Bitmap b;
    public final IHdrMetadataPack c;

    public dvf(String str, Bitmap bitmap, IHdrMetadataPack iHdrMetadataPack) {
        Intrinsics.checkNotNullParameter(str, "contentId");
        Intrinsics.checkNotNullParameter(bitmap, "grayImage");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, TtmlNode.TAG_METADATA);
        this.f3439a = str;
        this.b = bitmap;
        this.c = iHdrMetadataPack;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dvf)) {
            return false;
        }
        dvf dvf = (dvf) obj;
        if (Intrinsics.areEqual(this.f3439a, dvf.f3439a) && Intrinsics.areEqual(this.b, dvf.b) && Intrinsics.areEqual(this.c, dvf.c)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.rba
    public final Bitmap f() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.rba
    public final IHdrMetadataPack getMetadata() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + mi.a(this.b, this.f3439a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PhotoHdrImageContent(contentId=" + this.f3439a + ", grayImage=" + this.b + ", metadata=" + this.c + ')';
    }
}
