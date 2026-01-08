package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Environment;
import android.util.Size;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.text.SimpleDateFormat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GifSynthesisUtils.kt */
@SourceDebugExtension({"SMAP\nGifSynthesisUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisUtils.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/common/GifSynthesisUtils\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,221:1\n294#2,3:222\n344#2,3:225\n257#2,6:228\n*S KotlinDebug\n*F\n+ 1 GifSynthesisUtils.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/common/GifSynthesisUtils\n*L\n173#1:222,3\n194#1:225,3\n205#1:228,6\n*E\n"})
/* loaded from: classes10.dex */
public final class g59 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f4426a = LazyKt.lazy(b.INSTANCE);
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: GifSynthesisUtils.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "'GIF'_yyyyMMdd_HHmmss'.gif'";
        }
    }

    /* compiled from: GifSynthesisUtils.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath() + "/GIF";
        }
    }

    /* compiled from: GifSynthesisUtils.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getGifSynthesisFilePathString directory is not exist, and create failed.";
        }
    }

    /* compiled from: GifSynthesisUtils.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ RectF $srcVisibleRectInViewPort;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(RectF rectF, Bitmap bitmap) {
            super(0);
            this.$srcVisibleRectInViewPort = rectF;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[singleBitmapGifSynthesisDispose] srcVisibleRectInViewPort.isEmpty==" + this.$srcVisibleRectInViewPort + " bitmap=" + this.$bitmap;
        }
    }

    /* compiled from: GifSynthesisUtils.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $clipViewPortRectF;
        final /* synthetic */ RectF $dstRect;
        final /* synthetic */ Size $size;
        final /* synthetic */ RectF $srcVisibleRectInViewPort;
        final /* synthetic */ RectF $targetRect;
        final /* synthetic */ RectF $viewPortRectF;
        final /* synthetic */ Rect $visibleRectInBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(RectF rectF, RectF rectF2, Size size, RectF rectF3, Rect rect, RectF rectF4, RectF rectF5) {
            super(0);
            this.$viewPortRectF = rectF;
            this.$clipViewPortRectF = rectF2;
            this.$size = size;
            this.$srcVisibleRectInViewPort = rectF3;
            this.$visibleRectInBitmap = rect;
            this.$dstRect = rectF4;
            this.$targetRect = rectF5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[singleBitmapGifSynthesisDispose] viewPortRectF=" + this.$viewPortRectF + " clipViewPortRectF=" + this.$clipViewPortRectF + " size=" + this.$size + " \nsrcVisibleRectInViewPort=" + this.$srcVisibleRectInViewPort + " visibleRectInBitmap=" + this.$visibleRectInBitmap + " \ndstRect=" + this.$dstRect + " targetRect=" + this.$targetRect;
        }
    }

    @JvmStatic
    @SuppressLint({"SimpleDateFormat"})
    public static final String a() {
        tt7 tt7 = new tt7((String) f4426a.getValue());
        if (!pv7.r(tt7)) {
            kg8.u("GifSynthesisUtils", null, c.INSTANCE, 2);
            return null;
        }
        return new tt7(tt7.b, new SimpleDateFormat((String) b.getValue()).format(Long.valueOf(System.currentTimeMillis()))).o();
    }

    @JvmStatic
    public static final Bitmap b(Bitmap bitmap, RectF rectF, RectF rectF2, Size size) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rectF, "viewPortRectF");
        Intrinsics.checkNotNullParameter(rectF2, "clipViewPortRectF");
        Intrinsics.checkNotNullParameter(size, "size");
        RectF d2 = xzb.d(((float) bitmap.getWidth()) / ((float) bitmap.getHeight()), rectF);
        RectF rectF3 = new RectF(d2);
        rectF3.intersect(rectF2);
        if (rectF3.isEmpty()) {
            kg8.u("GifSynthesisUtils", null, new d(rectF3, bitmap), 2);
            return null;
        }
        float width = rectF3.width();
        float height = rectF3.height();
        float width2 = width / d2.width();
        float height2 = height / d2.height();
        float width3 = (((float) bitmap.getWidth()) - (((float) bitmap.getWidth()) * width2)) * 0.5f;
        float height3 = (((float) bitmap.getHeight()) - (((float) bitmap.getHeight()) * height2)) * 0.5f;
        Rect a2 = tue.a(new RectF(width3, height3, (((float) bitmap.getWidth()) * width2) + width3, (((float) bitmap.getHeight()) * height2) + height3));
        float width4 = rectF2.width();
        float f = (width4 - width) * 0.5f;
        float height4 = (rectF2.height() - height) * 0.5f;
        RectF rectF4 = new RectF(f, height4, width + f, height + height4);
        float width5 = ((float) size.getWidth()) / width4;
        RectF rectF5 = new RectF(rectF4);
        rectF5.top *= width5;
        rectF5.left *= width5;
        rectF5.right *= width5;
        rectF5.bottom *= width5;
        if (bi8.y()) {
            kg8.i("GifSynthesisUtils", new e(rectF, rectF2, size, rectF3, a2, rectF4, rectF5), 2);
        }
        int width6 = size.getWidth();
        int height5 = size.getHeight();
        Intrinsics.checkNotNullParameter(bitmap, "contentBitmap");
        Intrinsics.checkNotNullParameter(a2, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(rectF5, "dst");
        Bitmap createBitmap = Bitmap.createBitmap(width6, height5, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        new Canvas(createBitmap).drawBitmap(bitmap, a2, rectF5, (Paint) null);
        return createBitmap;
    }
}
