package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IParameterizeAbility.kt */
@SourceDebugExtension({"SMAP\nIParameterizeAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IParameterizeAbility.kt\ncom/oplus/gallery/framework/abilities/parameterization/ParametricExtendEntity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1#2:144\n*E\n"})
/* loaded from: classes9.dex */
public final class pse {
    @SerializedName("originalFileSubPath")

    /* renamed from: a  reason: collision with root package name */
    private final String f8679a;
    @SerializedName("contentEditFileSubPath")
    private final String b;
    @SerializedName("hasContentEdit")
    private final boolean c;
    @SerializedName("originResDir")
    private final String d;

    public pse(String str, String str2, boolean z, String str3) {
        this.f8679a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
    }

    public final String a() {
        if (this.b == null) {
            return null;
        }
        return OplusEnvironment.c() + this.b;
    }

    public final String b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        if (this.d == null) {
            return null;
        }
        return OplusEnvironment.c() + this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pse)) {
            return false;
        }
        pse pse = (pse) obj;
        if (Intrinsics.areEqual(this.f8679a, pse.f8679a) && Intrinsics.areEqual(this.b, pse.b) && this.c == pse.c && Intrinsics.areEqual(this.d, pse.d)) {
            return true;
        }
        return false;
    }

    public final String f() {
        if (this.f8679a == null) {
            return null;
        }
        return OplusEnvironment.c() + this.f8679a;
    }

    public final String g() {
        return this.f8679a;
    }

    public final boolean h() {
        return this.c;
    }

    public final int hashCode() {
        int i;
        int i2;
        String str = this.f8679a;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        String str2 = this.b;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a2 = rd5.a(this.c, (i4 + i2) * 31, 31);
        String str3 = this.d;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return a2 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParametricExtendEntity(originalFileSubPath=");
        sb.append(this.f8679a);
        sb.append(", contentEditFileSubPath=");
        sb.append(this.b);
        sb.append(", hasContentEdit=");
        sb.append(this.c);
        sb.append(", originResDir=");
        return q15.a(sb, this.d, ')');
    }
}
