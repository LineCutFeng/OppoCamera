package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: AccessSqlSimplifier.kt */
/* loaded from: classes9.dex */
public final class is extends iw1 {
    public a e;
    public final ArrayList f = new ArrayList();

    /* compiled from: AccessSqlSimplifier.kt */
    /* loaded from: classes9.dex */
    public interface a {
    }

    public is(String str) {
        super(str);
    }

    @Override // com.oplus.aiunit.vision.iw1
    public final int a(int i) {
        this.f.clear();
        return super.a(0);
    }

    @Override // com.oplus.aiunit.vision.iw1
    public final boolean b(char c) {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ac, code lost:
        if (r9 != false) goto L_0x00ae;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00b5  */
    @Override // com.oplus.aiunit.vision.iw1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c(char r10, int r11) {
        /*
            r9 = this;
            java.lang.Character r0 = java.lang.Character.valueOf(r10)
            r1 = 34
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L_0x000b
            goto L_0x0013
        L_0x000b:
            char r4 = r0.charValue()
            if (r4 != r1) goto L_0x0013
            r4 = r3
            goto L_0x0014
        L_0x0013:
            r4 = r2
        L_0x0014:
            r5 = 39
            if (r4 != 0) goto L_0x0029
            if (r0 != 0) goto L_0x001b
            goto L_0x0023
        L_0x001b:
            char r0 = r0.charValue()
            if (r0 != r5) goto L_0x0023
            r0 = r3
            goto L_0x0024
        L_0x0023:
            r0 = r2
        L_0x0024:
            if (r0 == 0) goto L_0x0027
            goto L_0x0029
        L_0x0027:
            r0 = r2
            goto L_0x002a
        L_0x0029:
            r0 = r3
        L_0x002a:
            java.lang.StringBuilder r4 = r9.c
            if (r0 == 0) goto L_0x00b5
            r4.append(r10)
            com.oplus.aiunit.vision.gel r0 = new com.oplus.aiunit.vision.gel
            java.lang.Character r10 = java.lang.Character.valueOf(r10)
            if (r10 != 0) goto L_0x003a
            goto L_0x0042
        L_0x003a:
            char r10 = r10.charValue()
            if (r10 != r5) goto L_0x0042
            r10 = r3
            goto L_0x0043
        L_0x0042:
            r10 = r2
        L_0x0043:
            java.lang.String r6 = r9.f5652a
            r0.<init>(r6, r10)
            int r11 = r11 + 1
            int r11 = r0.a(r11)
            java.lang.StringBuilder r10 = r0.c
            java.lang.String r10 = r10.toString()
            java.lang.String r7 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r7)
            com.oplus.aiunit.vision.is$a r7 = r9.e
            r8 = 0
            if (r7 != 0) goto L_0x0065
            java.lang.String r7 = "onMakeSimpleValidator"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r7 = r8
        L_0x0065:
            com.oplus.aiunit.vision.lg2 r7 = (com.oplus.aiunit.vision.lg2) r7
            r7.getClass()
            boolean r7 = com.oplus.gallery.foundation.database.provider.GalleryProvider.b(r10)
            if (r7 == 0) goto L_0x0081
            kotlin.Lazy r10 = r0.d
            java.lang.Object r10 = r10.getValue()
            java.lang.String r10 = (java.lang.String) r10
            r4.append(r10)
            java.util.ArrayList r10 = r9.f
            r10.add(r0)
            goto L_0x0084
        L_0x0081:
            r4.append(r10)
        L_0x0084:
            int r9 = r9.b
            if (r11 >= r9) goto L_0x00b8
            if (r6 == 0) goto L_0x0092
            char r9 = r6.charAt(r11)
            java.lang.Character r8 = java.lang.Character.valueOf(r9)
        L_0x0092:
            if (r8 != 0) goto L_0x0095
            goto L_0x009d
        L_0x0095:
            char r9 = r8.charValue()
            if (r9 != r1) goto L_0x009d
            r9 = r3
            goto L_0x009e
        L_0x009d:
            r9 = r2
        L_0x009e:
            if (r9 != 0) goto L_0x00ae
            if (r8 != 0) goto L_0x00a3
            goto L_0x00ab
        L_0x00a3:
            char r9 = r8.charValue()
            if (r9 != r5) goto L_0x00ab
            r9 = r3
            goto L_0x00ac
        L_0x00ab:
            r9 = r2
        L_0x00ac:
            if (r9 == 0) goto L_0x00af
        L_0x00ae:
            r2 = r3
        L_0x00af:
            if (r2 == 0) goto L_0x00b8
            r4.append(r8)
            goto L_0x00b8
        L_0x00b5:
            r4.append(r10)
        L_0x00b8:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.is.c(char, int):int");
    }

    @Override // com.oplus.aiunit.vision.iw1
    public final String f(String str, String str2) {
        String d = d(str, str2);
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            d = ((iw1) it.next()).e(d);
        }
        return d;
    }
}
