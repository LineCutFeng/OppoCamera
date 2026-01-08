package com.oplus.aiunit.vision;

import org.apache.commons.codec.language.Soundex;

/* compiled from: CallStat.kt */
/* loaded from: classes6.dex */
public final class km7 {

    /* renamed from: a  reason: collision with root package name */
    public long f6380a;
    public long b;
    public long c;

    public km7() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof km7)) {
            return false;
        }
        km7 km7 = (km7) obj;
        if (this.f6380a == km7.f6380a && this.b == km7.b && this.c == km7.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f6380a;
        long j2 = this.b;
        long j3 = this.c;
        return (((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3));
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: long : 0x0005: IGET  (r1v0 long A[REMOVE]) = (r4v0 'this' com.oplus.aiunit.vision.km7 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.km7.a long), (wrap: char : ?: SGET   org.apache.commons.codec.language.Soundex.SILENT_MARKER char), (wrap: long : 0x000f: IGET  (r2v0 long A[REMOVE]) = (r4v0 'this' com.oplus.aiunit.vision.km7 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.km7.b long), (wrap: char : ?: SGET   org.apache.commons.codec.language.Soundex.SILENT_MARKER char), (wrap: long : 0x0017: IGET  (r1v2 long A[REMOVE]) = (r4v0 'this' com.oplus.aiunit.vision.km7 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.km7.c long)] */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6380a);
        sb.append(Soundex.SILENT_MARKER);
        sb.append(this.b);
        sb.append(Soundex.SILENT_MARKER);
        sb.append(this.c);
        return sb.toString();
    }

    public km7(int i) {
        this.f6380a = 0;
        this.b = 0;
        this.c = 0;
    }
}
