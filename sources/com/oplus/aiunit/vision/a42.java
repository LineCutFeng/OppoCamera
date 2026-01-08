package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.Size;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BitmapExt.kt */
@SourceDebugExtension({"SMAP\nBitmapExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapExt.kt\ncom/oplus/gallery/foundation/util/ext/BitmapExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,742:1\n1#2:743\n12524#3,2:744\n*S KotlinDebug\n*F\n+ 1 BitmapExt.kt\ncom/oplus/gallery/foundation/util/ext/BitmapExtKt\n*L\n629#1:744,2\n*E\n"})
/* loaded from: classes9.dex */
public final class a42 {

    /* compiled from: BitmapExt.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $this_copyRChannelToAlpha8;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(0);
            this.$this_copyRChannelToAlpha8 = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "copyRChannelToAlpha8. invalid bitmap. isRecycled=" + this.$this_copyRChannelToAlpha8.isRecycled() + ", bitmap=" + a42.v(this.$this_copyRChannelToAlpha8);
        }
    }

    @TargetApi(34)
    public static final boolean a(Gainmap gainmap) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(gainmap, "<this>");
        if (!tgc.c(gainmap.getMinDisplayRatioForHdrTransition(), 1.0f, 0.001f) || gainmap.getDisplayRatioForFullHdr() < 1.0f) {
            return false;
        }
        float[] ratioMax = gainmap.getRatioMax();
        Intrinsics.checkNotNullExpressionValue(ratioMax, "getRatioMax(...)");
        int length = ratioMax.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (ratioMax[i] < 1.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            return false;
        }
        return true;
    }

    public static final void b(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (h01.c() && !bitmap.isRecycled()) {
            bitmap.setGainmap(null);
        }
    }

    @RequiresApi(34)
    public static final Gainmap c(Bitmap bitmap, Gainmap gainmap) {
        Intrinsics.checkNotNullParameter(gainmap, "<this>");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Gainmap gainmap2 = new Gainmap(bitmap);
        float[] ratioMin = gainmap.getRatioMin();
        Intrinsics.checkNotNullExpressionValue(ratioMin, "getRatioMin(...)");
        x(ratioMin, new Function3<Float, Float, Float, Unit>(gainmap2) { // from class: com.oplus.aiunit.vision.v32
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setRatioMin(f, f2, f3);
            }
        });
        float[] ratioMax = gainmap.getRatioMax();
        Intrinsics.checkNotNullExpressionValue(ratioMax, "getRatioMax(...)");
        x(ratioMax, new Function3<Float, Float, Float, Unit>(gainmap2) { // from class: com.oplus.aiunit.vision.w32
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setRatioMax(f, f2, f3);
            }
        });
        float[] gamma = gainmap.getGamma();
        Intrinsics.checkNotNullExpressionValue(gamma, "getGamma(...)");
        x(gamma, new Function3<Float, Float, Float, Unit>(gainmap2) { // from class: com.oplus.aiunit.vision.x32
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setGamma(f, f2, f3);
            }
        });
        float[] epsilonSdr = gainmap.getEpsilonSdr();
        Intrinsics.checkNotNullExpressionValue(epsilonSdr, "getEpsilonSdr(...)");
        x(epsilonSdr, new Function3<Float, Float, Float, Unit>(gainmap2) { // from class: com.oplus.aiunit.vision.y32
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setEpsilonSdr(f, f2, f3);
            }
        });
        float[] epsilonHdr = gainmap.getEpsilonHdr();
        Intrinsics.checkNotNullExpressionValue(epsilonHdr, "getEpsilonHdr(...)");
        x(epsilonHdr, new Function3<Float, Float, Float, Unit>(gainmap2) { // from class: com.oplus.aiunit.vision.z32
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setEpsilonHdr(f, f2, f3);
            }
        });
        gainmap2.setMinDisplayRatioForHdrTransition(gainmap.getMinDisplayRatioForHdrTransition());
        gainmap2.setDisplayRatioForFullHdr(gainmap.getDisplayRatioForFullHdr());
        com.oplus.gallery.addon.graphics.a.c(gainmap2, com.oplus.gallery.addon.graphics.a.b(gainmap));
        return gainmap2;
    }

    public static final Bitmap d(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (bitmap.getConfig() == Bitmap.Config.ALPHA_8) {
            return bitmap;
        }
        if (bitmap.isRecycled() || bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            kg8.H("BitmapExt", 3, new a(bitmap));
            return null;
        }
        int height = bitmap.getHeight() * bitmap.getWidth();
        int[] iArr = new int[height];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ALPHA_8);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        ByteBuffer allocate = ByteBuffer.allocate(bitmap.getHeight() * bitmap.getWidth());
        for (int i = 0; i < height; i++) {
            allocate.put((byte) ((iArr[i] >> 16) & 255));
        }
        allocate.rewind();
        createBitmap.copyPixelsFromBuffer(allocate);
        return createBitmap;
    }

    public static final void e(Bitmap bitmap, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        bitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
    }

    public static final Bitmap.Config f(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            return Bitmap.Config.ARGB_8888;
        }
        return config;
    }

    public static final Gainmap g(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (!bitmap.isRecycled() && h01.c()) {
            return bitmap.getGainmap();
        }
        return null;
    }

    @RequiresApi(34)
    public static final Gainmap h(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (bitmap.isRecycled()) {
            return null;
        }
        return bitmap.getGainmap();
    }

    public static final boolean i(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (!h01.c() || bitmap.isRecycled() || bitmap.getGainmap() == null) {
            return false;
        }
        return true;
    }

    public static final boolean j(Bitmap bitmap) {
        Gainmap gainmap;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (!h01.c() || bitmap.isRecycled() || (gainmap = bitmap.getGainmap()) == null || !a(gainmap)) {
            return false;
        }
        return true;
    }

    public static final boolean k(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return true;
        }
        return false;
    }

    public static final boolean l(Bitmap bitmap) {
        Gainmap gainmap;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (!h01.c() || bitmap.isRecycled() || (gainmap = bitmap.getGainmap()) == null) {
            return false;
        }
        float height = ((float) bitmap.getHeight()) * 0.4f;
        if (((float) gainmap.getGainmapContents().getWidth()) < ((float) bitmap.getWidth()) * 0.4f || ((float) gainmap.getGainmapContents().getHeight()) < height) {
            return true;
        }
        return false;
    }

    public static final boolean m(Bitmap bitmap) {
        Gainmap gainmap;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (!h01.c() || bitmap.isRecycled() || (gainmap = bitmap.getGainmap()) == null || (gainmap.getGainmapContents().getWidth() < bitmap.getWidth() && gainmap.getGainmapContents().getHeight() < bitmap.getHeight())) {
            return false;
        }
        return true;
    }

    public static final boolean n(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return true;
        }
        return false;
    }

    public static final int o(Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "<this>");
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 3;
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return 4;
        }
        if (config == Bitmap.Config.ARGB_8888) {
            return 5;
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return 6;
        }
        if (config == Bitmap.Config.HARDWARE) {
            return 7;
        }
        if (h01.c() && config == Bitmap.Config.RGBA_1010102) {
            return 8;
        }
        kg8.l("BitmapExt", 3, "[nativeInt] can't resolve this config:" + config + ", so return 0", null);
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x004e, code lost:
        if (r6 == null) goto L_0x0050;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.graphics.Bitmap p(android.graphics.Bitmap r5, android.graphics.Bitmap r6, int r7, int r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            float r0 = (float) r7
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r0 <= 0) goto L_0x000f
            r0 = r2
            goto L_0x0010
        L_0x000f:
            r0 = r3
        L_0x0010:
            if (r0 == 0) goto L_0x00ae
            float r0 = (float) r8
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L_0x0019
            r0 = r2
            goto L_0x001a
        L_0x0019:
            r0 = r3
        L_0x001a:
            if (r0 == 0) goto L_0x00a2
            int r0 = r5.getWidth()
            if (r0 != r7) goto L_0x0029
            int r0 = r5.getHeight()
            if (r0 != r8) goto L_0x0029
            return r5
        L_0x0029:
            r0 = 0
            if (r6 == 0) goto L_0x0050
            int r1 = r6.getWidth()
            if (r1 != r7) goto L_0x0049
            int r1 = r6.getHeight()
            if (r1 != r8) goto L_0x0049
            android.graphics.Bitmap$Config r1 = r6.getConfig()
            android.graphics.Bitmap$Config r4 = f(r5)
            if (r1 != r4) goto L_0x0049
            boolean r1 = r6.isMutable()
            if (r1 == 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r2 = r3
        L_0x004a:
            if (r2 == 0) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r6 = r0
        L_0x004e:
            if (r6 != 0) goto L_0x005d
        L_0x0050:
            android.graphics.Bitmap$Config r6 = f(r5)
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r7, r8, r6)
            java.lang.String r7 = "createBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
        L_0x005d:
            boolean r7 = r5.hasAlpha()
            r6.setHasAlpha(r7)
            android.graphics.Bitmap$Config r7 = r6.getConfig()
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.ALPHA_8
            if (r7 == r8) goto L_0x007b
            android.graphics.ColorSpace r7 = r5.getColorSpace()
            if (r7 != 0) goto L_0x0078
            android.graphics.ColorSpace$Named r7 = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r7 = android.graphics.ColorSpace.get(r7)
        L_0x0078:
            r6.setColorSpace(r7)
        L_0x007b:
            int r7 = r5.getDensity()
            r6.setDensity(r7)
            boolean r7 = r5.isPremultiplied()
            r6.setPremultiplied(r7)
            android.graphics.Rect r7 = new android.graphics.Rect
            int r8 = r5.getWidth()
            int r1 = r5.getHeight()
            r7.<init>(r3, r3, r8, r1)
            android.graphics.Canvas r8 = new android.graphics.Canvas
            r8.<init>(r6)
            r8.drawBitmap(r5, r7, r7, r0)
            r8.setBitmap(r0)
            return r6
        L_0x00a2:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "desireHeight must be > 0"
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L_0x00ae:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "desireWidth must be > 0"
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a42.p(android.graphics.Bitmap, android.graphics.Bitmap, int, int):android.graphics.Bitmap");
    }

    public static final Bitmap q(Bitmap bitmap, float f) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Bitmap bitmap2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (f > 0.0f) {
                z = true;
            } else {
                z = false;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!z) {
            throw new IllegalArgumentException("scaleFactor must be > 0".toString());
        } else if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            kg8.c("BitmapExt", 3, e42.INSTANCE);
            return null;
        } else {
            Matrix matrix = new Matrix();
            matrix.postScale(f, f);
            int width = (int) (((float) bitmap.getWidth()) * f);
            int height = (int) (((float) bitmap.getHeight()) * f);
            Bitmap.Config f2 = f(bitmap);
            boolean hasAlpha = bitmap.hasAlpha();
            ColorSpace colorSpace = bitmap.getColorSpace();
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, height, f2, hasAlpha, colorSpace);
            createBitmap.setDensity(bitmap.getDensity());
            createBitmap.setPremultiplied(bitmap.isPremultiplied());
            Intrinsics.checkNotNullExpressionValue(createBitmap, "apply(...)");
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            canvas.drawBitmap(bitmap, matrix, paint);
            canvas.setBitmap(null);
            bitmap.recycle();
            obj = Result.m99constructorimpl(createBitmap);
            Throwable r10 = Result.m102exceptionOrNullimpl(obj);
            if (r10 != null) {
                kg8.m("BitmapExt", 3, r10, f42.INSTANCE);
            }
            if (!Result.m105isFailureimpl(obj)) {
                bitmap2 = obj;
            }
            return bitmap2;
        }
    }

    public static final Size r(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        return new Size(bitmap.getWidth(), bitmap.getHeight());
    }

    public static final ByteBuffer s(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        ByteBuffer allocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(allocate);
        allocate.position(0);
        Intrinsics.checkNotNullExpressionValue(allocate, "also(...)");
        return allocate;
    }

    public static final byte[] t(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        byte[] array = s(bitmap).array();
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        return array;
    }

    public static BitmapShader u(Bitmap bitmap) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        Intrinsics.checkNotNullParameter(tileMode, "tileX");
        Intrinsics.checkNotNullParameter(tileMode, "tileY");
        if (bitmap == null) {
            return null;
        }
        if (bitmap.isRecycled()) {
            bitmap = null;
        }
        if (bitmap != null) {
            return new BitmapShader(bitmap, tileMode, tileMode);
        }
        return null;
    }

    public static final String v(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        return bitmap.hashCode() + "#[" + bitmap.getWidth() + 'x' + bitmap.getHeight() + "]#" + bitmap.getConfig() + "#Gain:" + i(bitmap) + "#Mutable:" + bitmap.isMutable();
    }

    @SuppressLint({"NewApi"})
    public static final void w(Bitmap bitmap, Bitmap bitmap2) {
        Gainmap h;
        Bitmap.Config config;
        Gainmap h2;
        Bitmap.Config config2;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Intrinsics.checkNotNullParameter(bitmap2, "targetBitmap");
        if (h01.c() && !k(bitmap) && !k(bitmap2) && (h = h(bitmap)) != null && (config = h.getGainmapContents().getConfig()) != null && config == Bitmap.Config.ALPHA_8 && (h2 = h(bitmap2)) != null && (config2 = h2.getGainmapContents().getConfig()) != null && config2 != config) {
            Bitmap gainmapContents = h2.getGainmapContents();
            Intrinsics.checkNotNullExpressionValue(gainmapContents, "getGainmapContents(...)");
            Bitmap gainmapContents2 = h.getGainmapContents();
            Intrinsics.checkNotNullExpressionValue(gainmapContents2, "getGainmapContents(...)");
            h2.setGainmapContents(gainmapContents2.copy(Bitmap.Config.ALPHA_8, gainmapContents.isMutable()));
            gainmapContents.recycle();
        }
    }

    public static final void x(float[] fArr, Function3<? super Float, ? super Float, ? super Float, Unit> function3) {
        if (fArr.length >= 3) {
            function3.invoke(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]));
        }
    }
}
