package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IAvEffectManager.kt */
/* loaded from: classes9.dex */
public final class ckl {
    @SerializedName("name")

    /* renamed from: a  reason: collision with root package name */
    private final String f2832a;
    @SerializedName("supportKey")
    private final List<String> b;

    public ckl(String str, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(str, "effectName");
        Intrinsics.checkNotNullParameter(arrayList, "supportKey");
        this.f2832a = str;
        this.b = arrayList;
    }

    public final String a() {
        return this.f2832a;
    }

    public final List<String> b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ckl)) {
            return false;
        }
        ckl ckl = (ckl) obj;
        if (Intrinsics.areEqual(this.f2832a, ckl.f2832a) && Intrinsics.areEqual(this.b, ckl.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f2832a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SupportEffectInfo(effectName=");
        sb.append(this.f2832a);
        sb.append(", supportKey=");
        return irl.a(sb, this.b, ')');
    }
}
