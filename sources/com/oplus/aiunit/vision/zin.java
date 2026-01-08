package com.oplus.aiunit.vision;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: IDownsampleStrategy.kt */
/* loaded from: classes8.dex */
public final class zin implements t8a {

    /* renamed from: a  reason: collision with root package name */
    public final fin f13018a;
    public final fin b;

    /* compiled from: IDownsampleStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ fin $srcSpec;
        final /* synthetic */ zin this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fin fin, zin zin) {
            super(0);
            this.$srcSpec = fin;
            this.this$0 = zin;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[findBestSpec] invalid spec, srcSpec=" + this.$srcSpec + ", maxSpecification=" + this.this$0.f13018a;
        }
    }

    public zin() {
        fin fin;
        Pair b = z64.b(new qgn("video/hevc", false, 6));
        if (b == null) {
            fin = new fin(3840, 2160, 30.0f, null);
        } else {
            fin = new fin(((Number) b.component1()).intValue(), ((Number) b.component2()).intValue(), 30.0f, null);
        }
        this.f13018a = fin;
        this.b = new fin(720, 720, 0.0f, null);
    }

    @Override // com.oplus.aiunit.vision.t8a
    public final fin a(fin fin, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(fin, "srcSpec");
        Intrinsics.checkNotNullParameter(fin, "<this>");
        boolean z2 = true;
        int i2 = fin.b;
        int i3 = fin.f4158a;
        if (i3 <= 0 || i2 <= 0) {
            z = false;
        } else {
            z = true;
        }
        fin fin2 = this.f13018a;
        float f = fin.c;
        if (z) {
            Intrinsics.checkNotNullParameter(fin2, "<this>");
            int i4 = fin2.f4158a;
            if (i4 <= 0 || fin2.b <= 0) {
                z2 = false;
            }
            if (z2) {
                int i5 = (i4 * fin2.b) / i;
                int i6 = i3 * i2;
                float f2 = fin2.c;
                if (i6 <= i5) {
                    return fin.a(fin, 0, 0, RangesKt.coerceAtMost(f2, f), 11);
                }
                fin fin3 = this.b;
                float f3 = (float) i3;
                float f4 = (float) i2;
                float coerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast((float) Math.sqrt((double) (((float) i5) / ((float) i6))), RangesKt.coerceAtLeast(((float) fin3.f4158a) / f3, ((float) fin3.b) / f4)), 1.0f);
                return new fin(tgc.l(Float.valueOf(f3 * coerceAtMost), 4), tgc.l(Float.valueOf(f4 * coerceAtMost), 4), RangesKt.coerceIn(f, fin3.c, f2), null);
            }
        }
        kg8.H("VideoTranscodeStrategyImpl", 3, new a(fin, this));
        return fin.a(fin, 0, 0, RangesKt.coerceAtMost(fin2.c, f), 11);
    }
}
