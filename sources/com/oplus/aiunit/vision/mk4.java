package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.colorspace.convert.ColorConvertUtils;
import com.oplus.tblplayer.misc.MediaInfo;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ColorModelManager.kt */
@Deprecated(message = "过时了，架构不合理，实现不合理，后续业务不允许使用该接口", replaceWith = @ReplaceWith(expression = "后续使用色彩管理能力 IColorManagementAbility 替代", imports = {}))
/* loaded from: classes9.dex */
public final class mk4 {

    /* renamed from: a  reason: collision with root package name */
    public static final mk4 f7211a = new mk4();
    public static final ColorSpace b;
    public static final ColorSpace c;
    public static ColorSpace d;
    public static boolean e;
    public static boolean f;

    /* compiled from: ColorModelManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adjustBitmapColorSpaceIfNeeded] bitmap is null or recycled, return!";
        }
    }

    /* compiled from: ColorModelManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $colorSpaceName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$colorSpaceName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[adjustBitmapColorSpaceIfNeeded] current is special colorSpace="), this.$colorSpaceName, ", need set to sRGB!");
        }
    }

    /* compiled from: ColorModelManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adjustBitmapColorSpaceIfNeeded] not need change colorSpace";
        }
    }

    static {
        ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        Intrinsics.checkNotNullExpressionValue(colorSpace, "get(...)");
        b = colorSpace;
        ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        Intrinsics.checkNotNullExpressionValue(colorSpace2, "get(...)");
        c = colorSpace2;
        d = colorSpace;
    }

    @JvmStatic
    public static final void a(Bitmap bitmap) {
        String str;
        if (bitmap == null || bitmap.isRecycled()) {
            if (bi8.f2380a) {
                kg8.H("ColorModelManager", 3, a.INSTANCE);
            }
        } else if (f) {
            ColorSpace colorSpace = bitmap.getColorSpace();
            if (colorSpace != null) {
                str = colorSpace.getName();
            } else {
                str = null;
            }
            if (str == null || Intrinsics.areEqual(str, MediaInfo.RENDERER_TYPE_UNKNOWN)) {
                if (bi8.f2380a) {
                    kg8.H("ColorModelManager", 3, new b(str));
                }
                w52.I(bitmap, b, "adjustBitmapColorSpaceIfNeeded");
            }
        } else {
            kg8.c("ColorModelManager", 5, c.INSTANCE);
        }
    }

    @JvmStatic
    public static final void b(ColorSpace colorSpace, Bitmap bitmap) {
        Unit unit;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (colorSpace == null) {
            kg8.H("ColorModelManager", 3, nk4.INSTANCE);
            return;
        }
        ColorSpace colorSpace2 = bitmap.getColorSpace();
        if (!Intrinsics.areEqual(colorSpace2, colorSpace)) {
            ColorSpace colorSpace3 = b;
            if (colorSpace2 != null) {
                if (Intrinsics.areEqual(colorSpace2.getName(), MediaInfo.RENDERER_TYPE_UNKNOWN)) {
                    ColorConvertUtils.a(colorSpace3, colorSpace, bitmap);
                    bitmap.setColorSpace(colorSpace3);
                } else {
                    ColorConvertUtils.a(colorSpace2, colorSpace, bitmap);
                    bitmap.setColorSpace(colorSpace);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                ColorConvertUtils.a(colorSpace3, colorSpace, bitmap);
            }
            if (bi8.N()) {
                kg8.c("ColorModelManager", 3, new ok4(colorSpace2, bitmap));
            }
        }
    }

    public static boolean c() {
        return e;
    }
}
