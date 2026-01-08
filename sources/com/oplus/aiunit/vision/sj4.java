package com.oplus.aiunit.vision;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollectionInfo.kt */
/* loaded from: classes9.dex */
public final class sj4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9951a;
    public final long b;
    public final String c = null;
    public final Intent d = null;

    public sj4(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "collectionId");
        this.f9951a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sj4)) {
            return false;
        }
        sj4 sj4 = (sj4) obj;
        if (Intrinsics.areEqual(this.f9951a, sj4.f9951a) && this.b == sj4.b && Intrinsics.areEqual(this.c, sj4.c) && Intrinsics.areEqual(this.d, sj4.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = u8b.a(this.b, this.f9951a.hashCode() * 31, 31);
        int i2 = 0;
        String str = this.c;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (a2 + i) * 31;
        Intent intent = this.d;
        if (intent != null) {
            i2 = intent.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "CollectionInfo(collectionId='" + this.f9951a + "', syncGeneration=" + this.b + ", accountName='" + this.c + "', configurationIntent=" + this.d + ')';
    }
}
