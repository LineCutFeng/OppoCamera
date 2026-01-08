package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaCodecDetector.kt */
/* loaded from: classes9.dex */
public final class ric {

    /* renamed from: a  reason: collision with root package name */
    public final String f9494a;
    public final String b = "video/hevc";
    public final List<qic> c;

    public ric(String str, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter("video/hevc", "mimeType");
        Intrinsics.checkNotNullParameter(arrayList, "filterList");
        this.f9494a = str;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ric)) {
            return false;
        }
        ric ric = (ric) obj;
        if (Intrinsics.areEqual(this.f9494a, ric.f9494a) && Intrinsics.areEqual(this.b, ric.b) && Intrinsics.areEqual(this.c, ric.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + nl.b(this.b, this.f9494a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaCodecFilterInfo(name=");
        sb.append(this.f9494a);
        sb.append(", mimeType=");
        sb.append(this.b);
        sb.append(", filterList=");
        return irl.a(sb, this.c, ')');
    }
}
