package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UriDataInfo.kt */
@SourceDebugExtension({"SMAP\nUriDataInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UriDataInfo.kt\ncom/oplus/aiwidgets/sdk/data/UriDataInfo\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,29:1\n37#2,2:30\n*S KotlinDebug\n*F\n+ 1 UriDataInfo.kt\ncom/oplus/aiwidgets/sdk/data/UriDataInfo\n*L\n27#1:30,2\n*E\n"})
/* loaded from: classes7.dex */
public final class d7n {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f3148a;
    public final String b;
    public final Bundle c = null;

    public d7n(Uri uri, String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f3148a = uri;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d7n)) {
            return false;
        }
        d7n d7n = (d7n) obj;
        if (Intrinsics.areEqual(this.f3148a, d7n.f3148a) && Intrinsics.areEqual(this.b, d7n.b) && Intrinsics.areEqual(this.c, d7n.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f3148a.hashCode() * 31;
        int i2 = 0;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        Bundle bundle = this.c;
        if (bundle != null) {
            i2 = bundle.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "UriDataInfo(uri=" + this.f3148a + ", mimeType=" + this.b + ", extra=" + this.c + ")";
    }
}
