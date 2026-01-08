package com.oplus.aiunit.vision;

import java.util.Objects;

/* compiled from: CborTextString.java */
/* loaded from: classes.dex */
public final class f93 extends z83 {
    public final String c;

    public f93(String str) {
        this(str, -1);
    }

    @Override // com.oplus.aiunit.vision.z83
    public final boolean equals(Object obj) {
        if (!(obj instanceof f93)) {
            return false;
        }
        f93 f93 = (f93) obj;
        f93.getClass();
        if (!super.equals(obj) || !this.c.equals(f93.c)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.z83
    public final int hashCode() {
        String str = this.c;
        if (str == null) {
            return 0;
        }
        return str.hashCode() + Objects.hash(Integer.valueOf(super.hashCode()), Boolean.FALSE);
    }

    public final String toString() {
        String str = this.c;
        if (str == null) {
            return "null";
        }
        if (this.b == -1) {
            return if3.a("\"", str, "\"");
        }
        return this.b + "(\"" + str + "\")";
    }

    public f93(String str, long j) {
        super(3, j);
        this.c = str;
    }
}
