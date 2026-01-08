package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AspectRatio.kt */
/* loaded from: classes8.dex */
public abstract class y61 {

    /* renamed from: a  reason: collision with root package name */
    public final float f12422a;

    /* compiled from: AspectRatio.kt */
    /* loaded from: classes8.dex */
    public static final class a extends y61 {
        public final String b;
        public final int c;
        public final int d;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(java.lang.String r3, int r4, int r5) {
            /*
                r2 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                if (r4 == 0) goto L_0x000f
                if (r5 != 0) goto L_0x000b
                goto L_0x000f
            L_0x000b:
                float r0 = (float) r4
                float r1 = (float) r5
                float r0 = r0 / r1
                goto L_0x0011
            L_0x000f:
                r0 = 2143289344(0x7fc00000, float:NaN)
            L_0x0011:
                r2.<init>(r0)
                r2.b = r3
                r2.c = r4
                r2.d = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y61.a.<init>(java.lang.String, int, int):void");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l65.a(this.c, this.b.hashCode() * 31, 31);
        }

        public final String toString() {
            return this.c + EventType.EventAssociationExtra.JOINT + this.d;
        }
    }

    /* compiled from: AspectRatio.kt */
    /* loaded from: classes8.dex */
    public static final class b extends y61 {
        public static final b b = new b();

        public b() {
            super(Float.NaN);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return true;
        }

        public final int hashCode() {
            return 1888414539;
        }

        public final String toString() {
            return "?:?";
        }
    }

    public y61(float f) {
        this.f12422a = f;
    }
}
