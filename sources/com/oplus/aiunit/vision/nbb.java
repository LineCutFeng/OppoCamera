package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimelineReloadInfo.kt */
/* loaded from: classes8.dex */
public final class nbb {

    /* renamed from: a  reason: collision with root package name */
    public final int f7521a;
    public final qlc b;
    public final long c;
    public long d;

    public nbb() {
        this(0);
    }

    public final boolean equals(Object obj) {
        nbb nbb;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof nbb) && this.f7521a == (nbb = (nbb) obj).f7521a && Intrinsics.areEqual(this.b, nbb.b) && this.c == nbb.c && this.d == nbb.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f7521a) * 31;
        qlc qlc = this.b;
        if (qlc == null) {
            i = 0;
        } else {
            i = qlc.hashCode();
        }
        return Long.hashCode(this.d) + u8b.a(this.c, (hashCode + i) * 31, 31);
    }

    public final String toString() {
        fue fue;
        StringBuilder sb = new StringBuilder("[pos:");
        sb.append(this.f7521a);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        qlc qlc = this.b;
        if (qlc != null) {
            fue = qlc.b;
        } else {
            fue = null;
        }
        sb.append(fue);
        sb.append(']');
        return sb.toString();
    }

    public /* synthetic */ nbb(int i) {
        this(-1, -1, -1, null);
    }

    public nbb(int i, long j, long j2, qlc qlc) {
        this.f7521a = i;
        this.b = qlc;
        this.c = j;
        this.d = j2;
    }
}
