package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AssetSource.kt */
/* loaded from: classes8.dex */
public final class d81 implements c81 {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f3157a;
    public final Uri b;
    public final Uri c;
    public final Uri d;

    public d81(Uri uri, Uri uri2, Uri uri3, Uri uri4) {
        Intrinsics.checkNotNullParameter(uri, "res");
        this.f3157a = uri;
        this.b = uri2;
        this.c = uri3;
        this.d = uri4;
    }

    @Override // com.oplus.aiunit.vision.c81
    public final Uri a() {
        return this.f3157a;
    }

    @Override // com.oplus.aiunit.vision.c81
    public final Uri b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.c81
    public final Uri c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d81)) {
            return false;
        }
        d81 d81 = (d81) obj;
        if (Intrinsics.areEqual(this.f3157a, d81.f3157a) && Intrinsics.areEqual(this.b, d81.b) && Intrinsics.areEqual(this.c, d81.c) && Intrinsics.areEqual(this.d, d81.d)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.c81
    public final Uri getContent() {
        return this.b;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = this.f3157a.hashCode() * 31;
        int i3 = 0;
        Uri uri = this.b;
        if (uri == null) {
            i = 0;
        } else {
            i = uri.hashCode();
        }
        int i4 = (hashCode + i) * 31;
        Uri uri2 = this.c;
        if (uri2 == null) {
            i2 = 0;
        } else {
            i2 = uri2.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        Uri uri3 = this.d;
        if (uri3 != null) {
            i3 = uri3.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        return "AssetSourceImpl(res=" + this.f3157a + ", content=" + this.b + ", overlayRes=" + this.c + ", overlayContent=" + this.d + ")";
    }
}
