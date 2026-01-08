package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FileOperation.kt */
/* loaded from: classes8.dex */
public final class z3j {

    /* renamed from: a  reason: collision with root package name */
    public final int f12833a;
    public final int b;
    public final int c;
    public final int d;
    public final OplusEnvironment.StorageType e;
    public final StorageLimitHelper.State f;
    public final boolean g;
    public final int h;
    public final int i;
    public final long j;

    public z3j() {
        this(0, 0, 0, 0, null, null, false, 0, 0, 0, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES);
    }

    public final boolean equals(Object obj) {
        z3j z3j;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof z3j) && this.f12833a == (z3j = (z3j) obj).f12833a && this.b == z3j.b && this.c == z3j.c && this.d == z3j.d && this.e == z3j.e && this.f == z3j.f && this.g == z3j.g && this.h == z3j.h && this.i == z3j.i && this.j == z3j.j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f12833a) * 31, 31), 31), 31);
        int hashCode = this.f.hashCode();
        return Long.hashCode(this.j) + l65.a(this.i, l65.a(this.h, rd5.a(this.g, (hashCode + ((this.e.hashCode() + a2) * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResultEntry(resultCode=");
        sb.append(this.f12833a);
        sb.append(", succeedCount=");
        sb.append(this.b);
        sb.append(", filterCount=");
        sb.append(this.c);
        sb.append(", failedCount=");
        sb.append(this.d);
        sb.append(", storageType=");
        sb.append(this.e);
        sb.append(", state=");
        sb.append(this.f);
        sb.append(", isAllTheSame=");
        sb.append(this.g);
        sb.append(", sameCount=");
        sb.append(this.h);
        sb.append(", storageLimitCnt=");
        sb.append(this.i);
        sb.append(", storageLimitSize=");
        return mu7.a(sb, this.j, ')');
    }

    public z3j(int i, int i2, int i3, int i4, OplusEnvironment.StorageType storageType, StorageLimitHelper.State state, boolean z, int i5, int i6, long j, int i7) {
        i = (i7 & 1) != 0 ? -1 : i;
        i2 = (i7 & 2) != 0 ? 0 : i2;
        i3 = (i7 & 4) != 0 ? 0 : i3;
        i4 = (i7 & 8) != 0 ? 0 : i4;
        storageType = (i7 & 16) != 0 ? OplusEnvironment.StorageType.PHONE_STORAGE : storageType;
        state = (i7 & 32) != 0 ? StorageLimitHelper.State.OK : state;
        z = (i7 & 64) != 0 ? false : z;
        i5 = (i7 & 128) != 0 ? 0 : i5;
        i6 = (i7 & 256) != 0 ? 0 : i6;
        j = (i7 & 512) != 0 ? 0 : j;
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        Intrinsics.checkNotNullParameter(state, "state");
        this.f12833a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = storageType;
        this.f = state;
        this.g = z;
        this.h = i5;
        this.i = i6;
        this.j = j;
    }
}
