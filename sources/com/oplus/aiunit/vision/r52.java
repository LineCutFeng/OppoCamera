package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.oplus.aiunit.vision.ioa;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BitmapTexture.kt */
@SourceDebugExtension({"SMAP\nBitmapTexture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapTexture.kt\ncom/oplus/gallery/foundation/opengl2/texture/BitmapTexture\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,70:1\n1#2:71\n46#3,3:72\n*S KotlinDebug\n*F\n+ 1 BitmapTexture.kt\ncom/oplus/gallery/foundation/opengl2/texture/BitmapTexture\n*L\n48#1:72,3\n*E\n"})
/* loaded from: classes9.dex */
public final class r52 extends wyl {
    public final boolean p;
    public final String q;
    public Bitmap r;

    public /* synthetic */ r52(Bitmap bitmap) {
        this(bitmap, false);
    }

    @Override // com.oplus.aiunit.vision.wyl
    public final void d(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        map.put("canRecycle", Boolean.valueOf(this.p));
    }

    @Override // com.oplus.aiunit.vision.gna
    public final String getTag() {
        return this.q;
    }

    @Override // com.oplus.aiunit.vision.wyl, com.oplus.aiunit.vision.ioa
    public final void load() {
        if (!this.n) {
            Bitmap bitmap = this.r;
            if (bitmap == null || !(!bitmap.isRecycled())) {
                bitmap = null;
            }
            if (bitmap == null) {
                kg8.K("BitmapTexture", "getOrLog: [load] bitmap is null.", null);
                bitmap = null;
            }
            if (bitmap != null) {
                this.e.getValue().load();
                int i = this.h;
                int i2 = this.k;
                int i3 = this.j;
                TexConfig texConfig = this.i;
                GLES20.glTexSubImage2D(i, 0, 0, 0, i2, i3, ioa.a.a(ioa.a.b(texConfig)), ioa.a.c(texConfig), a42.s(bitmap));
                GlUtil.a();
                GLES20.glFlush();
                this.n = true;
                if (this.p) {
                    bitmap.recycle();
                    this.r = null;
                }
            }
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r52(android.graphics.Bitmap r10, boolean r11) {
        /*
            r9 = this;
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.oplus.aiunit.vision.ovl r0 = new com.oplus.aiunit.vision.ovl
            int r2 = r10.getWidth()
            int r3 = r10.getHeight()
            r4 = 0
            android.graphics.Bitmap$Config r1 = com.oplus.aiunit.vision.a42.f(r10)
            com.oplus.gallery.foundation.opengl2.texture.TexConfig r5 = com.oplus.aiunit.vision.gzl.b(r1)
            r6 = 0
            r7 = 48
            r8 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            android.graphics.ColorSpace r1 = r10.getColorSpace()
            if (r1 != 0) goto L_0x0031
            android.graphics.ColorSpace$Named r1 = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r1 = android.graphics.ColorSpace.get(r1)
        L_0x0031:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r2 = 0
            r3 = 12
            r9.<init>(r0, r1, r2, r3)
            r9.p = r11
            java.lang.String r11 = "BitmapTexture"
            r9.q = r11
            r9.r = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r52.<init>(android.graphics.Bitmap, boolean):void");
    }
}
