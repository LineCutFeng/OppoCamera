package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.Stack;

/* compiled from: TextureStack.java */
/* loaded from: classes10.dex */
public final class pzl implements eia<Bitmap, g4j> {
    public final ex7 b;
    public final boolean c;

    /* renamed from: a  reason: collision with root package name */
    public final Stack<dzl> f8759a = new Stack<>();
    public int d = -1;

    public pzl(Context context, String str, boolean z) {
        this.b = new ex7(context, str, "texture_");
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized boolean b() {
        boolean z;
        if (this.d > 0) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.eia
    public final g4j c(int i) {
        synchronized (this) {
            if (this.f8759a.size() > i && i >= 0) {
                return h(this.f8759a.get(i));
            }
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized void clear() {
        this.b.a();
        Iterator<dzl> it = this.f8759a.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f8759a.clear();
    }

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized boolean d() {
        boolean z;
        z = true;
        if (this.d >= this.f8759a.size() - 1) {
            z = false;
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized int f() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final Object g(int i, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        kg8.K("TextureStack", "[fix] TextureStack unsupport fix", null);
        return null;
    }

    public final g4j h(dzl dzl) {
        if (dzl == null) {
            kg8.K("TextureStack", "buildResultState, entry is null! mPtr = " + this.d + ", size = " + this.f8759a.size(), null);
            return null;
        }
        g4j g4j = new g4j(dzl.hashCode());
        i(dzl, g4j);
        g4j.f = dzl.b;
        return g4j;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0020 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [long] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(com.oplus.aiunit.vision.dzl r10, com.oplus.aiunit.vision.g4j r11) {
        /*
            r9 = this;
            r0 = 0
            java.lang.String r1 = "TextureStack"
            if (r10 == 0) goto L_0x0086
            if (r11 != 0) goto L_0x0009
            goto L_0x0086
        L_0x0009:
            int r2 = r10.e
            r11.d = r2
            int r2 = r10.f
            r11.e = r2
            java.lang.String r2 = "loadBitmap, time: "
            java.lang.String r3 = "loadBitmap, : "
            java.lang.String r4 = r10.f3489a
            r5 = 1
            r11.b = r5
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L_0x0085
            long r5 = java.lang.System.currentTimeMillis()
            boolean r9 = r9.c     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            if (r9 != 0) goto L_0x002d
            android.graphics.Bitmap r9 = android.graphics.BitmapFactory.decodeFile(r4)     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            goto L_0x003e
        L_0x002d:
            int r9 = r11.d     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            int r7 = r11.e     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r9, r7, r8)     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            boolean r4 = com.oplus.decoder.Image.readBitmapFromStream(r9, r4)     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            if (r4 != 0) goto L_0x003e
            r9 = r0
        L_0x003e:
            if (r9 == 0) goto L_0x005c
            android.graphics.Bitmap r9 = com.oplus.aiunit.vision.w85.l(r9)     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            android.graphics.ColorSpace r10 = r10.g     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            r9.setColorSpace(r10)     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            r10.<init>(r3)     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            android.graphics.ColorSpace r3 = r9.getColorSpace()     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            r10.append(r3)     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            java.lang.String r10 = r10.toString()     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            com.oplus.aiunit.vision.kg8.e(r1, r10, r0)     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
        L_0x005c:
            if (r9 == 0) goto L_0x0063
            r10 = 0
            r11.b = r10     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
            r11.c = r9     // Catch: IllegalArgumentException -> 0x006d, all -> 0x006b
        L_0x0063:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r2)
            com.oplus.aiunit.vision.kg8 r10 = com.oplus.aiunit.vision.kg8.f6299a
            goto L_0x0076
        L_0x006b:
            r9 = move-exception
            goto L_0x007a
        L_0x006d:
            r9 = move-exception
            com.oplus.aiunit.vision.kg8.M(r1, r9)     // Catch: all -> 0x006b
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r2)
        L_0x0076:
            com.oplus.aiunit.vision.xn.c(r5, r9, r1, r0)
            goto L_0x0085
        L_0x007a:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r2)
            com.oplus.aiunit.vision.kg8 r11 = com.oplus.aiunit.vision.kg8.f6299a
            com.oplus.aiunit.vision.xn.c(r5, r10, r1, r0)
            throw r9
        L_0x0085:
            return
        L_0x0086:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "loadResultState, entry is null or resultState is null ! mPtr = "
            r10.<init>(r11)
            int r11 = r9.d
            r10.append(r11)
            java.lang.String r11 = ", size = "
            r10.append(r11)
            java.util.Stack<com.oplus.aiunit.vision.dzl> r9 = r9.f8759a
            int r9 = r9.size()
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.oplus.aiunit.vision.kg8.K(r1, r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pzl.i(com.oplus.aiunit.vision.dzl, com.oplus.aiunit.vision.g4j):void");
    }

    /* renamed from: j */
    public final synchronized g4j peek() {
        int i;
        if (this.d >= this.f8759a.size()) {
            this.d = this.f8759a.size() - 1;
            kg8.I("TextureStack", "peek, Ptr is too high, it had happen somethings not expected!");
        }
        if (!this.f8759a.isEmpty() && (i = this.d) >= 0) {
            return h(this.f8759a.get(i));
        }
        kg8.I("TextureStack", "peek, mStack empty or mPtr < 0! mPtr = " + this.d);
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0043, code lost:
        r0 = new com.oplus.aiunit.vision.dzl();
        r0.f3489a = r4.b.d();
        r0.c.b = m(r6, r0);
        r0.b = r5;
        r6 = r4.f8759a.push(r0);
        r4.d = r4.f8759a.size() - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006c, code lost:
        if (r6 == null) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006e, code lost:
        r6.c.f = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0072, code lost:
        if (r6 == null) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0074, code lost:
        r2 = r6.c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0077, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.oplus.aiunit.vision.g4j k(int r5, @androidx.annotation.NonNull android.graphics.Bitmap r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.util.Stack<com.oplus.aiunit.vision.dzl> r0 = r4.f8759a     // Catch: all -> 0x0078
            int r0 = r0.size()     // Catch: all -> 0x0078
        L_0x0007:
            int r0 = r0 + -1
            int r1 = r4.d     // Catch: all -> 0x0078
            r2 = 0
            if (r1 >= r0) goto L_0x0043
            if (r0 < 0) goto L_0x0043
            java.util.Stack<com.oplus.aiunit.vision.dzl> r0 = r4.f8759a     // Catch: all -> 0x0078
            java.lang.Object r0 = r0.pop()     // Catch: all -> 0x0078
            com.oplus.aiunit.vision.dzl r0 = (com.oplus.aiunit.vision.dzl) r0     // Catch: all -> 0x0078
            if (r0 != 0) goto L_0x001c
            monitor-exit(r4)
            return r2
        L_0x001c:
            com.oplus.aiunit.vision.g4j r1 = r0.d     // Catch: all -> 0x0078
            r4.i(r0, r1)     // Catch: all -> 0x0078
            com.oplus.aiunit.vision.ex7 r1 = r4.b     // Catch: all -> 0x0078
            java.lang.String r1 = r1.c()     // Catch: all -> 0x0078
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch: all -> 0x0078
            if (r3 != 0) goto L_0x0035
            java.lang.String r0 = r0.f3489a     // Catch: all -> 0x0078
            boolean r0 = r1.equalsIgnoreCase(r0)     // Catch: all -> 0x0078
            if (r0 != 0) goto L_0x003c
        L_0x0035:
            java.lang.String r0 = "TextureStack"
            java.lang.String r1 = "pop, cache not match stack"
            com.oplus.aiunit.vision.kg8.e(r0, r1, r2)     // Catch: all -> 0x0078
        L_0x003c:
            java.util.Stack<com.oplus.aiunit.vision.dzl> r0 = r4.f8759a     // Catch: all -> 0x0078
            int r0 = r0.size()     // Catch: all -> 0x0078
            goto L_0x0007
        L_0x0043:
            com.oplus.aiunit.vision.dzl r0 = new com.oplus.aiunit.vision.dzl     // Catch: all -> 0x0078
            r0.<init>()     // Catch: all -> 0x0078
            com.oplus.aiunit.vision.ex7 r1 = r4.b     // Catch: all -> 0x0078
            java.lang.String r1 = r1.d()     // Catch: all -> 0x0078
            r0.f3489a = r1     // Catch: all -> 0x0078
            com.oplus.aiunit.vision.g4j r1 = r0.c     // Catch: all -> 0x0078
            int r6 = r4.m(r6, r0)     // Catch: all -> 0x0078
            r1.b = r6     // Catch: all -> 0x0078
            r0.b = r5     // Catch: all -> 0x0078
            java.util.Stack<com.oplus.aiunit.vision.dzl> r6 = r4.f8759a     // Catch: all -> 0x0078
            java.lang.Object r6 = r6.push(r0)     // Catch: all -> 0x0078
            com.oplus.aiunit.vision.dzl r6 = (com.oplus.aiunit.vision.dzl) r6     // Catch: all -> 0x0078
            java.util.Stack<com.oplus.aiunit.vision.dzl> r0 = r4.f8759a     // Catch: all -> 0x0078
            int r0 = r0.size()     // Catch: all -> 0x0078
            int r0 = r0 + -1
            r4.d = r0     // Catch: all -> 0x0078
            if (r6 == 0) goto L_0x0072
            com.oplus.aiunit.vision.g4j r0 = r6.c     // Catch: all -> 0x0078
            r0.f = r5     // Catch: all -> 0x0078
        L_0x0072:
            if (r6 == 0) goto L_0x0076
            com.oplus.aiunit.vision.g4j r2 = r6.c     // Catch: all -> 0x0078
        L_0x0076:
            monitor-exit(r4)
            return r2
        L_0x0078:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pzl.k(int, android.graphics.Bitmap):com.oplus.aiunit.vision.g4j");
    }

    /* renamed from: l */
    public final synchronized g4j e() {
        if (this.f8759a.isEmpty()) {
            return null;
        }
        int i = this.d + 1;
        this.d = i;
        if (i >= this.f8759a.size()) {
            this.d = this.f8759a.size() - 1;
            return null;
        }
        return h(this.f8759a.get(this.d));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0021 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.oplus.aiunit.vision.tt7] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [long] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004b, code lost:
        if (com.oplus.decoder.Image.saveBitmapAsStream(r7, r8.f3489a) != false) goto L_0x004d;
     */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int m(@androidx.annotation.NonNull android.graphics.Bitmap r7, com.oplus.aiunit.vision.dzl r8) {
        /*
            r6 = this;
            java.lang.String r0 = "saveBitmap, time: "
            java.lang.String r1 = "TextureStack"
            java.lang.String r2 = r8.f3489a
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            r3 = 1
            if (r2 == 0) goto L_0x000e
            return r3
        L_0x000e:
            com.oplus.aiunit.vision.ex7 r2 = r6.b
            r2.getClass()
            com.oplus.aiunit.vision.tt7 r4 = new com.oplus.aiunit.vision.tt7
            java.lang.String r2 = r2.f3881a
            r4.<init>(r2)
            boolean r2 = com.oplus.aiunit.vision.pv7.r(r4)
            if (r2 != 0) goto L_0x0021
            return r3
        L_0x0021:
            long r4 = java.lang.System.currentTimeMillis()
            android.graphics.ColorSpace r2 = r7.getColorSpace()
            r8.g = r2
            r2 = 0
            boolean r6 = r6.c     // Catch: Exception -> 0x0059, all -> 0x0057
            if (r6 != 0) goto L_0x0039
            java.lang.String r6 = r8.f3489a     // Catch: Exception -> 0x0059, all -> 0x0057
            boolean r6 = com.oplus.decoder.Image.saveBitmapAsBmp(r7, r6)     // Catch: Exception -> 0x0059, all -> 0x0057
            if (r6 == 0) goto L_0x004f
            goto L_0x004d
        L_0x0039:
            int r6 = r7.getWidth()     // Catch: Exception -> 0x0059, all -> 0x0057
            r8.e = r6     // Catch: Exception -> 0x0059, all -> 0x0057
            int r6 = r7.getHeight()     // Catch: Exception -> 0x0059, all -> 0x0057
            r8.f = r6     // Catch: Exception -> 0x0059, all -> 0x0057
            java.lang.String r6 = r8.f3489a     // Catch: Exception -> 0x0059, all -> 0x0057
            boolean r6 = com.oplus.decoder.Image.saveBitmapAsStream(r7, r6)     // Catch: Exception -> 0x0059, all -> 0x0057
            if (r6 == 0) goto L_0x004f
        L_0x004d:
            r6 = 0
            r3 = r6
        L_0x004f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
            com.oplus.aiunit.vision.kg8 r7 = com.oplus.aiunit.vision.kg8.f6299a
            goto L_0x0062
        L_0x0057:
            r6 = move-exception
            goto L_0x0066
        L_0x0059:
            r6 = move-exception
            com.oplus.aiunit.vision.kg8.M(r1, r6)     // Catch: all -> 0x0057
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
        L_0x0062:
            com.oplus.aiunit.vision.xn.c(r4, r6, r1, r2)
            return r3
        L_0x0066:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            com.oplus.aiunit.vision.kg8 r8 = com.oplus.aiunit.vision.kg8.f6299a
            com.oplus.aiunit.vision.xn.c(r4, r7, r1, r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pzl.m(android.graphics.Bitmap, com.oplus.aiunit.vision.dzl):int");
    }

    /* renamed from: n */
    public final synchronized g4j a() {
        if (this.f8759a.isEmpty()) {
            return null;
        }
        int i = this.d;
        if (i < 0) {
            this.d = -1;
            return null;
        } else if (i == 0) {
            return null;
        } else {
            int i2 = i - 1;
            this.d = i2;
            return h(this.f8759a.get(i2));
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.eia
    public final g4j push(Bitmap bitmap) {
        return k(-1, bitmap);
    }
}
