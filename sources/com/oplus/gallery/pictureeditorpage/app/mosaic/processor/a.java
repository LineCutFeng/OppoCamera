package com.oplus.gallery.pictureeditorpage.app.mosaic.processor;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableKt;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.t51;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.MosaicEntry;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutoMosaicEngineImpl.kt */
/* loaded from: classes10.dex */
public final class a implements d {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f15303a;
    public final Context b;
    public final HashMap<MosaicEntry.Pattern, Bitmap> c = new HashMap<>();

    /* compiled from: AutoMosaicEngineImpl.kt */
    /* renamed from: com.oplus.gallery.pictureeditorpage.app.mosaic.processor.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public /* synthetic */ class C0987a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15304a;

        static {
            int[] iArr = new int[MosaicEntry.Pattern.values().length];
            try {
                iArr[MosaicEntry.Pattern.PIXEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MosaicEntry.Pattern.DOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MosaicEntry.Pattern.BLUR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MosaicEntry.Pattern.POLKA_DOT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MosaicEntry.Pattern.CAMOUFLAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f15304a = iArr;
        }
    }

    public a(Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "originBitmap");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15303a = bitmap;
        this.b = context;
    }

    public static int e(int i) {
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(i), Color.green(i), Color.blue(i), fArr);
        float f = fArr[2];
        if (f > 0.85f) {
            fArr[2] = f - 0.25f;
        } else if (f < 0.15f) {
            fArr[2] = f + 0.25f;
        }
        return Color.HSVToColor(fArr);
    }

    public static ArrayList f(Rect rect) {
        ArrayList arrayList = new ArrayList();
        if (rect.height() == 0 || rect.width() == 0) {
            kg8.K("AutoMosaicEngineImpl", "splitRectangleRectToRectangles srcRect height or width is 0", null);
            return arrayList;
        }
        int i = 0;
        if (rect.width() >= 25) {
            int width = rect.width() / 25;
            while (i < width) {
                int i2 = (i * 25) + rect.left;
                arrayList.add(new Rect(i2, rect.top, i2 + 25, rect.bottom));
                i++;
            }
            int width2 = rect.width() % 25;
            if (width2 > 0) {
                int i3 = rect.right;
                arrayList.add(new Rect(i3 - width2, rect.top, i3, rect.bottom));
            }
        } else if (rect.height() >= 25) {
            int height = rect.height() / 25;
            while (i < height) {
                int i4 = (i * 25) + rect.top;
                arrayList.add(new Rect(rect.left, i4, rect.right, i4 + 25));
                i++;
            }
            int height2 = rect.height() % 25;
            if (height2 > 0) {
                int i5 = rect.left;
                int i6 = rect.bottom;
                arrayList.add(new Rect(i5, i6 - height2, rect.right, i6));
            }
        } else {
            arrayList.add(rect);
        }
        return arrayList;
    }

    public static ArrayList g(Rect rect) {
        ArrayList arrayList = new ArrayList();
        if (rect.height() == 0 || rect.width() == 0) {
            kg8.K("AutoMosaicEngineImpl", "splitRectangleRectsToSquares srcRect height or width is 0", null);
            return arrayList;
        }
        int i = 0;
        if (rect.width() >= rect.height()) {
            int width = rect.width() / rect.height();
            while (i < width) {
                int height = (rect.height() * i) + rect.left;
                arrayList.add(new Rect(height, rect.top, rect.height() + height, rect.bottom));
                i++;
            }
            int width2 = rect.width() % rect.height();
            if (width2 > 0) {
                int i2 = rect.right - width2;
                int height2 = (int) ((((float) (rect.height() - width2)) / 2.0f) + ((float) rect.top));
                arrayList.add(new Rect(i2, height2, i2 + width2, width2 + height2));
            }
        } else {
            int height3 = rect.height() / rect.width();
            while (i < height3) {
                int width3 = (rect.width() * i) + rect.top;
                arrayList.add(new Rect(rect.left, width3, rect.right, rect.width() + width3));
                i++;
            }
            int height4 = rect.height() % rect.width();
            if (height4 > 0) {
                int width4 = (int) ((((float) (rect.width() - height4)) / 2.0f) + ((float) rect.left));
                int i3 = rect.bottom - height4;
                arrayList.add(new Rect(width4, i3, width4 + height4, height4 + i3));
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:92:0x02c8  */
    @Override // com.oplus.gallery.pictureeditorpage.app.mosaic.processor.d
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap a(java.util.Set<? extends com.oplus.stdmpp.pixelatesdk.SensitiveRegion> r23, com.oplus.gallery.pictureeditorpage.app.mosaic.processor.MosaicEntry.Pattern r24) {
        /*
        // Method dump skipped, instructions count: 879
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.mosaic.processor.a.a(java.util.Set, com.oplus.gallery.pictureeditorpage.app.mosaic.processor.MosaicEntry$Pattern):android.graphics.Bitmap");
    }

    public final void b(Set<? extends SensitiveRegion> set, t51 t51) {
        Intrinsics.checkNotNullParameter(set, "regions");
        Intrinsics.checkNotNullParameter(t51, Constants.METHOD_CALLBACK);
        Bitmap d = d();
        if (d != null) {
            for (SensitiveRegion sensitiveRegion : set) {
                double[] polygon = sensitiveRegion.getPolygon();
                if (polygon != null && polygon.length == 8 && polygon[0] < ((double) d.getWidth()) && polygon[1] < ((double) d.getHeight())) {
                    Path path = new Path();
                    int length = polygon.length / 2;
                    for (int i = 0; i < length; i++) {
                        if (i == 0) {
                            path.moveTo((float) polygon[0], (float) polygon[1]);
                        } else {
                            int i2 = i * 2;
                            path.lineTo((float) polygon[i2], (float) polygon[i2 + 1]);
                        }
                    }
                    path.close();
                    if (t51.a(path, sensitiveRegion)) {
                        return;
                    }
                }
            }
        }
    }

    public final Bitmap c(int i) {
        Object obj;
        Bitmap bitmap;
        Bitmap d = d();
        if (d == null) {
            return null;
        }
        int width = d.getWidth();
        int height = d.getHeight();
        Context context = this.b;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), i, null);
            if (drawable != null) {
                Intrinsics.checkNotNull(drawable);
                bitmap = DrawableKt.toBitmap$default(drawable, 0, 0, null, 7, null);
            } else {
                bitmap = null;
            }
            obj = Result.m99constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            kg8.o("BitmapLoadUtil", "[getBitmapByResId] load error", r10);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        Bitmap bitmap2 = (Bitmap) obj;
        if (bitmap2 == null) {
            return null;
        }
        int width2 = ((bitmap2.getWidth() + width) - 1) / bitmap2.getWidth();
        int height2 = ((bitmap2.getHeight() + height) - 1) / bitmap2.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        for (int i2 = 0; i2 < width2; i2++) {
            for (int i3 = 0; i3 < height2; i3++) {
                canvas.drawBitmap(bitmap2, (float) (bitmap2.getWidth() * i2), (float) (bitmap2.getHeight() * i3), (Paint) null);
            }
        }
        return createBitmap;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.f15303a;
        if (!bitmap.isRecycled()) {
            return bitmap;
        }
        kg8.o("AutoMosaicEngineImpl", "getOriginalBitmap. originBitmap.isRecycled return.", null);
        return null;
    }
}
