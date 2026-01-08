package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.videoframe.DecoderType;
import com.oplus.gallery.standard_lib.codec.videoframe.DecoderVendor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoThumbnailDecoderUtils.kt */
/* loaded from: classes10.dex */
public final class z85 {

    /* renamed from: a  reason: collision with root package name */
    public final DecoderVendor f12887a;
    public final DecoderType b;

    public z85(DecoderVendor decoderVendor, DecoderType decoderType) {
        Intrinsics.checkNotNullParameter(decoderVendor, "vendor");
        Intrinsics.checkNotNullParameter(decoderType, "type");
        this.f12887a = decoderVendor;
        this.b = decoderType;
    }

    public final boolean equals(Object obj) {
        z85 z85;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof z85) && this.f12887a == (z85 = (z85) obj).f12887a && this.b == z85.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f12887a.hashCode() * 31);
    }

    public final String toString() {
        return "DecoderConfig(vendor=" + this.f12887a + ", type=" + this.b + ')';
    }

    public /* synthetic */ z85(DecoderVendor decoderVendor) {
        this(decoderVendor, DecoderType.HARD);
    }
}
