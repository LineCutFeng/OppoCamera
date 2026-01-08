package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.e3a;
import com.oplus.aiunit.vision.hqa;
import com.oplus.aiunit.vision.kx2;
import com.oplus.gallery.basebiz.R$array;
import com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.watermark.file.SubWatermarkType;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermark.util.WatermarkStyleDataProcessor;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.videoeditor.requestconverter.BuildConfig;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: WatermarkInfoEditorUtil.kt */
@SourceDebugExtension({"SMAP\nWatermarkInfoEditorUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkInfoEditorUtil.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/utils/WatermarkInfoEditorUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,472:1\n13309#2,2:473\n29#3:475\n29#3:478\n81#4:476\n81#4:479\n1#5:477\n314#6,11:480\n314#6,11:491\n*S KotlinDebug\n*F\n+ 1 WatermarkInfoEditorUtil.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/utils/WatermarkInfoEditorUtil\n*L\n123#1:473,2\n221#1:475\n372#1:478\n221#1:476\n372#1:479\n411#1:480,11\n428#1:491,11\n*E\n"})
/* loaded from: classes10.dex */
public final class lsn {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f6905a = LazyKt.lazy(c.INSTANCE);
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: WatermarkInfoEditorUtil.kt */
    /* loaded from: classes10.dex */
    public static final class a implements e3a {
        @Override // com.oplus.aiunit.vision.e3a
        public final Set<AvEffect> a() {
            return SetsKt.emptySet();
        }

        @Override // com.oplus.aiunit.vision.e3a
        public final String b(String str, String str2, InputSourceType inputSourceType, String str3, String str4, boolean z) {
            return e3a.a.a(str, str2, inputSourceType, str3, str4, z);
        }

        @Override // com.oplus.aiunit.vision.e3a
        public final Map<AvEffect, String> c() {
            return MapsKt.emptyMap();
        }

        @Override // com.oplus.aiunit.vision.e3a
        public final Map<AvEffect, String> d() {
            return MapsKt.mapOf(TuplesKt.to(AvEffect.k0.f14113a, e3a.a.b(this, BuildConfig.FLAVOR, "watermark_plugin", InputSourceType.CPU, null, "com.oplus.tbluniformeditor.plugins.watermark.provider.WatermarkPluginMetaProvider", false, 80)));
        }
    }

