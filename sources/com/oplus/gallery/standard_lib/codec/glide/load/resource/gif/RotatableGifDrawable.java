package com.oplus.gallery.standard_lib.codec.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.Size;
import com.oplus.aiunit.vision.d2c;
import com.oplus.aiunit.vision.i5j;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.v6l;
import com.oplus.aiunit.vision.ym4;
import com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RotatableGifDrawable.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/glide/load/resource/gif/RotatableGifDrawable;", "Lcom/oplus/gallery/standard_lib/codec/glide/load/resource/gif/GifDrawable;", com.baidu.mapauto.auth.net.a.b, "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RotatableGifDrawable extends GifDrawable {
    public int l;
    public final Paint n;
    public final Lazy m = LazyKt.lazy(new b(this));
    public final Lazy o = LazyKt.lazy(new i5j(this));

    /* compiled from: RotatableGifDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f15526a;
        public final float b;
        public final float c;
        public final float d;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f15526a, aVar.f15526a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.d) + ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f15526a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TransformData(rotation=");
            sb.append(this.f15526a);
            sb.append(", scale=");
            sb.append(this.b);
            sb.append(", translateX=");
            sb.append(this.c);
            sb.append(", translateY=");
            return tue.b(sb, this.d, ')');
        }

        public a(float f, float f2, float f3, float f4) {
            this.f15526a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        public /* synthetic */ a(int i) {
            this(0.0f, 1.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RotatableGifDrawable(Context context, v6l v6l, d2c d2c, int i, Bitmap bitmap) {
        super(new GifDrawable.a(new a(d2c, v6l, bitmap)));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(v6l, "gifDecoder");
        Intrinsics.checkNotNullParameter(d2c, "bitmapPool");
        Intrinsics.checkNotNullParameter(bitmap, "firstFrame");
        this.l = i;
        Paint paint = new Paint(2);
        paint.setAntiAlias(true);
        this.n = paint;
    }

    public final Size c() {
        return (Size) this.m.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0084, code lost:
        if (r1 != 270) goto L_0x0091;
     */
    @Override // com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable, android.graphics.drawable.Drawable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void draw(android.graphics.Canvas r11) {
        /*
            r10 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = r10.d
            if (r0 == 0) goto L_0x000a
            return
        L_0x000a:
            com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable$a r0 = r10.f15524a
            java.lang.String r1 = "null cannot be cast to non-null type com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable.GifState"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.a r0 = r0.f15525a
            com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.a$a r1 = r0.g
            if (r1 == 0) goto L_0x001a
            android.graphics.Bitmap r0 = r1.h
            goto L_0x001c
        L_0x001a:
            android.graphics.Bitmap r0 = r0.i
        L_0x001c:
            java.lang.String r1 = "getCurrentFrame(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = r10.l
            int r2 = r1 + 90
            r3 = 180(0xb4, float:2.52E-43)
            int r2 = r2 % r3
            r4 = 0
            if (r2 != 0) goto L_0x002d
            r2 = 1
            goto L_0x002e
        L_0x002d:
            r2 = r4
        L_0x002e:
            android.util.Size r5 = new android.util.Size
            int r6 = r0.getWidth()
            int r7 = r0.getHeight()
            r5.<init>(r6, r7)
            android.graphics.Rect r6 = r10.getBounds()
            java.lang.String r7 = "getBounds(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            int r7 = r5.getWidth()
            if (r7 <= 0) goto L_0x009c
            int r7 = r5.getHeight()
            if (r7 > 0) goto L_0x0051
            goto L_0x009c
        L_0x0051:
            int r4 = r6.right
            int r6 = r6.bottom
            if (r2 == 0) goto L_0x005c
            int r7 = r5.getHeight()
            goto L_0x0060
        L_0x005c:
            int r7 = r5.getWidth()
        L_0x0060:
            if (r2 == 0) goto L_0x0067
            int r2 = r5.getWidth()
            goto L_0x006b
        L_0x0067:
            int r2 = r5.getHeight()
        L_0x006b:
            float r4 = (float) r4
            float r5 = (float) r7
            float r7 = r4 / r5
            float r6 = (float) r6
            float r2 = (float) r2
            float r8 = r6 / r2
            float r7 = java.lang.Math.max(r7, r8)
            r8 = 90
            r9 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 * r7
            if (r1 == r8) goto L_0x008e
            if (r1 == r3) goto L_0x0087
            float r4 = r4 - r5
            float r4 = r4 / r9
            r3 = 270(0x10e, float:3.78E-43)
            if (r1 == r3) goto L_0x008a
            goto L_0x0091
        L_0x0087:
            float r5 = r5 + r4
            float r4 = r5 / r9
        L_0x008a:
            float r2 = r2 * r7
            float r2 = r2 + r6
            float r2 = r2 / r9
            goto L_0x0095
        L_0x008e:
            float r5 = r5 + r4
            float r4 = r5 / r9
        L_0x0091:
            float r2 = com.oplus.aiunit.vision.mz4.a(r2, r7, r6, r9)
        L_0x0095:
            com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.RotatableGifDrawable$a r3 = new com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.RotatableGifDrawable$a
            float r1 = (float) r1
            r3.<init>(r1, r7, r4, r2)
            goto L_0x00a1
        L_0x009c:
            com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.RotatableGifDrawable$a r3 = new com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.RotatableGifDrawable$a
            r3.<init>(r4)
        L_0x00a1:
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r1.reset()
            float r2 = r3.b
            r1.setScale(r2, r2)
            float r2 = r3.f15526a
            r1.postRotate(r2)
            float r2 = r3.c
            float r3 = r3.d
            r1.postTranslate(r2, r3)
            android.graphics.BitmapShader r2 = new android.graphics.BitmapShader
            android.graphics.Shader$TileMode r3 = android.graphics.Shader.TileMode.CLAMP
            r2.<init>(r0, r3, r3)
            r2.setLocalMatrix(r1)
            android.graphics.Paint r0 = r10.n
            r0.setShader(r2)
            kotlin.Lazy r10 = r10.o
            java.lang.Object r10 = r10.getValue()
            android.graphics.RectF r10 = (android.graphics.RectF) r10
            r11.drawRect(r10, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.RotatableGifDrawable.draw(android.graphics.Canvas):void");
    }

    @Override // com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        boolean z;
        if ((this.l + 90) % 180 == 0) {
            z = true;
        } else {
            z = false;
        }
        Size c = c();
        if (z) {
            return c.getWidth();
        }
        return c.getHeight();
    }

    @Override // com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        boolean z;
        if ((this.l + 90) % 180 == 0) {
            z = true;
        } else {
            z = false;
        }
        Size c = c();
        if (z) {
            return c.getHeight();
        }
        return c.getWidth();
    }

    @Override // com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Paint paint = this.n;
        if (i != paint.getAlpha()) {
            paint.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        ((RectF) this.o.getValue()).set(getBounds());
        invalidateSelf();
    }

    @Override // com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.n;
        if (!Intrinsics.areEqual(paint.getColorFilter(), colorFilter)) {
            paint.setColorFilter(colorFilter);
            invalidateSelf();
        }
    }
}
