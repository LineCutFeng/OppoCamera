package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import androidx.collection.ArrayMapKt;
import com.oplus.aiunit.aikit.base.utils.BitmapUtil;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecordType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.TuplesKt;

/* compiled from: OliveVideoRecord.kt */
/* loaded from: classes10.dex */
public final class t6e extends xse {
    public final long A;
    public final boolean B;
    public final RecordType C;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final long r;
    public final long s;
    public final boolean t;
    public final String u;
    public final float v;
    public final long w;
    public final long x;
    public final int y;
    public final int z;

    public t6e() {
        this(0, 0, false, false, 0, 0, false, 0.0f, 0, 0, 0, 0, 0, BitmapUtil.kMaxChannelValue);
    }

    public static t6e o(t6e t6e, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j3, long j4, boolean z6, String str, float f, long j5, long j6, int i, int i2, long j7, int i3) {
        boolean z7;
        long j8;
        boolean z8;
        long j9;
        long j10;
        int i4;
        int i5;
        long j11 = (i3 & 1) != 0 ? t6e.j : j;
        long j12 = (i3 & 2) != 0 ? t6e.k : j2;
        boolean z9 = (i3 & 4) != 0 ? t6e.l : z;
        boolean z10 = (i3 & 8) != 0 ? t6e.m : z2;
        boolean z11 = (i3 & 16) != 0 ? t6e.n : z3;
        boolean z12 = (i3 & 32) != 0 ? t6e.p : z4;
        boolean z13 = (i3 & 64) != 0 ? t6e.q : z5;
        long j13 = (i3 & 128) != 0 ? t6e.r : j3;
        long j14 = (i3 & 256) != 0 ? t6e.s : j4;
        boolean z14 = (i3 & 512) != 0 ? t6e.t : z6;
        String str2 = (i3 & 1024) != 0 ? t6e.u : str;
        float f2 = (i3 & 2048) != 0 ? t6e.v : f;
        if ((i3 & 4096) != 0) {
            z7 = z11;
            j8 = t6e.w;
        } else {
            z7 = z11;
            j8 = j5;
        }
        if ((i3 & 8192) != 0) {
            z8 = z9;
            j9 = t6e.x;
        } else {
            z8 = z9;
            j9 = j6;
        }
        int i6 = (i3 & 16384) != 0 ? t6e.y : i;
        int i7 = (32768 & i3) != 0 ? t6e.z : i2;
        if ((i3 & 65536) != 0) {
            i5 = i6;
            i4 = i7;
            j10 = t6e.A;
        } else {
            i5 = i6;
            i4 = i7;
            j10 = j7;
        }
        return new t6e(j11, j12, z8, z10, z7, (!t6e.o && z13 == t6e.q && j13 == t6e.r && j14 == t6e.s && z14 == t6e.t && j8 == t6e.w && j9 == t6e.x) ? false : true, z12, z13, j13, j14, z14, str2, f2, j8, j9, i5, i4, j10);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final RecordType g() {
        return this.C;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return this.B;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void n() {
        Number number;
        Long l;
        Number number2;
        Long l2;
        Number number3;
        Long l3;
        Number number4;
        Long l4;
        Number number5;
        Float f;
        Number number6;
        Long l5;
        Number number7;
        Long l6;
        Number number8;
        Integer num;
        Number number9;
        Integer num2;
        Number number10;
        ArrayMap<String, Object> d = d();
        Object obj = d().get("olive_cover_time");
        Long l7 = null;
        if (obj instanceof Number) {
            number = (Number) obj;
        } else {
            number = null;
        }
        if (number != null) {
            l = Long.valueOf(number.longValue());
        } else {
            l = null;
        }
        d.put("olive_cover_time", l);
        ArrayMap<String, Object> d2 = d();
        Object obj2 = d().get("olive_original_time");
        if (obj2 instanceof Number) {
            number2 = (Number) obj2;
        } else {
            number2 = null;
        }
        if (number2 != null) {
            l2 = Long.valueOf(number2.longValue());
        } else {
            l2 = null;
        }
        d2.put("olive_original_time", l2);
        ArrayMap<String, Object> d3 = d();
        Object obj3 = d().get("olive_play_in");
        if (obj3 instanceof Number) {
            number3 = (Number) obj3;
        } else {
            number3 = null;
        }
        if (number3 != null) {
            l3 = Long.valueOf(number3.longValue());
        } else {
            l3 = null;
        }
        d3.put("olive_play_in", l3);
        ArrayMap<String, Object> d4 = d();
        Object obj4 = d().get("olive_play_out");
        if (obj4 instanceof Number) {
            number4 = (Number) obj4;
        } else {
            number4 = null;
        }
        if (number4 != null) {
            l4 = Long.valueOf(number4.longValue());
        } else {
            l4 = null;
        }
        d4.put("olive_play_out", l4);
        ArrayMap<String, Object> d5 = d();
        Object obj5 = d().get("olive_multiple");
        if (obj5 instanceof Number) {
            number5 = (Number) obj5;
        } else {
            number5 = null;
        }
        if (number5 != null) {
            f = Float.valueOf(number5.floatValue());
        } else {
            f = null;
        }
        d5.put("olive_multiple", f);
        ArrayMap<String, Object> d6 = d();
        Object obj6 = d().get("olive_trim_In");
        if (obj6 instanceof Number) {
            number6 = (Number) obj6;
        } else {
            number6 = null;
        }
        if (number6 != null) {
            l5 = Long.valueOf(number6.longValue());
        } else {
            l5 = null;
        }
        d6.put("olive_trim_In", l5);
        ArrayMap<String, Object> d7 = d();
        Object obj7 = d().get("olive_trim_out");
        if (obj7 instanceof Number) {
            number7 = (Number) obj7;
        } else {
            number7 = null;
        }
        if (number7 != null) {
            l6 = Long.valueOf(number7.longValue());
        } else {
            l6 = null;
        }
        d7.put("olive_trim_out", l6);
        ArrayMap<String, Object> d8 = d();
        Object obj8 = d().get("olive_slow_width");
        if (obj8 instanceof Number) {
            number8 = (Number) obj8;
        } else {
            number8 = null;
        }
        if (number8 != null) {
            num = Integer.valueOf(number8.intValue());
        } else {
            num = null;
        }
        d8.put("olive_slow_width", num);
        ArrayMap<String, Object> d9 = d();
        Object obj9 = d().get("olive_slow_height");
        if (obj9 instanceof Number) {
            number9 = (Number) obj9;
        } else {
            number9 = null;
        }
        if (number9 != null) {
            num2 = Integer.valueOf(number9.intValue());
        } else {
            num2 = null;
        }
        d9.put("olive_slow_height", num2);
        ArrayMap<String, Object> d10 = d();
        Object obj10 = d().get("olive_slow_duration");
        if (obj10 instanceof Number) {
            number10 = (Number) obj10;
        } else {
            number10 = null;
        }
        if (number10 != null) {
            l7 = Long.valueOf(number10.longValue());
        }
        d10.put("olive_slow_duration", l7);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OliveVideoRecord(coverTimeMs=");
        sb.append(this.j);
        sb.append(",originalTimeMs=");
        sb.append(this.k);
        sb.append(",hasImageCoverChanged=");
        sb.append(this.l);
        sb.append(",hasSupportRestoreOriginalExt=");
        sb.append(this.m);
        sb.append(",hasShowUnSupportTips=");
        sb.append(this.n);
        sb.append(",hasVideoModified=");
        sb.append(this.o);
        sb.append(",oliveEnable=");
        sb.append(this.p);
        sb.append(",oliveSoundEnable=");
        sb.append(this.q);
        sb.append(",playInUs=");
        sb.append(this.r);
        sb.append(",playOutUs=");
        sb.append(this.s);
        sb.append(",slowMotionEnable=");
        sb.append(this.t);
        sb.append(",slowMotionPath=");
        sb.append(this.u);
        sb.append(",slowMotionMultiple=");
        sb.append(this.v);
        sb.append(",slowMotionTrimInUs=");
        sb.append(this.w);
        sb.append(",slowMotionTrimOutUs=");
        sb.append(this.x);
        sb.append(",slowMotionVideoWidth=");
        sb.append(this.y);
        sb.append(",slowMotionVideoHeight=");
        sb.append(this.z);
        sb.append(",slowMotionDurationUs=");
        return mu7.a(sb, this.A, ')');
    }

    public /* synthetic */ t6e(long j, long j2, boolean z, boolean z2, long j3, long j4, boolean z3, float f, long j5, long j6, int i, int i2, long j7, int i3) {
        this((i3 & 1) != 0 ? -1 : j, (i3 & 2) != 0 ? -1 : j2, false, false, false, false, (i3 & 64) != 0 ? true : z, (i3 & 128) != 0 ? true : z2, (i3 & 256) != 0 ? 0 : j3, (i3 & 512) != 0 ? -1 : j4, (i3 & 1024) != 0 ? false : z3, null, (i3 & 4096) != 0 ? 4.0f : f, (i3 & 8192) != 0 ? -1 : j5, (i3 & 16384) != 0 ? -1 : j6, (32768 & i3) != 0 ? 0 : i, (i3 & 65536) != 0 ? 0 : i2, (i3 & 131072) != 0 ? 0 : j7);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t6e(long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, long j3, long j4, boolean z7, String str, float f, long j5, long j6, int i, int i2, long j7) {
        super(AvEffect.a0.b, ArrayMapKt.arrayMapOf(TuplesKt.to(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "video_slow_motion"), TuplesKt.to("olive_cover_time", Long.valueOf(j)), TuplesKt.to("olive_original_time", Long.valueOf(j2)), TuplesKt.to("olive_enable", Boolean.valueOf(z5)), TuplesKt.to("olive_sound_enable", Boolean.valueOf(z6)), TuplesKt.to("olive_play_in", Long.valueOf(j3)), TuplesKt.to("olive_play_out", Long.valueOf(j4)), TuplesKt.to("olive_slow_motion_enable", Boolean.valueOf(z7)), TuplesKt.to("olive_multiple", Float.valueOf(f)), TuplesKt.to("olive_trim_In", Long.valueOf(j5)), TuplesKt.to("olive_trim_out", Long.valueOf(j6)), TuplesKt.to("olive_slow_width", Integer.valueOf(i)), TuplesKt.to("olive_slow_height", Integer.valueOf(i2)), TuplesKt.to("olive_slow_duration", Long.valueOf(j7))), 0.0f);
        AvEffect.a0.f14093a.getClass();
        this.j = j;
        this.k = j2;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = z5;
        this.q = z6;
        this.r = j3;
        this.s = j4;
        this.t = z7;
        this.u = str;
        this.v = f;
        this.w = j5;
        this.x = j6;
        this.y = i;
        this.z = i2;
        this.A = j7;
        this.B = true;
        this.C = RecordType.VIDEO;
    }
}
