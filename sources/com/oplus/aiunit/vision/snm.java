package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackResponse.kt */
/* loaded from: classes11.dex */
public final class snm {

    /* renamed from: a  reason: collision with root package name */
    public final int f10010a;
    public final String b;
    public final Map<String, String> c;
    public final byte[] d;
    public final long e;
    public final Map<String, Object> f;

    public snm(int i, String str, Map<String, String> map, byte[] bArr, long j, Map<String, Object> map2) {
        Intrinsics.checkParameterIsNotNull(str, "message");
        Intrinsics.checkParameterIsNotNull(map, Downloads.Impl.RequestHeaders.COLUMN_HEADER);
        Intrinsics.checkParameterIsNotNull(bArr, TtmlNode.TAG_BODY);
        Intrinsics.checkParameterIsNotNull(map2, "configs");
        this.f10010a = i;
        this.b = str;
        this.c = map;
        this.d = bArr;
        this.e = j;
        this.f = map2;
    }

    public final boolean a() {
        if (this.f10010a == 200) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(snm.class, cls)) {
            return false;
        }
        if (obj != null) {
            snm snm = (snm) obj;
            if (this.f10010a == snm.f10010a && !(!Intrinsics.areEqual(this.b, snm.b)) && !(!Intrinsics.areEqual(this.c, snm.c)) && Arrays.equals(this.d, snm.d) && this.e == snm.e && !(!Intrinsics.areEqual(this.f, snm.f))) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.upload.net.model.TrackResponse");
    }

    public final int hashCode() {
        int b = nl.b(this.b, this.f10010a * 31, 31);
        int hashCode = Arrays.hashCode(this.d);
        return this.f.hashCode() + u8b.a(this.e, (hashCode + ((this.c.hashCode() + b) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackResponse(code=");
        sb.append(this.f10010a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", header=");
        sb.append(this.c);
        sb.append(", body=");
        tb.b(this.d, sb, ", contentLength=");
        sb.append(this.e);
        sb.append(", configs=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
