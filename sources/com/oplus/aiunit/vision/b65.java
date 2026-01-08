package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InputArgumentsVM.kt */
/* loaded from: classes10.dex */
public final class b65 {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f2226a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final Uri f;
    public final String g;
    public boolean h;
    public final boolean i;

    public b65(Uri uri, String str, String str2, String str3, int i, Uri uri2, String str4, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(uri, RequestParamConstant.PARAM_KEY_IMAGE_URI);
        this.f2226a = uri;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = uri2;
        this.g = str4;
        this.h = z;
        this.i = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b65)) {
            return false;
        }
        b65 b65 = (b65) obj;
        if (Intrinsics.areEqual(this.f2226a, b65.f2226a) && Intrinsics.areEqual(this.b, b65.b) && Intrinsics.areEqual(this.c, b65.c) && Intrinsics.areEqual(this.d, b65.d) && this.e == b65.e && Intrinsics.areEqual(this.f, b65.f) && Intrinsics.areEqual(this.g, b65.g) && this.h == b65.h && this.i == b65.i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int hashCode = this.f2226a.hashCode() * 31;
        int i5 = 0;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i6 = (hashCode + i) * 31;
        String str2 = this.c;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.d;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int a2 = l65.a(this.e, (i7 + i3) * 31, 31);
        Uri uri = this.f;
        if (uri == null) {
            i4 = 0;
        } else {
            i4 = uri.hashCode();
        }
        int i8 = (a2 + i4) * 31;
        String str4 = this.g;
        if (str4 != null) {
            i5 = str4.hashCode();
        }
        return Boolean.hashCode(this.i) + rd5.a(this.h, (i8 + i5) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataSource(");
        String[] strArr = new String[8];
        strArr[0] = "imageUri=" + this.f2226a;
        StringBuilder sb2 = new StringBuilder("filePath=");
        boolean t = bi8.t();
        String str = this.b;
        if (!t) {
            str = que.b.a(str);
        }
        sb2.append(str);
        strArr[1] = sb2.toString();
        strArr[2] = "mediaItemPath=" + this.c;
        strArr[3] = "mediaSetPath=" + this.d;
        strArr[4] = "rotation=" + this.e;
        strArr[5] = "recoverUri=" + this.f;
        strArr[6] = "recoverFilePath=" + this.g;
        strArr[7] = "hasContentEdit=" + this.h;
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ", ", null, null, 0, null, null, 62, null));
        sb.append(")");
        String sb3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        return sb3;
    }

    public /* synthetic */ b65(Uri uri, String str, String str2, String str3, int i, Uri uri2, boolean z, int i2) {
        this(uri, str, str2, str3, i, (i2 & 32) != 0 ? null : uri2, null, false, (i2 & 256) != 0 ? false : z);
    }
}
