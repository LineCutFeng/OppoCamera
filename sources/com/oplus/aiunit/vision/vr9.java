package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.pictureeditorpage.app.preview.section.CropPosition;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrImageStack.kt */
/* loaded from: classes10.dex */
public final class vr9 {

    /* renamed from: a  reason: collision with root package name */
    public final CropPosition f11381a;
    public final String b;
    public final IHdrMetadataPack c;
    public final Rect d;

    public vr9(CropPosition cropPosition, String str, IHdrMetadataPack iHdrMetadataPack, Rect rect) {
        Intrinsics.checkNotNullParameter(cropPosition, "cropPosition");
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, TtmlNode.TAG_METADATA);
        Intrinsics.checkNotNullParameter(rect, "cropRect");
        this.f11381a = cropPosition;
        this.b = str;
        this.c = iHdrMetadataPack;
        this.d = rect;
    }

    public final boolean equals(Object obj) {
        vr9 vr9;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof vr9) && this.f11381a == (vr9 = (vr9) obj).f11381a && Intrinsics.areEqual(this.b, vr9.b) && Intrinsics.areEqual(this.c, vr9.c) && Intrinsics.areEqual(this.d, vr9.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = nl.b(this.b, this.f11381a.hashCode() * 31, 31);
        return this.d.hashCode() + ((this.c.hashCode() + b) * 31);
    }

    public final String toString() {
        return "HdrImageSaveEntry(cropPosition=" + this.f11381a + ", filePath=" + this.b + ", metadata=" + this.c + ", cropRect=" + this.d + ')';
    }
}
