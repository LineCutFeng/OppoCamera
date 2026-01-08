package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;

/* compiled from: LnSTrackResultData.kt */
/* loaded from: classes8.dex */
public final class xrb {
    @SerializedName("left")

    /* renamed from: a  reason: collision with root package name */
    private final float f12237a;
    @SerializedName(GalleryOpenProvider.ALBUM_TAG_TOP)
    private final float b;
    @SerializedName("right")
    private final float c;
    @SerializedName(GalleryOpenProvider.ALBUM_TAG_BOTTOM)
    private final float d;
    @SerializedName("isSelect")
    private final boolean e;

    public xrb(float f, float f2, float f3, float f4, boolean z) {
        this.f12237a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xrb)) {
            return false;
        }
        xrb xrb = (xrb) obj;
        if (Float.compare(this.f12237a, xrb.f12237a) == 0 && Float.compare(this.b, xrb.b) == 0 && Float.compare(this.c, xrb.c) == 0 && Float.compare(this.d, xrb.d) == 0 && this.e == xrb.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f12237a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LnSTrackResultData(left=");
        sb.append(this.f12237a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        sb.append(this.d);
        sb.append(", isSelect=");
        return lg2.c(sb, this.e, ')');
    }
}
