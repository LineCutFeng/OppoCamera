package com.oplus.aiunit.vision;

import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelGraphBean.kt */
/* loaded from: classes9.dex */
public final class bib {

    /* renamed from: a  reason: collision with root package name */
    public final String f2381a;
    public final String b;
    public final int c;

    public bib(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "wordA");
        Intrinsics.checkNotNullParameter(str2, "wordB");
        this.f2381a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof bib)) {
            return false;
        }
        return Intrinsics.areEqual(((bib) obj).f2381a, this.f2381a);
    }

    public final int hashCode() {
        int hashCode = Objects.hashCode(this.b);
        return Objects.hashCode(Integer.valueOf(this.c)) + ((hashCode + (Objects.hashCode(this.f2381a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LabelGraphBean(wordA=");
        sb.append(this.f2381a);
        sb.append(", wordB=");
        sb.append(this.b);
        sb.append(", relationType=");
        return kj1.a(sb, this.c, ')');
    }
}
