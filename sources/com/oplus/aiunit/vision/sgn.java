package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class sgn {

    /* renamed from: a  reason: collision with root package name */
    public final MediaCodec f9923a;
    public final int b;
    public final MediaCodec.BufferInfo c;

    public sgn(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.checkNotNullParameter(mediaCodec, "codec");
        Intrinsics.checkNotNullParameter(bufferInfo, "info");
        this.f9923a = mediaCodec;
        this.b = i;
        this.c = bufferInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sgn)) {
            return false;
        }
        sgn sgn = (sgn) obj;
        if (Intrinsics.areEqual(this.f9923a, sgn.f9923a) && this.b == sgn.b && Intrinsics.areEqual(this.c, sgn.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + l65.a(this.b, this.f9923a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "VideoOutputData(codec=" + this.f9923a + ", index=" + this.b + ", info=" + this.c + ")";
    }
}
