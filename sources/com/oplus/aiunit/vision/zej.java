package com.oplus.aiunit.vision;

import com.coe.expr.internal.TokenType;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Scanner.kt */
/* loaded from: classes5.dex */
public final class zej {

    /* renamed from: a  reason: collision with root package name */
    public final String f12966a;
    public final MathContext b;
    public final ArrayList c = new ArrayList();
    public int d;
    public int e;

    public zej(String str, MathContext mathContext) {
        Intrinsics.checkNotNullParameter(str, "source");
        Intrinsics.checkNotNullParameter(mathContext, "mathContext");
        this.f12966a = str;
        this.b = mathContext;
    }

    public static boolean c(char c) {
        boolean z;
        boolean z2;
        if ('a' > c || c >= '{') {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        if ('A' > c || c >= '[') {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 || c == '_') {
            return true;
        }
        return false;
    }

    public static boolean d(char c) {
        boolean z;
        if (c == '.') {
            return true;
        }
        if ('0' > c || c >= ':') {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002d, code lost:
        if (r9 == '-') goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003c, code lost:
        if (r8 == 'E') goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0042, code lost:
        if (d(r9) != false) goto L_0x0044;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(char r7, char r8, char r9) {
        /*
            boolean r0 = d(r7)
            r1 = 1
            if (r0 != 0) goto L_0x004b
            r0 = 46
            r2 = 0
            if (r7 != r0) goto L_0x000d
            goto L_0x0044
        L_0x000d:
            r0 = 69
            r3 = 101(0x65, float:1.42E-43)
            if (r7 != r3) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            if (r7 != r0) goto L_0x0018
        L_0x0016:
            r4 = r1
            goto L_0x0019
        L_0x0018:
            r4 = r2
        L_0x0019:
            r5 = 45
            r6 = 43
            if (r4 == 0) goto L_0x0030
            boolean r7 = d(r8)
            if (r7 == 0) goto L_0x0046
            boolean r7 = d(r9)
            if (r7 != 0) goto L_0x0044
            if (r9 == r6) goto L_0x0044
            if (r9 != r5) goto L_0x0046
            goto L_0x0044
        L_0x0030:
            if (r7 != r6) goto L_0x0033
            goto L_0x0035
        L_0x0033:
            if (r7 != r5) goto L_0x0037
        L_0x0035:
            r7 = r1
            goto L_0x0038
        L_0x0037:
            r7 = r2
        L_0x0038:
            if (r7 == 0) goto L_0x0046
            if (r8 == r3) goto L_0x003e
            if (r8 != r0) goto L_0x0046
        L_0x003e:
            boolean r7 = d(r9)
            if (r7 == 0) goto L_0x0046
        L_0x0044:
            r7 = r1
            goto L_0x0047
        L_0x0046:
            r7 = r2
        L_0x0047:
            if (r7 == 0) goto L_0x004a
            goto L_0x004b
        L_0x004a:
            r1 = r2
        L_0x004b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zej.e(char, char, char):boolean");
    }

    public final void a(TokenType tokenType, BigDecimal bigDecimal) {
        String substring = this.f12966a.substring(this.d, this.e);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        this.c.add(new pim(tokenType, substring, bigDecimal));
    }

    public final char b() {
        int i = this.e;
        this.e = i + 1;
        return this.f12966a.charAt(i);
    }

    public final boolean f(char c) {
        boolean z;
        int i = this.e;
        String str = this.f12966a;
        if (i >= str.length()) {
            z = true;
        } else {
            z = false;
        }
        if (z || str.charAt(this.e) != c) {
            return false;
        }
        this.e++;
        return true;
    }

    public final char g() {
        boolean z;
        int i = this.e;
        String str = this.f12966a;
        if (i >= str.length()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 0;
        }
        return str.charAt(this.e);
    }
}