    /* compiled from: WatermarkInfoEditorUtil.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String[]> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getStringArray(R$array.not_hassel_device_prefixes_list);
        }
    }

    /* compiled from: WatermarkInfoEditorUtil.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<List<? extends String>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            Object h = bq4.h("cloud_hassel_devices");
            if (h instanceof List) {
                return (List) h;
            }
            return null;
        }
    }

    /* JADX INFO: finally extract failed */
    @JvmStatic
    public static final jsn a(eqa eqa, ulc ulc, aqa aqa, qlc qlc, boolean z) {
        opn opn;
        Boolean bool;
        String str;
        boolean z2;
        v90 v90;
        t90 t90;
        szn e;
        v90 v902;
        Throwable th;
        String str2;
        String b2;
        String str3;
        String str4;
        double[] dArr;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(eqa, "operator");
        Intrinsics.checkNotNullParameter(ulc, TrackHelper.KEY_ENTRY);
        Intrinsics.checkNotNullParameter(aqa, "ability");
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        jsn f8 = eqa.f8(null);
        opn opn2 = f8.e;
        if (opn2 != null) {
            double[] dArr2 = new double[2];
            nwn nwn = f8.b;
            dArr2[0] = nwn != null ? nwn.i : 0.0d;
            dArr2[1] = nwn != null ? nwn.j : 0.0d;
            if (!ai8.e(dArr2) && (dArr2 = opn2.f) == null) {
                dArr = new double[]{Double.NaN, Double.NaN};
            } else {
                dArr = dArr2;
            }
            rpn rpn = f8.f6031a;
            if ((rpn == null || (str7 = rpn.b) == null || !(StringsKt.isBlank(str7) ^ true)) ? false : true) {
                str5 = rpn != null ? rpn.b : null;
            } else {
                str5 = opn2.b;
                if (!(str5 != null && (StringsKt.isBlank(str5) ^ true))) {
                    kg8.K("WatermarkInfoEditorUtil", "[updateContent] extended and exif deviceName are null or empty.", null);
                    str5 = "";
                }
            }
            if3.b("[updateContent]  deviceName is ", str5, "WatermarkInfoEditorUtil", null);
            String str8 = opn2.d;
            if (str8 == null || str8.length() == 0) {
                long j = ulc.f10852a;
                if (j > 0) {
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    str6 = uam.t(j, context);
                    opn = opn.a(opn2, str5, null, str6, dArr, null, 85);
                }
            }
            str6 = str8;
            opn = opn.a(opn2, str5, null, str6, dArr, null, 85);
        } else {
            opn = null;
        }
        jsn a2 = jsn.a(f8, null, null, null, null, opn, null, null, null, null, null, null, false, 8175);
        boolean y7 = qlc.G() == 1 ? aqa.y7(qlc.Q()) : false;
        List list = (List) f6905a.getValue();
        opn opn3 = a2.e;
        if (list != null) {
            if (opn3 == null || (str4 = opn3.b) == null) {
                str4 = "";
            }
            bool = Boolean.valueOf(list.contains(str4));
        } else {
            bool = null;
        }
        if (opn3 == null || (str = opn3.b) == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String[] strArr = (String[]) b.getValue();
        Intrinsics.checkNotNullExpressionValue(strArr, "<get-notHasselDeviceNamePrefixes>(...)");
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z2 = false;
                break;
            }
            String str9 = strArr[i];
            Intrinsics.checkNotNull(str9);
            String lowerCase2 = str9.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (StringsKt__StringsKt.contains$default(lowerCase, lowerCase2, false, 2, (Object) null)) {
                z2 = true;
                break;
            }
            i++;
        }
        boolean z3 = (Intrinsics.areEqual(bool, Boolean.TRUE) || y7) && !z2;
        rpn rpn2 = a2.f6031a;
        jsn a3 = jsn.a(a2, new rpn(rpn2 != null ? rpn2.c : SubWatermarkType.SUB_WATERMARK_DEFAULT.getValue(), z3, str, 8), null, null, null, null, null, null, null, null, null, null, false, 8190);
        qpn qpn = a3.c;
        if (!(qpn == null || (str3 = qpn.f9105a) == null)) {
            a3 = jsn.a(a3, null, null, new qpn(a15.c(str3)), null, null, null, null, null, null, null, null, false, 8187);
        }
        if (!(!a3.f() || (t90 = a3.j) == null || (e = WatermarkStyleDataProcessor.e(t90.b)) == null)) {
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            Context applicationContext = context2.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            fqa fqa = (fqa) (galleryApplication != null ? galleryApplication.a(fqa.class) : null);
            if (fqa != null) {
                try {
                    Pair a4 = hqa.a.a(fqa.m4(), e, false, 6);
                    if (a4 != null) {
                        boolean isSupportP3ColorGamut = ((WatermarkMasterStyle) a4.getFirst()).isSupportP3ColorGamut(z);
                        WatermarkStyleDataProcessor.f((WatermarkMasterStyle) a4.getFirst(), (iqa) a4.getSecond(), ((iqa) a4.getSecond()).edit(), t90);
                        WatermarkStyleDataProcessor.b((iqa) a4.getSecond(), t90, isSupportP3ColorGamut);
                        iqa iqa = (iqa) a4.getSecond();
                        if (iqa != null) {
                            iqa.h(a3);
                        }
                        iqa iqa2 = (iqa) a4.getSecond();
                        if (iqa2 != null) {
                            iqa2.i(isSupportP3ColorGamut);
                        }
                        opn opn4 = a3.e;
                        if (!(opn4 == null || (str2 = opn4.b) == null || (b2 = atn.b(str2)) == null)) {
                            WatermarkStyleDataProcessor.a((iqa) a4.getSecond(), b2);
                        }
                        v902 = new v90(t90.b, ((WatermarkMasterStyle) a4.getFirst()).toJsonObject(), (WatermarkMasterStyle) a4.getFirst(), (RectF) null, t90.f, (RectF) null, 81);
                        Unit unit = Unit.INSTANCE;
                        th = null;
                    } else {
                        th = null;
                        v902 = null;
                    }
                    AutoCloseableKt.closeFinally(fqa, th);
                    v90 = v902;
                    return jsn.a(a3, null, null, null, null, null, null, null, null, null, null, v90, false, 7167);
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                    }
                }
            }
        }
        v90 = null;
        return jsn.a(a3, null, null, null, null, null, null, null, null, null, null, v90, false, 7167);
    }

    @JvmStatic
    public static final v90 b(t90 t90, v90 v90, int i, Size size, Size size2) {
        boolean z;
        RectF rectF;
        q90 q90;
        Intrinsics.checkNotNullParameter(size, "photoSize");
        Intrinsics.checkNotNullParameter(size2, "previewBitmapSize");
        boolean z2 = true;
        if (t90 == null || !t90.e()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            List<q90> list = t90.e;
            if (list == null || (q90 = list.get(0)) == null) {
                rectF = null;
            } else {
                rectF = q90.c;
            }
            if (rectF != null) {
                if (v90 != null) {
                    return v90.a(v90, wpn.b(rectF, i, size, size2, false, 48), null, null, 111);
                }
                return null;
            }
        } else {
            if (t90 == null || !t90.d()) {
                z2 = false;
            }
            if (z2) {
                RectF rectF2 = t90.f;
                if (v90 != null) {
                    return v90.a(v90, null, wpn.b(rectF2, i, size, size2, false, 48), null, 95);
                }
                return null;
            }
        }
        return v90;
    }

    @JvmStatic
    public static final Bitmap c(int i, Bitmap bitmap, Bitmap bitmap2, jsn jsn) {
        WatermarkPattern watermarkPattern;
        boolean z;
        Size size;
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        Intrinsics.checkNotNullParameter(bitmap, "preview");
        nwn nwn = jsn.b;
        if (nwn != null) {
            watermarkPattern = nwn.f7819a;
        } else {
            watermarkPattern = null;
        }
        boolean z2 = false;
        if (watermarkPattern == WatermarkPattern.PATTERN_NORMAL) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            jsn = null;
        }
        if (jsn == null || (size = jsn.d) == null) {
            return null;
        }
        Math.max(size.getWidth(), size.getHeight());
        float max = ((float) Math.max(bitmap.getWidth(), bitmap.getHeight())) / ((float) Math.max(size.getWidth(), size.getHeight()));
        if (max == 1.0f) {
            z2 = true;
        }
        if (!z2) {
            bitmap2 = w52.u(bitmap2, null, max, true);
        }
        return w52.C(bitmap2, i, true);
    }

    @JvmStatic
    public static final void d(jsn jsn, Function2<? super con, ? super String, Unit> function2) {
        double[] dArr;
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        Intrinsics.checkNotNullParameter(function2, "updateLocation");
        opn opn = jsn.e;
        Context context = null;
        if (opn != null) {
            dArr = opn.f;
        } else {
            dArr = null;
        }
        if (ai8.e(dArr)) {
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            rx2.b(context, dArr, bq4.e("feature_is_camera_config_new_project", false, 6), new kx2.a() { // from class: com.oplus.aiunit.vision.ksn
                @Override // com.oplus.aiunit.vision.kx2.a
                public final void a(ix2 ix2, String str) {
                    Function2 function22 = Function2.this;
                    Intrinsics.checkNotNullParameter(function22, "$updateLocation");
                    con g = gq1.g(ix2);
                    kg8.e("WatermarkInfoEditorUtil", "[updateLocation] bean:" + g, null);
                    function22.invoke(g, str);
                    rx2.a();
                }
            });
        }
    }

    @JvmStatic
    public static final nwn e(nwn nwn, int i, Size size, Bitmap bitmap) {
        boolean z;
        Intrinsics.checkNotNullParameter(nwn, "params");
        Intrinsics.checkNotNullParameter(size, "photoSize");
        Intrinsics.checkNotNullParameter(bitmap, "preview");
        WatermarkPattern watermarkPattern = WatermarkPattern.PATTERN_NORMAL;
        WatermarkPattern watermarkPattern2 = nwn.f7819a;
        int i2 = nwn.h;
        if (watermarkPattern2 != watermarkPattern) {
            return nwn.a(nwn, null, false, false, false, null, null, null, (i + i2) % 360, 0.0d, 0.0d, 1919);
        }
        RectF c2 = wpn.c(size, nwn.g, i);
        float max = ((float) Math.max(size.getWidth(), size.getHeight())) / ((float) Math.max(bitmap.getWidth(), bitmap.getHeight()));
        RectF rectF = new RectF();
        if (max == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            rectF.left = c2.left / max;
            rectF.top = c2.top / max;
            rectF.right = c2.right / max;
            rectF.bottom = c2.bottom / max;
        } else {
            rectF.set(c2);
        }
        kg8.e("WatermarkInfoEditorUtil", "[updateParams]rotation:" + i + ", rotatedRect:" + c2 + ",photoSize:" + size, null);
        return nwn.a(nwn, null, false, false, false, null, null, rectF, (i + i2) % 360, 0.0d, 0.0d, 1855);
    }
}
