package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopoutFetcher.kt */
/* loaded from: classes8.dex */
public final class eo0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3778a;
    public final Uri b;
    public final Uri c;
    public final String d;
    public final Uri e;
    public final Uri f;
    public final String g;

    public eo0(String str, Uri uri, Uri uri2, Uri uri3, Uri uri4) {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        String uuid2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid2, "toString(...)");
        Intrinsics.checkNotNullParameter(str, "algoType");
        Intrinsics.checkNotNullParameter(uri, "imageInputUri");
        Intrinsics.checkNotNullParameter(uri2, "imageOutputUri");
        Intrinsics.checkNotNullParameter(uuid, "imageRequestId");
        Intrinsics.checkNotNullParameter(uri3, "videoInputUri");
        Intrinsics.checkNotNullParameter(uri4, "videoOutputUri");
        Intrinsics.checkNotNullParameter(uuid2, "videoRequestId");
        this.f3778a = str;
        this.b = uri;
        this.c = uri2;
        this.d = uuid;
        this.e = uri3;
        this.f = uri4;
        this.g = uuid2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eo0)) {
            return false;
        }
        eo0 eo0 = (eo0) obj;
        if (Intrinsics.areEqual(this.f3778a, eo0.f3778a) && Intrinsics.areEqual(this.b, eo0.b) && Intrinsics.areEqual(this.c, eo0.c) && Intrinsics.areEqual(this.d, eo0.d) && Intrinsics.areEqual(this.e, eo0.e) && Intrinsics.areEqual(this.f, eo0.f) && Intrinsics.areEqual(this.g, eo0.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int b = nl.b(this.d, (hashCode2 + ((hashCode + (this.f3778a.hashCode() * 31)) * 31)) * 31, 31);
        int hashCode3 = this.f.hashCode();
        return this.g.hashCode() + ((hashCode3 + ((this.e.hashCode() + b) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AlgoInput(algoType=");
        sb.append(this.f3778a);
        sb.append(", imageInputUri=");
        sb.append(this.b);
        sb.append(", imageOutputUri=");
        sb.append(this.c);
        sb.append(", imageRequestId=");
        sb.append(this.d);
        sb.append(", videoInputUri=");
        sb.append(this.e);
        sb.append(", videoOutputUri=");
        sb.append(this.f);
        sb.append(", videoRequestId=");
        return q15.a(sb, this.g, ')');
    }
}
