package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.gallerypaging.bean.LoadRequestState;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: LoadRequest.kt */
/* loaded from: classes9.dex */
public final class zsb<KEY, DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final usb<KEY> f13122a;
    public final iqe<KEY, DATA> b;
    public final String c;
    public LoadRequestState d = LoadRequestState.c.c;
    public int e = -1;
    public IntRange f;
    public IntRange g;
    public IntRange h;
    public z55<DATA> i;
    public z55<DATA> j;

    public zsb(usb<KEY> usb, iqe<KEY, DATA> iqe) {
        Intrinsics.checkNotNullParameter(usb, "loadOption");
        Intrinsics.checkNotNullParameter(iqe, "environment");
        this.f13122a = usb;
        this.b = iqe;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.c = uuid;
        IntRange.Companion companion = IntRange.Companion;
        this.f = companion.getEMPTY();
        this.g = companion.getEMPTY();
        this.h = companion.getEMPTY();
    }

    public final String a() {
        return "LoadRequest(id='" + this.c + "', loadOption=" + this.f13122a + ", state=" + this.d + ", indexOfKey=" + this.e + ", windowRange=" + this.f + ", activeRange=" + this.g + ", cacheRange=" + this.h + ", dataLoaded=" + this.i + ')';
    }

    public final String b() {
        StringBuilder sb = new StringBuilder("LoadRequest(Opt=");
        StringBuilder sb2 = new StringBuilder("LoadOpt(id=");
        usb<KEY> usb = this.f13122a;
        sb2.append(usb.f10959a);
        sb2.append(",ver=");
        sb2.append(usb.b);
        sb2.append(",key=");
        sb2.append(usb.c);
        sb2.append(')');
        sb.append(sb2.toString());
        sb.append(",indexOfKey=");
        sb.append(this.e);
        sb.append(",wRange=");
        sb.append(this.f);
        sb.append(",aRange=");
        sb.append(this.g);
        sb.append(",cRange=");
        sb.append(this.h);
        sb.append(",snapshot=");
        sb.append(this.i);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zsb)) {
            return false;
        }
        zsb zsb = (zsb) obj;
        if (Intrinsics.areEqual(this.f13122a, zsb.f13122a) && Intrinsics.areEqual(this.b, zsb.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f13122a.hashCode() * 31);
    }

    public final String toString() {
        return "LoadRequest(id='" + this.c + ", loadOption=" + this.f13122a + ", state=" + this.d + "')";
    }
}
