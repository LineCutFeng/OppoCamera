package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplus.tool.trackinglib.GLog;
import com.oplus.tool.trackinglib.MediaType;
import com.oplus.tool.trackinglib.OpType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OpTracker.kt */
/* loaded from: classes4.dex */
public final class pce {

    /* renamed from: a  reason: collision with root package name */
    public final OpType f8433a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public int f;
    public int g;
    public int h;
    public int i;

    /* compiled from: OpTracker.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8434a;

        static {
            int[] iArr = new int[MediaType.values().length];
            iArr[MediaType.MEDIA_TYPE_IMAGE.ordinal()] = 1;
            iArr[MediaType.MEDIA_TYPE_AUDIO.ordinal()] = 2;
            iArr[MediaType.MEDIA_TYPE_VIDEO.ordinal()] = 3;
            iArr[MediaType.MEDIA_TYPE_NONE.ordinal()] = 4;
            f8434a = iArr;
        }
    }

    public pce() {
        this(null, null, null, null, null, 511);
    }

    public final void a(MediaType mediaType, int i) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.f += i;
        int i2 = a.f8434a[mediaType.ordinal()];
        if (i2 == 1) {
            this.g += i;
        } else if (i2 == 2) {
            this.h += i;
        } else if (i2 == 3) {
            this.i += i;
        } else if (i2 == 4) {
            GLog.f16206a.d("OpTrackerItem", "increase, invalid media type", null);
        }
    }

    public final boolean equals(Object obj) {
        pce pce;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof pce) && this.f8433a == (pce = (pce) obj).f8433a && Intrinsics.areEqual(this.b, pce.b) && Intrinsics.areEqual(this.c, pce.c) && Intrinsics.areEqual(this.d, pce.d) && Intrinsics.areEqual(this.e, pce.e) && this.f == pce.f && this.g == pce.g && this.h == pce.h && this.i == pce.i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + l65.a(this.h, l65.a(this.g, l65.a(this.f, nl.b(this.e, nl.b(this.d, nl.b(this.c, nl.b(this.b, this.f8433a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpTrackerItem(op=");
        sb.append(this.f8433a);
        sb.append(", opTime=");
        sb.append(this.b);
        sb.append(", opPath=");
        sb.append(this.c);
        sb.append(", dirPath=");
        sb.append(this.d);
        sb.append(", tgtDirPath=");
        sb.append(this.e);
        sb.append(", allCount=");
        sb.append(this.f);
        sb.append(", imageCount=");
        sb.append(this.g);
        sb.append(", audioCount=");
        sb.append(this.h);
        sb.append(", videoCount=");
        return kj1.a(sb, this.i, ')');
    }

    public pce(OpType opType, String str, String str2, String str3, String str4, int i) {
        opType = (i & 1) != 0 ? OpType.OTHERS : opType;
        str = (i & 2) != 0 ? "" : str;
        str2 = (i & 4) != 0 ? "" : str2;
        str3 = (i & 8) != 0 ? "" : str3;
        str4 = (i & 16) != 0 ? "" : str4;
        Intrinsics.checkNotNullParameter(opType, OpMergeEffect.EFFECT_NAME);
        Intrinsics.checkNotNullParameter(str, "opTime");
        Intrinsics.checkNotNullParameter(str2, "opPath");
        Intrinsics.checkNotNullParameter(str3, "dirPath");
        Intrinsics.checkNotNullParameter(str4, "tgtDirPath");
        this.f8433a = opType;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }
}
