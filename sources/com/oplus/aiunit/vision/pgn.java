package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* compiled from: VideoOliveEffect.kt */
/* loaded from: classes10.dex */
public final class pgn {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8501a;
    public final boolean b;
    public final LongRange c;
    public final boolean d;
    public final String e;
    public final float f;
    public final LongRange g;
    public final Size h;
    public final long i;

    /* compiled from: VideoOliveEffect.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f8502a;
        public final boolean b;

        public a() {
            this(false, false);
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f8502a == (aVar = (a) obj).f8502a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f8502a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DiffResult(changeLive=");
            sb.append(this.f8502a);
            sb.append(", changeTimeline=");
            return lg2.c(sb, this.b, ')');
        }

        public a(boolean z, boolean z2) {
            this.f8502a = z;
            this.b = z2;
        }
    }

    public pgn() {
        this(0);
    }

    public final boolean equals(Object obj) {
        pgn pgn;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof pgn) && this.f8501a == (pgn = (pgn) obj).f8501a && this.b == pgn.b && Intrinsics.areEqual(this.c, pgn.c) && this.d == pgn.d && Intrinsics.areEqual(this.e, pgn.e) && Float.compare(this.f, pgn.f) == 0 && Intrinsics.areEqual(this.g, pgn.g) && Intrinsics.areEqual(this.h, pgn.h) && this.i == pgn.i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = rd5.a(this.b, Boolean.hashCode(this.f8501a) * 31, 31);
        int a3 = ym4.a(this.f, nl.b(this.e, rd5.a(this.d, (this.c.hashCode() + a2) * 31, 31), 31), 31);
        int hashCode = this.h.hashCode();
        return Long.hashCode(this.i) + ((hashCode + ((this.g.hashCode() + a3) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoOliveEffect(isLive=");
        sb.append(this.f8501a);
        sb.append(", isMute=");
        sb.append(this.b);
        sb.append(", playRange=");
        sb.append(this.c);
        sb.append(", slowMotionEnable=");
        sb.append(this.d);
        sb.append(", slowMotionPath=");
        sb.append(this.e);
        sb.append(", slowMotionMultiple=");
        sb.append(this.f);
        sb.append(", slowMotionRange=");
        sb.append(this.g);
        sb.append(", slowMotionVideoSize=");
        sb.append(this.h);
        sb.append(", slowMotionDurationUs=");
        return mu7.a(sb, this.i, ')');
    }

    public pgn(boolean z, boolean z2, LongRange longRange, boolean z3, String str, float f, LongRange longRange2, Size size, long j) {
        Intrinsics.checkNotNullParameter(longRange, "playRange");
        Intrinsics.checkNotNullParameter(str, "slowMotionPath");
        Intrinsics.checkNotNullParameter(longRange2, "slowMotionRange");
        Intrinsics.checkNotNullParameter(size, "slowMotionVideoSize");
        this.f8501a = z;
        this.b = z2;
        this.c = longRange;
        this.d = z3;
        this.e = str;
        this.f = f;
        this.g = longRange2;
        this.h = size;
        this.i = j;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ pgn(int r12) {
        /*
            r11 = this;
            r1 = 1
            r2 = 0
            kotlin.ranges.LongRange$Companion r12 = kotlin.ranges.LongRange.Companion
            kotlin.ranges.LongRange r3 = r12.getEMPTY()
            r4 = 0
            java.lang.String r5 = ""
            r6 = 1065353216(0x3f800000, float:1.0)
            kotlin.ranges.LongRange r7 = r12.getEMPTY()
            android.util.Size r8 = new android.util.Size
            r12 = 0
            r8.<init>(r12, r12)
            r9 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pgn.<init>(int):void");
    }
}
