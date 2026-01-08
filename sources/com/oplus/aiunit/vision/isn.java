package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.RectF;
import android.net.Uri;
import android.util.Size;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.eqa;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: WatermarkImagePack.kt */
@SourceDebugExtension({"SMAP\nWatermarkImagePack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkImagePack.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkImagePack\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,411:1\n1#2:412\n344#3,3:413\n*S KotlinDebug\n*F\n+ 1 WatermarkImagePack.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkImagePack\n*L\n325#1:413,3\n*E\n"})
/* loaded from: classes10.dex */
public class isn extends sua {
    public Bitmap d;
    public jsn e;

    /* compiled from: WatermarkImagePack.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5624a;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            try {
                iArr[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_STREET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_FRAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_LONELY_PLANET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_COLOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_PRIVACY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f5624a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public isn(Bitmap bitmap) {
        super(bitmap);
        Intrinsics.checkNotNullParameter(bitmap, "previewBitmap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Throwable] */
    @JvmStatic
    public static final isn d(Uri uri, Bitmap bitmap, int i, qlc qlc) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        nwn nwn;
        Size size;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bitmap, "preview");
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        isn isn = new isn(bitmap);
        long currentTimeMillis = System.currentTimeMillis();
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(aqa.class);
        } else {
            autoCloseable = th;
        }
        aqa aqa = (aqa) autoCloseable;
        if (aqa != null) {
            try {
                eqa eqa = aqa.x(uri, OpenFileMode.MODE_READ);
                if (eqa != null) {
                    jsn a2 = lsn.a(eqa, new ulc(qlc.q(), qlc.G(), qlc.Q()), aqa, qlc, Intrinsics.areEqual(bitmap.getColorSpace(), ColorSpace.get(ColorSpace.Named.DISPLAY_P3)));
                    lsn.d(a2, new gsn(isn));
                    nwn nwn2 = a2.b;
                    if (nwn2 == null || (size = a2.d) == null) {
                        nwn = th;
                    } else {
                        nwn = lsn.e(nwn2, i, size, bitmap);
                    }
                    isn.e = jsn.a(a2, null, nwn, null, null, null, null, null, null, null, null, null, false, 8189);
                    isn.d = lsn.c(i, bitmap, eqa.a.a(eqa, bitmap.getColorSpace(), 0.0f, 6), a2);
                    kg8.i("WatermarkImagePack", new hsn(currentTimeMillis, nwn), 2);
                    jsn jsn = isn.e;
                    if (jsn != null) {
                        jsn.n();
                        Unit unit = Unit.INSTANCE;
                    }
                    CloseableKt.closeFinally(eqa, th);
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return isn;
    }

    public final void b(WatermarkPattern watermarkPattern, jsn jsn) {
        nwn nwn;
        qpn qpn;
        boolean z;
        boolean z2;
        jsn jsn2;
        boolean z3;
        jsn jsn3;
        boolean z4;
        opn opn;
        String str;
        opn opn2;
        String str2;
        String str3;
        nwn nwn2;
        lgi lgi;
        String str4;
        boolean z5;
        lgi lgi2;
        nwn nwn3;
        nwn nwn4;
        nwn nwn5;
        c4i c4i;
        nwn nwn6;
        k4l k4l;
        nwn nwn7;
        Intrinsics.checkNotNullParameter(watermarkPattern, "pattern");
        jsn jsn4 = null;
        Context context = null;
        jsn jsn5 = null;
        Context context2 = null;
        jsn jsn6 = null;
        jsn jsn7 = null;
        Context context3 = null;
        Context context4 = null;
        jsn jsn8 = null;
        switch (a.f5624a[watermarkPattern.ordinal()]) {
            case 1:
                jsn jsn9 = this.e;
                if (jsn9 != null) {
                    if (jsn == null || (nwn = jsn.b) == null) {
                        WatermarkPattern watermarkPattern2 = WatermarkPattern.PATTERN_NORMAL;
                        opn opn3 = jsn9.e;
                        if (opn3 == null || (str3 = opn3.b) == null) {
                            z2 = true;
                        } else {
                            z2 = true;
                            if (!StringsKt.isBlank(str3)) {
                                z = true;
                                jsn2 = this.e;
                                if (jsn2 != null || (opn2 = jsn2.e) == null || (str2 = opn2.c) == null || (StringsKt.isBlank(str2) ^ z2) != z2) {
                                    z3 = false;
                                } else {
                                    z3 = z2;
                                }
                                jsn3 = this.e;
                                if (jsn3 != null || (opn = jsn3.e) == null || (str = opn.d) == null || (StringsKt.isBlank(str) ^ z2) != z2) {
                                    z4 = false;
                                } else {
                                    z4 = z2;
                                }
                                nwn = new nwn(watermarkPattern2, z, z3, z4, WatermarkTextSize.MEDIUM, WatermarkPosition.BOTTOM, (RectF) null, 0, 0.0d, 0.0d, 1088);
                            }
                        }
                        z = false;
                        jsn2 = this.e;
                        if (jsn2 != null) {
                        }
                        z3 = false;
                        jsn3 = this.e;
                        if (jsn3 != null) {
                        }
                        z4 = false;
                        nwn = new nwn(watermarkPattern2, z, z3, z4, WatermarkTextSize.MEDIUM, WatermarkPosition.BOTTOM, (RectF) null, 0, 0.0d, 0.0d, 1088);
                    }
                    if (jsn == null || (qpn = jsn.c) == null) {
                        qpn = new qpn("");
                    }
                    jsn4 = jsn.a(jsn9, null, nwn, qpn, null, null, null, null, null, null, null, null, false, 8185);
                }
                this.e = jsn4;
                return;
            case 2:
                jsn jsn10 = this.e;
                if (jsn10 != null) {
                    if (jsn == null || (nwn3 = jsn.b) == null) {
                        nwn2 = new nwn(watermarkPattern, false, false, false, WatermarkTextSize.MEDIUM, WatermarkPosition.BOTTOM, (RectF) null, 0, 0.0d, 0.0d, 1088);
                    } else {
                        nwn2 = nwn3;
                    }
                    if (jsn != null) {
                        lgi = jsn.g;
                    } else {
                        lgi = null;
                    }
                    if (lgi == null) {
                        jsn jsn11 = this.e;
                        if (jsn11 != null) {
                            lgi = jsn11.g;
                        } else {
                            lgi = null;
                        }
                    }
                    if (lgi != null) {
                        zrn zrn = lgi.f6758a;
                        if (zrn != null) {
                            str4 = zrn.f13113a;
                        } else {
                            str4 = null;
                        }
                        if (str4 == null || str4.length() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            lgi2 = lgi;
                        } else {
                            lgi2 = null;
                        }
                        if (lgi2 != null) {
                            Context context5 = zt4.f13129a;
                            if (context5 != null) {
                                context3 = context5;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                            }
                            lgi = new lgi(new zrn(context3.getResources().getString(R$string.picture_editor_text_watermark_street)), lgi2.b, lgi2.c);
                        }
                    } else {
                        Context context6 = zt4.f13129a;
                        if (context6 != null) {
                            context4 = context6;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        lgi = new lgi(new zrn(context4.getResources().getString(R$string.picture_editor_text_watermark_street)), 6);
                    }
                    jsn8 = jsn.a(jsn10, null, nwn2, null, null, null, null, lgi, null, null, null, null, false, 8125);
                }
                this.e = jsn8;
                return;
            case 3:
            case 4:
            case 5:
                jsn jsn12 = this.e;
                if (jsn12 != null) {
                    if (jsn == null || (nwn4 = jsn.b) == null) {
                        nwn4 = new nwn(watermarkPattern, false, false, false, WatermarkTextSize.MEDIUM, WatermarkPosition.BOTTOM, (RectF) null, 0, 0.0d, 0.0d, 1088);
                    }
                    jsn7 = jsn.a(jsn12, null, nwn4, null, null, null, null, null, null, null, null, null, false, 8189);
                }
                this.e = jsn7;
                return;
            case 6:
                jsn jsn13 = this.e;
                if (jsn13 != null) {
                    if (jsn == null || (nwn5 = jsn.b) == null) {
                        nwn5 = new nwn(WatermarkPattern.PATTERN_PRIVACY, false, false, false, WatermarkTextSize.MEDIUM, WatermarkPosition.BOTTOM, (RectF) null, 0, 0.0d, 0.0d, 1088);
                    }
                    if (jsn == null || (c4i = jsn.f) == null) {
                        PrivacyWatermarkStyle privacyWatermarkStyle = PrivacyWatermarkStyle.REGISTER;
                        Context context7 = zt4.f13129a;
                        if (context7 != null) {
                            context2 = context7;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        c4i = new c4i(privacyWatermarkStyle, context2.getResources().getString(R$string.picture_editor_privacy_watermark_for_register), "");
                    }
                    jsn6 = jsn.a(jsn13, null, nwn5, null, null, null, c4i, null, null, null, null, null, false, 8157);
                }
                this.e = jsn6;
                return;
            case 7:
                jsn jsn14 = this.e;
                if (jsn14 != null) {
                    if (jsn == null || (nwn7 = jsn.b) == null) {
                        nwn6 = new nwn(WatermarkPattern.PATTERN_SPRING_FESTIVAL, false, false, false, (WatermarkTextSize) null, (WatermarkPosition) null, (RectF) null, 0, 0.0d, 0.0d, 1918);
                    } else {
                        nwn6 = nwn7;
                    }
                    if (jsn == null || (k4l = jsn.h) == null) {
                        SpringFestivalStyle springFestivalStyle = SpringFestivalStyle.GREETING;
                        Context context8 = zt4.f13129a;
                        if (context8 != null) {
                            context = context8;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        k4l = new k4l(springFestivalStyle, context.getResources().getString(R$string.picture_editor_spring_festival_default), 2);
                    }
                    jsn5 = jsn.a(jsn14, null, nwn6, null, null, null, null, null, k4l, null, null, null, false, 8061);
                }
                this.e = jsn5;
                return;
            default:
                return;
        }
    }

    public final jsn c() {
        jsn jsn = this.e;
        if (jsn != null) {
            return jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
        }
        return new jsn(null, null, null, null, null, null, null, null, null, false, 8191);
    }

    public final void e() {
        jsn jsn;
        jsn jsn2 = this.e;
        if (jsn2 != null) {
            jsn = jsn.a(jsn2, null, null, null, null, null, null, null, null, null, null, null, false, 8185);
        } else {
            jsn = null;
        }
        this.e = jsn;
    }

    public final c4i f() {
        jsn jsn = this.e;
        if (jsn != null) {
            return jsn.f;
        }
        return null;
    }

    public final k4l g() {
        jsn jsn = this.e;
        if (jsn != null) {
            return jsn.h;
        }
        return null;
    }

    public final qpn h() {
        jsn jsn = this.e;
        if (jsn != null) {
            return jsn.c;
        }
        return null;
    }

    public final nwn i() {
        jsn jsn = this.e;
        if (jsn != null) {
            return jsn.b;
        }
        return null;
    }

    public final boolean j() {
        jsn jsn = this.e;
        if (jsn != null) {
            return jsn.i();
        }
        return false;
    }

    public final boolean k() {
        rpn rpn;
        jsn jsn = this.e;
        if (jsn == null || (rpn = jsn.f6031a) == null) {
            return false;
        }
        return rpn.f9571a;
    }

    public final void l(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "displayRectF");
        jsn jsn = this.e;
        jsn jsn2 = null;
        nwn nwn = null;
        if (jsn != null) {
            nwn nwn2 = jsn.b;
            if (nwn2 != null) {
                nwn = nwn.a(nwn2, null, false, false, false, null, null, rectF, 0, 0.0d, 0.0d, 1983);
            }
            jsn2 = jsn.a(jsn, null, nwn, null, null, null, null, null, null, null, null, null, false, 8189);
        }
        this.e = jsn2;
    }
}
