package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.foundation.util.ext.DrawType;
import com.oplus.gallery.standard_lib.graphics.GridDrawableType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StyleDrawableMaker.kt */
@SourceDebugExtension({"SMAP\nStyleDrawableMaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleDrawableMaker.kt\ncom/oplus/gallery/standard_lib/graphics/StyleDrawableMaker\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,164:1\n13309#2,2:165\n37#3,2:167\n*S KotlinDebug\n*F\n+ 1 StyleDrawableMaker.kt\ncom/oplus/gallery/standard_lib/graphics/StyleDrawableMaker\n*L\n146#1:165,2\n150#1:167,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ggl {

    /* renamed from: a */
    public final StyleData f4575a;

    /* compiled from: StyleDrawableMaker.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4576a;

        static {
            int[] iArr = new int[GridDrawableType.values().length];
            try {
                iArr[GridDrawableType.FOUR_GRID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GridDrawableType.FIVE_GRID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4576a = iArr;
        }
    }

    public ggl(StyleData styleData) {
        Intrinsics.checkNotNullParameter(styleData, "viewStyle");
        this.f4575a = styleData;
    }

    public static /* synthetic */ Drawable c(ggl ggl, Bitmap bitmap, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return ggl.a(bitmap, i, null);
    }

    public static /* synthetic */ Drawable d(ggl ggl, Drawable drawable, StyleData styleData, int i) {
        if ((i & 4) != 0) {
            styleData = null;
        }
        return ggl.b(drawable, 0, styleData);
    }

    public static h6j e(ggl ggl, GridDrawableType gridDrawableType, Drawable[] drawableArr, int i) {
        GridDrawableType gridDrawableType2;
        h6j h6j;
        boolean z;
        boolean z2;
        Drawable[][] drawableArr2;
        boolean z3;
        Drawable drawable;
        boolean z4;
        Drawable[] drawableArr3;
        Drawable drawable2;
        if ((i & 1) != 0) {
            gridDrawableType2 = GridDrawableType.FOUR_GRID;
        } else {
            gridDrawableType2 = gridDrawableType;
        }
        Intrinsics.checkNotNullParameter(gridDrawableType2, "gridDrawableType");
        Intrinsics.checkNotNullParameter(drawableArr, "drawableList");
        int i2 = a.f4576a[gridDrawableType2.ordinal()];
        boolean z5 = false;
        StyleData styleData = ggl.f4575a;
        if (i2 == 1) {
            Pair pair = new Pair(Integer.valueOf(styleData.getInt("thumb.layout.rowCount", 2)), Integer.valueOf(styleData.getInt("thumb.layout.rowCount", 2)));
            int intValue = ((Number) pair.component1()).intValue();
            int intValue2 = ((Number) pair.component2()).intValue();
            StyleData styleData$default = StyleData.getStyleData$default(styleData, StyleData.KEY_SUB_STYLE, null, 2, null);
            Drawable[][] drawableArr4 = new Drawable[intValue];
            for (int i3 = 0; i3 < intValue; i3++) {
                Drawable[] drawableArr5 = new Drawable[intValue2];
                for (int i4 = 0; i4 < intValue2; i4++) {
                    Drawable drawable3 = (Drawable) ArraysKt.getOrNull(drawableArr, (intValue * i3) + i4);
                    if (drawable3 == null) {
                        drawable3 = d(ggl, null, styleData$default, 2);
                    }
                    drawableArr5[i4] = drawable3;
                }
                drawableArr4[i3] = drawableArr5;
            }
            if (drawableArr.length == 0) {
                z2 = true;
                z = true;
            } else {
                z2 = true;
                z = false;
            }
            if (!z) {
                drawableArr2 = drawableArr4;
            } else {
                drawableArr2 = null;
            }
            if (drawableArr.length == 0) {
                z3 = z2;
            } else {
                z3 = false;
            }
            if (z3 ^ z2) {
                drawable = StyleData.getDrawable$default(styleData, StyleData.KEY_THUMB_BACKGROUND, null, 2, null);
            } else {
                drawable = StyleData.getDrawable$default(styleData, StyleData.KEY_THUMB_BACKGROUND_DEFAULT, null, 2, null);
            }
            h6j = new k99(drawableArr2, drawable, StyleData.getFloat$default(styleData, StyleData.KEY_THUMB_LAYOUT_PADDING_BORDER, 0.0f, 2, null), StyleData.getFloat$default(styleData, StyleData.KEY_THUMB_LAYOUT_GAP_BETWEEN_CHILD, 0.0f, 2, null), StyleData.getFloat$default(styleData, StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null), StyleData.getFloat$default(styleData, StyleData.KEY_THUMB_STROKE_WIDTH, 0.0f, 2, null), StyleData.getInt$default(styleData, StyleData.KEY_THUMB_STROKE_PAINT_COLOR, 0, 2, null));
        } else if (i2 == 2) {
            StyleData styleData$default2 = StyleData.getStyleData$default(styleData, StyleData.KEY_SUB_STYLE, null, 2, null);
            ArrayList arrayList = new ArrayList();
            for (Drawable drawable4 : drawableArr) {
                if (drawable4 == null) {
                    drawable4 = d(ggl, null, styleData$default2, 2);
                }
                arrayList.add(drawable4);
            }
            if (drawableArr.length == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4) {
                drawableArr3 = (Drawable[]) arrayList.toArray(new Drawable[0]);
            } else {
                drawableArr3 = null;
            }
            if (drawableArr.length == 0) {
                z5 = true;
            }
            if (!z5) {
                drawable2 = StyleData.getDrawable$default(styleData, StyleData.KEY_THUMB_BACKGROUND, null, 2, null);
            } else {
                drawable2 = StyleData.getDrawable$default(styleData, StyleData.KEY_THUMB_BACKGROUND_DEFAULT, null, 2, null);
            }
            h6j = new c28(drawableArr3, drawable2, StyleData.getFloat$default(styleData, StyleData.KEY_THUMB_LAYOUT_VERTICAL_GAP_BETWEEN_CHILD, 0.0f, 2, null), StyleData.getFloat$default(styleData, StyleData.KEY_THUMB_LAYOUT_HORIZONTAL_GAP_BETWEEN_CHILD, 0.0f, 2, null), StyleData.getFloat$default(styleData, StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return h6j;
    }

    public final Drawable a(Bitmap bitmap, int i, StyleData styleData) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return b(new BitmapDrawable(context.getResources(), bitmap), i, styleData);
    }

    public final Drawable b(Drawable drawable, int i, StyleData styleData) {
        StyleData styleData2;
        DrawType drawType;
        DrawType drawType2;
        if (styleData == null) {
            styleData2 = this.f4575a;
        } else {
            styleData2 = styleData;
        }
        DrawType drawType3 = null;
        if (styleData2.getInt(StyleData.KEY_THUMB_LAYOUT_STYLE, -1) == 1) {
            Drawable drawable$default = StyleData.getDrawable$default(styleData2, StyleData.KEY_THUMB_BACKGROUND, null, 2, null);
            float f = (float) i;
            float float$default = StyleData.getFloat$default(styleData2, StyleData.KEY_THUMB_STROKE_WIDTH, 0.0f, 2, null);
            int int$default = StyleData.getInt$default(styleData2, StyleData.KEY_THUMB_STROKE_PAINT_COLOR, 0, 2, null);
            Object obj = styleData2.get(StyleData.KEY_THUMB_SCALE_TYPE);
            if (obj instanceof DrawType) {
                drawType3 = (DrawType) obj;
            }
            if (drawType3 == null) {
                drawType2 = DrawType.CENTER_CROP;
            } else {
                drawType2 = drawType3;
            }
            return new qb3(drawable, drawable$default, f, float$default, int$default, drawType2);
        } else if (styleData2.getInt(StyleData.KEY_THUMB_LAYOUT_STYLE, -1) != 0 && drawable != null) {
            return drawable;
        } else {
            Drawable drawable$default2 = StyleData.getDrawable$default(styleData2, StyleData.KEY_THUMB_BACKGROUND, null, 2, null);
            float f2 = (float) i;
            float float$default2 = StyleData.getFloat$default(styleData2, StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null);
            boolean z = styleData2.getBoolean(StyleData.KEY_THUMB_LAYOUT_APPLY_TOP_LEFT_CORNER_RADIUS, true);
            boolean z2 = styleData2.getBoolean(StyleData.KEY_THUMB_LAYOUT_APPLY_TOP_RIGHT_CORNER_RADIUS, true);
            boolean z3 = styleData2.getBoolean(StyleData.KEY_THUMB_LAYOUT_APPLY_BOTTOM_LEFT_CORNER_RADIUS, true);
            boolean z4 = styleData2.getBoolean(StyleData.KEY_THUMB_LAYOUT_APPLY_BOTTOM_RIGHT_CORNER_RADIUS, true);
            float float$default3 = StyleData.getFloat$default(styleData2, StyleData.KEY_THUMB_STROKE_WIDTH, 0.0f, 2, null);
            int int$default2 = StyleData.getInt$default(styleData2, StyleData.KEY_THUMB_STROKE_PAINT_COLOR, 0, 2, null);
            Object obj2 = styleData2.get(StyleData.KEY_THUMB_SCALE_TYPE);
            if (obj2 instanceof DrawType) {
                drawType3 = (DrawType) obj2;
            }
            if (drawType3 == null) {
                drawType = DrawType.CENTER_CROP;
            } else {
                drawType = drawType3;
            }
            return new h6j(drawable, drawable$default2, f2, float$default2, z, z2, z3, z4, float$default3, int$default2, drawType);
        }
    }
}
