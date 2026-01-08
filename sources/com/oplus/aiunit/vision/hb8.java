package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.rb8;
import com.oplus.aiunit.vision.tii;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameProviderOutputSpec.kt */
/* loaded from: classes8.dex */
public interface hb8 {

    /* compiled from: FrameProviderOutputSpec.kt */
    /* loaded from: classes8.dex */
    public static final class a implements hb8 {

        /* renamed from: a  reason: collision with root package name */
        public final int f4999a = 2;
        public final int b;
        public final int c;

        public a(int i, int i2) {
            this.b = i;
            this.c = i2;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f4999a == (aVar = (a) obj).f4999a && this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f4999a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AudioOutputSpec(bitDepth=");
            sb.append(this.f4999a);
            sb.append(", sampleRate=");
            sb.append(this.b);
            sb.append(", channelLayout=");
            return cic.a(sb, this.c, ")");
        }
    }

    /* compiled from: FrameProviderOutputSpec.kt */
    /* loaded from: classes8.dex */
    public static final class c implements hb8 {

        /* renamed from: a  reason: collision with root package name */
        public final k38 f5001a;
        public final float b = 30.0f;
        public final tii c;
        public final rb8 d;

        public c(k38 k38, tii tii, rb8.b bVar) {
            Intrinsics.checkNotNullParameter(k38, "resolution");
            Intrinsics.checkNotNullParameter(tii, "clipRect");
            Intrinsics.checkNotNullParameter(bVar, "frameUsage");
            this.f5001a = k38;
            this.c = tii;
            this.d = bVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f5001a, cVar.f5001a) && Float.compare(this.b, cVar.b) == 0 && Intrinsics.areEqual(this.c, cVar.c) && Intrinsics.areEqual(this.d, cVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int a2 = ym4.a(this.b, this.f5001a.hashCode() * 31, 31);
            return this.d.hashCode() + ((this.c.hashCode() + a2) * 31);
        }

        public final String toString() {
            return "VideoOutputSpec(resolution=" + this.f5001a + ", frameRate=" + this.b + ", clipRect=" + this.c + ", frameUsage=" + this.d + ")";
        }
    }

    /* compiled from: FrameProviderOutputSpec.kt */
    /* loaded from: classes8.dex */
    public static final class b implements hb8 {

        /* renamed from: a  reason: collision with root package name */
        public final tii f5000a;
        public final h3b b;
        public final rb8 c;

        public b(tii tii, h3b h3b, rb8 rb8) {
            Intrinsics.checkNotNullParameter(tii, "preferBound");
            Intrinsics.checkNotNullParameter(h3b, "limitSize");
            Intrinsics.checkNotNullParameter(rb8, "frameUsage");
            this.f5000a = tii;
            this.b = h3b;
            this.c = rb8;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f5000a, bVar.f5000a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.c.hashCode() + ((hashCode + (this.f5000a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "ImageOutputSpec(preferBound=" + this.f5000a + ", limitSize=" + this.b + ", frameUsage=" + this.c + ")";
        }

        /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
        public b() {
            this(tii.b.a(), h3b.c, rb8.a.f9356a);
            LinkedList linkedList = tii.d;
        }
    }
}
