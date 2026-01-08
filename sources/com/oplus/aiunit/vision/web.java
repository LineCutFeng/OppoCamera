package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.webkit.ProxyConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: KeyPath.java */
/* loaded from: classes7.dex */
public final class web {
    public static final web c = new web("COMPOSITION");

    /* renamed from: a  reason: collision with root package name */
    public final List<String> f11664a;
    @Nullable
    public yeb b;

    public web(String... strArr) {
        this.f11664a = Arrays.asList(strArr);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean a(int i, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        List<String> list = this.f11664a;
        if (i >= list.size()) {
            return false;
        }
        if (i == list.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        String str2 = list.get(i);
        if (!str2.equals("**")) {
            if (str2.equals(str) || str2.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((z || (i == list.size() - 2 && list.get(list.size() - 1).equals("**"))) && z3) {
                return true;
            }
            return false;
        }
        if (z || !list.get(i + 1).equals(str)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            if (i == list.size() - 2 || (i == list.size() - 3 && list.get(list.size() - 1).equals("**"))) {
                return true;
            }
            return false;
        } else if (z) {
            return true;
        } else {
            int i2 = i + 1;
            if (i2 < list.size() - 1) {
                return false;
            }
            return list.get(i2).equals(str);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final int b(int i, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List<String> list = this.f11664a;
        if (!list.get(i).equals("**")) {
            return 1;
        }
        if (i != list.size() - 1 && list.get(i + 1).equals(str)) {
            return 2;
        }
        return 0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean c(int i, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List<String> list = this.f11664a;
        if (i >= list.size()) {
            return false;
        }
        if (list.get(i).equals(str) || list.get(i).equals("**") || list.get(i).equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
            return true;
        }
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean d(int i, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List<String> list = this.f11664a;
        if (i < list.size() - 1 || list.get(i).equals("**")) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || web.class != obj.getClass()) {
            return false;
        }
        web web = (web) obj;
        if (!this.f11664a.equals(web.f11664a)) {
            return false;
        }
        yeb yeb = this.b;
        if (yeb != null) {
            return yeb.equals(web.b);
        }
        if (web.b == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f11664a.hashCode() * 31;
        yeb yeb = this.b;
        if (yeb != null) {
            i = yeb.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    public final String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("KeyPath{keys=");
        sb.append(this.f11664a);
        sb.append(",resolved=");
        if (this.b != null) {
            z = true;
        } else {
            z = false;
        }
        return lg2.c(sb, z, '}');
    }

    public web(web web) {
        this.f11664a = new ArrayList(web.f11664a);
        this.b = web.b;
    }
}
