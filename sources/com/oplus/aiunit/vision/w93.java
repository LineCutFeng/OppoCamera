package com.oplus.aiunit.vision;

import javolution.util.FastComparator;

/* compiled from: CharArray.java */
/* loaded from: classes4.dex */
public final class w93 implements CharSequence, Comparable {
    public static final char[] d = new char[0];

    /* renamed from: a  reason: collision with root package name */
    public char[] f11609a;
    public int b;
    public int c;

    public w93() {
        this.f11609a = d;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        if (i >= 0 && i < this.c) {
            return this.f11609a[this.b + i];
        }
        throw new IndexOutOfBoundsException(bic.a("index: ", i));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return FastComparator.LEXICAL.compare(this, obj);
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        int i;
        if (obj instanceof String) {
            String str = (String) obj;
            if (str == null || this.c != str.length()) {
                return false;
            }
            int i2 = this.c;
            int i3 = this.b + i2;
            do {
                i2--;
                if (i2 < 0) {
                    return true;
                }
                i3--;
            } while (this.f11609a[i3] == str.charAt(i2));
            return false;
        } else if (obj instanceof w93) {
            w93 w93 = (w93) obj;
            if (this == w93) {
                return true;
            }
            if (w93 == null || (i = this.c) != w93.c) {
                return false;
            }
            char[] cArr = w93.f11609a;
            int i4 = w93.b + i;
            int i5 = this.b + i;
            do {
                i5--;
                if (i5 < this.b) {
                    return true;
                }
                i4--;
            } while (this.f11609a[i5] == cArr[i4]);
            return false;
        } else if (!(obj instanceof CharSequence)) {
            return false;
        } else {
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence == null || this.c != charSequence.length()) {
                return false;
            }
            int i6 = this.c;
            int i7 = this.b + i6;
            do {
                i6--;
                if (i6 < 0) {
                    return true;
                }
                i7--;
            } while (this.f11609a[i7] == charSequence.charAt(i6));
            return false;
        }
    }

    @Override // java.lang.Object
    public final int hashCode() {
        int i = this.b;
        int i2 = 0;
        int i3 = 0;
        while (i2 < this.c) {
            i3 = (i3 * 31) + this.f11609a[i];
            i2++;
            i++;
        }
        return i3;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.c;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i2 < 0 || i > i2 || i2 > this.c) {
            throw new IndexOutOfBoundsException();
        }
        w93 w93 = new w93();
        w93.f11609a = this.f11609a;
        w93.b = this.b + i;
        w93.c = i2 - i;
        return w93;
    }

    @Override // java.lang.CharSequence, java.lang.Object
    public final String toString() {
        return new String(this.f11609a, this.b, this.c);
    }

    public w93(String str) {
        this.f11609a = str.toCharArray();
        this.c = str.length();
    }
}
