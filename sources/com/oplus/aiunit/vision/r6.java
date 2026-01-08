package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: AIBestTakeUtils.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeUtils.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeUtils\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,701:1\n344#2,3:702\n337#2:705\n257#2,6:706\n344#2,3:712\n187#3,2:715\n189#3:720\n1747#4,3:717\n1855#4,2:721\n*S KotlinDebug\n*F\n+ 1 AIBestTakeUtils.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeUtils\n*L\n97#1:702,3\n179#1:705\n179#1:706,6\n179#1:712,3\n249#1:715,2\n249#1:720\n251#1:717,3\n441#1:721,2\n*E\n"})
/* loaded from: classes10.dex */
public final class r6 {

    /* renamed from: a  reason: collision with root package name */
    public static float f9293a;

    /* compiled from: AIBestTakeUtils.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $face;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(y15 y15) {
            super(0);
            this.$face = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cropDstFace: crop bitmap failed, cvFaceInfo = " + this.$face;
        }
    }

    /* compiled from: AIBestTakeUtils.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $face;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(y15 y15) {
            super(0);
            this.$face = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cropFace: face = " + this.$face + " , width = " + this.$face.g + " , height = " + this.$face.h + " , rect = " + this.$face.b;
        }
    }

    /* compiled from: AIBestTakeUtils.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $face;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(y15 y15) {
            super(0);
            this.$face = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cropAndExpand: crop bitmap failed, cvFaceInfo = " + this.$face;
        }
    }

    /* compiled from: AIBestTakeUtils.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $face;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(y15 y15) {
            super(0);
            this.$face = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cropAndExpand: face = " + this.$face + " , width = " + this.$face.g + " , height = " + this.$face.h + " , rect = " + this.$face.b;
        }
    }

    /* compiled from: AIBestTakeUtils.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $face;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(y15 y15) {
            super(0);
            this.$face = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cropAndExpand: crop bitmap failed, cvFaceInfo = " + this.$face;
        }
    }

    /* compiled from: AIBestTakeUtils.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cropAndExpand: filePath is null.";
        }
    }

    @JvmStatic
    public static final int a(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<this>");
        return rect.width() * rect.height();
    }

    @JvmStatic
    public static final Bitmap b(y15 y15, Size size, Bitmap bitmap, Rect rect, ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(y15, "face");
        Intrinsics.checkNotNullParameter(bitmap, "dstImg");
        if (size == null) {
            return bitmap;
        }
        if (rect == null) {
            return bitmap;
        }
        Bitmap l = w52.l(bitmap, rect);
        if (l == null) {
            kg8.H("AIBestTakeUtils", 3, new a(y15));
        }
        w52.I(l, colorSpace, "cropDstFace");
        Intrinsics.checkNotNull(l);
        return l;
    }

    @JvmStatic
    public static final Bitmap c(y15 y15, Bitmap bitmap, ColorSpace colorSpace) {
        float f2;
        Intrinsics.checkNotNullParameter(y15, "face");
        Intrinsics.checkNotNullParameter(bitmap, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        kg8.c("AIBestTakeUtils", 3, new b(y15));
        if (y15.g == 0 || y15.h == 0) {
            f2 = 1.0f;
        } else {
            f2 = ((float) RangesKt.coerceAtLeast(bitmap.getWidth(), bitmap.getHeight())) / ((float) RangesKt.coerceAtLeast(y15.g, y15.h));
        }
        RectF rectF = new RectF(new RectF(y15.b));
        rectF.top *= f2;
        rectF.left *= f2;
        rectF.right *= f2;
        rectF.bottom *= f2;
        Rect rect = new Rect();
        rectF.roundOut(rect);
        Bitmap l = w52.l(bitmap, rect);
        if (l == null) {
            kg8.H("AIBestTakeUtils", 3, new c(y15));
        }
        w52.I(l, colorSpace, "cropFace");
        return l;
    }

    @JvmStatic
    public static final Bitmap d(y15 y15, ColorSpace colorSpace) {
        RectF rectF;
        Object obj;
        Bitmap bitmap;
        float f2;
        Intrinsics.checkNotNullParameter(y15, "face");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        kg8.x("AIBestTakeUtils", 3, new d(y15));
        String str = y15.i;
        Bitmap bitmap2 = null;
        if (str == null) {
            kg8.H("AIBestTakeUtils", 3, f.INSTANCE);
            return null;
        }
        Intrinsics.checkNotNullParameter(y15, "<this>");
        String str2 = y15.i;
        if (str2 == null) {
            rectF = new RectF(y15.b);
        } else {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str2, options);
            if (y15.g == 0 || y15.h == 0) {
                f2 = 1.0f;
            } else {
                f2 = ((float) RangesKt.coerceAtLeast(options.outWidth, options.outHeight)) / ((float) RangesKt.coerceAtLeast(y15.g, y15.h));
            }
            rectF = new RectF(new RectF(y15.b));
            rectF.top *= f2;
            rectF.left *= f2;
            rectF.right *= f2;
            rectF.bottom *= f2;
        }
        Rect a2 = tue.a(rectF);
        try {
            Result.Companion companion = Result.Companion;
            BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance(str);
            if (newInstance != null) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                options2.inSampleSize = 1;
                Unit unit = Unit.INSTANCE;
                bitmap = newInstance.decodeRegion(a2, options2);
            } else {
                bitmap = null;
            }
            obj = Result.m99constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m105isFailureimpl(obj)) {
            bitmap2 = obj;
        }
        Bitmap bitmap3 = bitmap2;
        if (bitmap3 == null) {
            BitmapFactory.Options options3 = new BitmapFactory.Options();
            options3.inPreferredConfig = Bitmap.Config.ARGB_8888;
            options3.inSampleSize = 1;
            bitmap3 = w52.l(BitmapFactory.decodeFile(str, options3), a2);
        }
        if (bitmap3 == null) {
            kg8.H("AIBestTakeUtils", 3, new e(y15));
        }
        w52.I(bitmap3, colorSpace, "cropOriginFace");
        return bitmap3;
    }

    @JvmStatic
    public static final RectF e(Rect rect, Size size, Size size2, RectF rectF) {
        Intrinsics.checkNotNullParameter(rect, "faceRect");
        Intrinsics.checkNotNullParameter(size, "targetSize");
        Intrinsics.checkNotNullParameter(size2, "thumbnailSize");
        Intrinsics.checkNotNullParameter(rectF, "displayRect");
        float width = ((float) size2.getWidth()) / ((float) size.getWidth());
        float height = ((float) size2.getHeight()) / ((float) size.getHeight());
        float width2 = rectF.width() / ((float) size2.getWidth());
        float height2 = rectF.height() / ((float) size2.getHeight());
        float f2 = rectF.left;
        float a2 = hx2.a((float) rect.left, width, width2, f2);
        float f3 = rectF.top;
        return t6.a(new RectF(a2, hx2.a((float) rect.top, height, height2, f3), hx2.a((float) rect.right, width, width2, f2), hx2.a((float) rect.bottom, height, height2, f3)));
    }

    @JvmStatic
    public static final uom f(Rect rect, RectF rectF, RectF rectF2, Size size) {
        boolean z;
        Intrinsics.checkNotNullParameter(rectF, "fullContentVisibleArea");
        Intrinsics.checkNotNullParameter(rectF2, "currentBoundRectF");
        Intrinsics.checkNotNullParameter(rect, "faceRect");
        Intrinsics.checkNotNullParameter(size, "size");
        int width = size.getWidth();
        int height = size.getHeight();
        Intrinsics.checkNotNullParameter(rectF2, "targetRectF");
        float width2 = rectF2.width() / ((float) width);
        float coerceAtMost = RangesKt.coerceAtMost(width2, rectF2.height() / ((float) height));
        Float valueOf = Float.valueOf(coerceAtMost);
        if (coerceAtMost == width2) {
            z = true;
        } else {
            z = false;
        }
        float floatValue = ((Number) new Pair(valueOf, Boolean.valueOf(z)).getFirst()).floatValue();
        Intrinsics.checkNotNullParameter(rect, "faceRect");
        Rect rect2 = new Rect((int) (((float) rect.left) * floatValue), (int) (((float) rect.top) * floatValue), (int) (((float) rect.right) * floatValue), (int) (((float) rect.bottom) * floatValue));
        Intrinsics.checkNotNullParameter(rectF, "rectFOne");
        Intrinsics.checkNotNullParameter(rectF2, "rectFTwo");
        Rect rect3 = new Rect(Math.max((int) rectF.left, (int) rectF2.left), Math.max((int) rectF.top, (int) rectF2.top), Math.min((int) rectF.right, (int) rectF2.right), Math.min((int) rectF.bottom, (int) rectF2.bottom));
        Intrinsics.checkNotNullParameter(rectF2, "rectF");
        Intrinsics.checkNotNullParameter(rect2, "faceRect");
        int i = (int) rectF2.top;
        int i2 = (int) rectF2.left;
        return new uom(floatValue, new Rect(rect2.left + i2, rect2.top + i, rect2.right + i2, rect2.bottom + i), rect3);
    }
}
