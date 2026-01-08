package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: QueryCompletionEntry.java */
/* loaded from: classes7.dex */
public final class y9i {

    /* renamed from: a  reason: collision with root package name */
    public final String f12460a;
    public final int b;
    public String c;
    public final String d;

    public y9i(String str, int i, String str2, String str3) {
        this.d = str;
        this.b = i;
        this.c = str2;
        this.f12460a = str3;
    }

    public final boolean a() {
        int i = this.b;
        int i2 = i & 15;
        String str = this.d;
        String str2 = this.f12460a;
        if (i2 > 0) {
            if (cni.a(str2, str) || cni.a(str, str2)) {
                return true;
            }
            return false;
        } else if ((i & 3840) > 0) {
            List<String> list = cni.f2913a;
            Intrinsics.checkNotNullParameter(str2, "rawQuery");
            Intrinsics.checkNotNullParameter(str, "completedQuery");
            return new Regex(eq.a(str2, "(省|自治区|壮族自治区|回族自治区|维吾尔自治区|特别行政区|市|地区|区|自治州|盟|县|街道|\\(中国\\))?")).matches(str);
        } else if (TextUtils.isEmpty(str2) || !str2.trim().equals(str.trim())) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y9i.class != obj.getClass()) {
            return false;
        }
        y9i y9i = (y9i) obj;
        if (this.b != y9i.b || !Objects.equals(this.c, y9i.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), this.c);
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("QueryCompletionEntry{rawQuery=");
        sb.append(this.f12460a);
        sb.append(", completedQuery=");
        sb.append(this.d);
        sb.append(", entityType=");
        int i = this.b;
        sb.append(i);
        sb.append("(");
        sb.append(st0.i(i));
        sb.append("), entityValue=");
        return q15.a(sb, this.c, '}');
    }
}
