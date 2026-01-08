package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ParametricProjectDataHelper.kt */
@SourceDebugExtension({"SMAP\nParametricProjectDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParametricProjectDataHelper.kt\ncom/oplus/gallery/business_lib/photoeditor/ParametricDataEntity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,715:1\n1#2:716\n*E\n"})
/* loaded from: classes8.dex */
public final class lse {

    /* renamed from: a  reason: collision with root package name */
    public final String f6900a;
    public String b;
    public String c;
    public final int d;
    public String e;

    public lse() {
        this((String) null, (String) null, (String) null, (String) null, 31);
    }

    public final String a() {
        if (this.c == null) {
            return null;
        }
        return OplusEnvironment.c() + this.c;
    }

    public final String b() {
        if (this.e == null) {
            return null;
        }
        return OplusEnvironment.c() + this.e;
    }

    public final String c() {
        if (this.b == null) {
            return null;
        }
        return OplusEnvironment.c() + this.b;
    }

    public final Uri d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GalleryFileProvider.a aVar = GalleryFileProvider.Companion;
        String c = c();
        aVar.getClass();
        return GalleryFileProvider.a.f(context, c);
    }

    public final String e() {
        String b = b();
        if (b != null) {
            return vdo.a(wdo.a(b), tt7.c, "slow_frame.mp4");
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lse)) {
            return false;
        }
        lse lse = (lse) obj;
        if (Intrinsics.areEqual(this.f6900a, lse.f6900a) && Intrinsics.areEqual(this.b, lse.b) && Intrinsics.areEqual(this.c, lse.c) && this.d == lse.d && Intrinsics.areEqual(this.e, lse.e)) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (this.d == 0) {
            return true;
        }
        return false;
    }

    public final void g(String str) {
        this.c = str;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        String str = this.f6900a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i5 = i * 31;
        String str2 = this.b;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.c;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int a2 = l65.a(this.d, (i6 + i3) * 31, 31);
        String str4 = this.e;
        if (str4 != null) {
            i4 = str4.hashCode();
        }
        return a2 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[filePath = ");
        sb.append(this.f6900a);
        sb.append(", originFileRelativePath = ");
        sb.append(this.b);
        sb.append(", contentEditFileRelativePath = ");
        sb.append(this.c);
        sb.append(", invalid=");
        sb.append(this.d);
        sb.append("originRes = ");
        return q15.a(sb, this.e, ']');
    }

    public lse(int i, String str, String str2, String str3, String str4) {
        this.f6900a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
    }

    public /* synthetic */ lse(String str, String str2, String str3, String str4, int i) {
        this(0, (i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 16) != 0 ? null : str4);
    }
}
