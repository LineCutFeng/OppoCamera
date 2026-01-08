package com.oplus.aiunit.vision;

import android.renderscript.BaseObj;
import android.renderscript.RenderScript;
import com.oplus.channel.client.data.Action;

/* compiled from: BitmapSharpEffectProcessor.java */
/* loaded from: classes8.dex */
public final class n52 implements o4a {
    public static final String d;

    /* renamed from: a  reason: collision with root package name */
    public RenderScript f7438a;
    public static final boolean b = fo7.h("gallery.image.sharpen.on", false);
    public static final int c = fo7.j("gallery.image.sharpen.limit.size", ogj.c);
    public static final float[] e = {-0.069f, -0.0474f, -0.0285f, -0.0474f, -0.069f, -0.0474f, 0.042f, 0.1026f, 0.042f, -0.0474f, -0.0285f, 0.1026f, 0.1884f, 0.1026f, -0.0285f, -0.0474f, 0.042f, 0.1026f, 0.042f, -0.0474f, -0.069f, -0.0474f, -0.0285f, -0.0474f, -0.069f};

    static {
        float f;
        int i = 0;
        String f2 = fo7.f("gallery.image.sharpen.factor", "1.0");
        d = f2;
        try {
            f = Float.valueOf(f2).floatValue();
        } catch (Exception e2) {
            kg8.n("BitmapSharpEffectProcessor", "MATRIX_FACTOR error: " + e2.getMessage());
            f = 1.0f;
        }
        while (true) {
            float[] fArr = e;
            if (i < fArr.length) {
                fArr[i] = fArr[i] * f;
                i++;
            } else {
                int length = fArr.length / 2;
                fArr[length] = fArr[length] + 1.0f;
                return;
            }
        }
    }

    public static void b(BaseObj baseObj) {
        if (baseObj != null) {
            try {
                baseObj.destroy();
            } catch (Exception e2) {
                kg8.K("BitmapSharpEffectProcessor", "unable destroy BaseObj", e2);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a5  */
    @Override // com.oplus.aiunit.vision.o4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap a(android.graphics.Bitmap r6, com.oplus.aiunit.vision.w42.b r7, int r8, int r9) {
        /*
            r5 = this;
            android.renderscript.RenderScript r5 = r5.f7438a
            boolean r0 = r6.isRecycled()
            r1 = 0
            java.lang.String r2 = "BitmapSharpEffectProcessor"
            if (r0 != 0) goto L_0x00c4
            if (r5 != 0) goto L_0x000f
            goto L_0x00c4
        L_0x000f:
            int r0 = com.oplus.aiunit.vision.n52.c
            if (r8 <= r0) goto L_0x00a9
            if (r9 > r0) goto L_0x0017
            goto L_0x00a9
        L_0x0017:
            if (r7 != 0) goto L_0x001b
            r8 = r1
            goto L_0x002b
        L_0x001b:
            int r8 = r6.getWidth()
            int r9 = r6.getHeight()
            android.graphics.Bitmap$Config r0 = r6.getConfig()
            android.graphics.Bitmap r8 = r7.c(r8, r9, r0)
        L_0x002b:
            if (r8 != 0) goto L_0x003d
            int r8 = r6.getWidth()
            int r9 = r6.getHeight()
            android.graphics.Bitmap$Config r0 = r6.getConfig()
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r8, r9, r0)
        L_0x003d:
            if (r8 == 0) goto L_0x00a3
            r9 = 0
            r8.eraseColor(r9)
            android.renderscript.Allocation r0 = android.renderscript.Allocation.createFromBitmap(r5, r6)     // Catch: Exception -> 0x0084, all -> 0x0080
            android.renderscript.Allocation r3 = android.renderscript.Allocation.createFromBitmap(r5, r8)     // Catch: Exception -> 0x007d, all -> 0x0078
            android.renderscript.Element r4 = android.renderscript.Element.U8_4(r5)     // Catch: Exception -> 0x0076, all -> 0x0074
            android.renderscript.ScriptIntrinsicConvolve5x5 r5 = android.renderscript.ScriptIntrinsicConvolve5x5.create(r5, r4)     // Catch: Exception -> 0x0076, all -> 0x0074
            r5.setInput(r0)     // Catch: Exception -> 0x0071, all -> 0x006e
            float[] r1 = com.oplus.aiunit.vision.n52.e     // Catch: Exception -> 0x0071, all -> 0x006e
            r5.setCoefficients(r1)     // Catch: Exception -> 0x0071, all -> 0x006e
            r5.forEach(r3)     // Catch: Exception -> 0x0071, all -> 0x006e
            r6.eraseColor(r9)     // Catch: Exception -> 0x0071, all -> 0x006e
            r3.copyTo(r6)     // Catch: Exception -> 0x0071, all -> 0x006e
            b(r0)
            b(r3)
            b(r5)
            goto L_0x00a3
        L_0x006e:
            r6 = move-exception
            r1 = r5
            goto L_0x007a
        L_0x0071:
            r9 = move-exception
            r1 = r5
            goto L_0x0087
        L_0x0074:
            r6 = move-exception
            goto L_0x007a
        L_0x0076:
            r9 = move-exception
            goto L_0x0087
        L_0x0078:
            r6 = move-exception
            r3 = r1
        L_0x007a:
            r5 = r1
            r1 = r0
            goto L_0x0099
        L_0x007d:
            r9 = move-exception
            r3 = r1
            goto L_0x0087
        L_0x0080:
            r6 = move-exception
            r5 = r1
            r3 = r5
            goto L_0x0099
        L_0x0084:
            r9 = move-exception
            r0 = r1
            r3 = r0
        L_0x0087:
            java.lang.String r5 = "convolveBitmap errMsg:"
            com.oplus.aiunit.vision.kg8.o(r2, r5, r9)     // Catch: all -> 0x0096
            b(r0)
            b(r3)
            b(r1)
            goto L_0x00a3
        L_0x0096:
            r5 = move-exception
            r6 = r5
            goto L_0x007a
        L_0x0099:
            b(r1)
            b(r3)
            b(r5)
            throw r6
        L_0x00a3:
            if (r7 == 0) goto L_0x00a8
            r7.e(r8)
        L_0x00a8:
            return r6
        L_0x00a9:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "processBitmap rejected, imageWidth: "
            r5.<init>(r7)
            r5.append(r8)
            java.lang.String r7 = ", imageHeight: "
            r5.append(r7)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            com.oplus.aiunit.vision.kg8.A(r2, r5)
            return r6
        L_0x00c4:
            java.lang.String r5 = "processBitmap params error!"
            com.oplus.aiunit.vision.kg8.o(r2, r5, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n52.a(android.graphics.Bitmap, com.oplus.aiunit.vision.w42$b, int, int):android.graphics.Bitmap");
    }

    @Override // com.oplus.aiunit.vision.o4a
    public final void destroy() {
        kg8.d("BitmapSharpEffectProcessor", Action.LIFE_CIRCLE_VALUE_DESTROY);
        RenderScript renderScript = this.f7438a;
        if (renderScript != null) {
            renderScript.destroy();
            this.f7438a = null;
        }
    }
}
