package com.oplus.aiunit.vision;

/* compiled from: Lexeme.java */
/* loaded from: classes8.dex */
public final class kmb implements Comparable<kmb> {

    /* renamed from: a  reason: collision with root package name */
    public final int f6382a;
    public final int b;
    public int c;
    public String d;
    public final int e;

    public kmb(int i, int i2, int i3) {
        this.f6382a = i;
        this.b = i2;
        if (i3 >= 0) {
            this.c = i3;
            this.e = 4;
            return;
        }
        throw new IllegalArgumentException("mLength < 0");
    }

    /* renamed from: a */
    public final int compareTo(kmb kmb) {
        int i = kmb.b;
        int i2 = this.b;
        if (i2 < i) {
            return -1;
        }
        if (i2 == i) {
            int i3 = this.c;
            int i4 = kmb.c;
            if (i3 > i4) {
                return -1;
            }
            if (i3 == i4) {
                return 0;
            }
        }
        return 1;
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof kmb) {
            kmb kmb = (kmb) obj;
            if (this.f6382a == kmb.f6382a && this.b == kmb.b && this.c == kmb.c) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        int i = this.f6382a;
        int i2 = this.b;
        int i3 = i + i2;
        int i4 = this.c;
        int i5 = i + i2 + i4;
        return (((i3 * i5) % i4) * 11) + (i5 * 31) + (i3 * 37);
    }

    @Override // java.lang.Object
    public final String toString() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        int i = this.f6382a;
        int i2 = this.b;
        stringBuffer.append(i + i2);
        stringBuffer.append("-");
        stringBuffer.append(((i + i2) + this.c) - 1);
        stringBuffer.append(" : ");
        stringBuffer.append(this.d);
        stringBuffer.append(" : \t");
        int i3 = this.e;
        if (i3 == 1) {
            str = "ENGLISH";
        } else if (i3 == 2) {
            str = "ARABIC";
        } else if (i3 == 3) {
            str = "LETTER";
        } else if (i3 == 4) {
            str = "CN_WORD";
        } else if (i3 == 8) {
            str = "OTHER_CJK";
        } else if (i3 != 64) {
            str = "UNKONW";
        } else {
            str = "CN_CHAR";
        }
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
