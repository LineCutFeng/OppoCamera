package com.oplus.gallery.cobox.codec.frameprovider.impl;

import android.media.MediaCodec;
import com.oplus.aiunit.vision.cic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CodecBuffer.kt */
/* loaded from: classes8.dex */
public abstract class g {

    /* compiled from: CodecBuffer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends g {

        /* renamed from: a  reason: collision with root package name */
        public final int f13767a;

        public a(int i) {
            this.f13767a = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f13767a == ((a) obj).f13767a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f13767a);
        }

        public final String toString() {
            return cic.a(new StringBuilder("Input(handle="), this.f13767a, ")");
        }
    }

    /* compiled from: CodecBuffer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends g {

        /* renamed from: a  reason: collision with root package name */
        public final int f13768a;
        public final MediaCodec.OutputFrame b;
        public final MediaCodec.BufferInfo c;

        public b(int i, MediaCodec.OutputFrame outputFrame, MediaCodec.BufferInfo bufferInfo) {
            Intrinsics.checkNotNullParameter(outputFrame, "outputFrame");
            Intrinsics.checkNotNullParameter(bufferInfo, "bufferInfo");
            this.f13768a = i;
            this.b = outputFrame;
            this.c = bufferInfo;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f13768a == (bVar = (b) obj).f13768a && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.c.hashCode() + ((hashCode + (Integer.hashCode(this.f13768a) * 31)) * 31);
        }

        public final String toString() {
            return "Output(handle=" + this.f13768a + ", outputFrame=" + this.b + ", bufferInfo=" + this.c + ")";
        }
    }
}
