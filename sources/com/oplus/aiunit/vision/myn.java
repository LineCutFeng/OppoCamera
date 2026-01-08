package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import com.oplus.aiunit.vision.b4a;
import com.oplus.aiunit.vision.jci;
import com.oplus.aiunit.vision.lsn;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.syn;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.z8a;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$font;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: WatermarkProcessor.kt */
@SourceDebugExtension({"SMAP\nWatermarkProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkProcessor.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkProcessor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,193:1\n29#2:194\n81#3:195\n*S KotlinDebug\n*F\n+ 1 WatermarkProcessor.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkProcessor\n*L\n168#1:194\n168#1:195\n*E\n"})
/* loaded from: classes10.dex */
public final class myn {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7383a;
    public final rtl b;

    /* compiled from: WatermarkProcessor.kt */
    @SourceDebugExtension({"SMAP\nWatermarkProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkProcessor.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkProcessor$addWatermarkAsync$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,193:1\n29#2:194\n29#2:196\n29#2:198\n81#3:195\n81#3:197\n81#3:199\n*S KotlinDebug\n*F\n+ 1 WatermarkProcessor.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkProcessor$addWatermarkAsync$1\n*L\n59#1:194\n76#1:196\n106#1:198\n59#1:195\n76#1:197\n106#1:199\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<pqn, Unit> $addWatermarkFunc;
        final /* synthetic */ boolean $isAiMasterWatermark;
        final /* synthetic */ boolean $isFromGroupPhoto;
        final /* synthetic */ Bitmap $srcBitmap;
        final /* synthetic */ jsn $watermarkInfo;
        final /* synthetic */ myn this$0;

        /* compiled from: WatermarkProcessor.kt */
        /* renamed from: com.oplus.aiunit.vision.myn$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0342a extends Lambda implements Function3<Bitmap, RectF, RectF, Unit> {
            final /* synthetic */ Function1<pqn, Unit> $addWatermarkFunc;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.pqn, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0342a(Function1<? super pqn, Unit> function1) {
                super(3);
                this.$addWatermarkFunc = function1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, RectF rectF, RectF rectF2) {
                invoke(bitmap, rectF, rectF2);
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap, RectF rectF, RectF rectF2) {
                Function1<pqn, Unit> function1 = this.$addWatermarkFunc;
                if (function1 != null) {
                    function1.invoke(new pqn(true, WatermarkCode.ADD_WATERMARK, null, rectF2, bitmap, null, rectF, 36));
                }
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.pqn, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, myn myn, boolean z2, Bitmap bitmap, jsn jsn, Function1<? super pqn, Unit> function1) {
            super(0);
            this.$isAiMasterWatermark = z;
            this.this$0 = myn;
            this.$isFromGroupPhoto = z2;
            this.$srcBitmap = bitmap;
            this.$watermarkInfo = jsn;
            this.$addWatermarkFunc = function1;
        }

        /* JADX WARN: Type inference failed for: r1v22, types: [com.oplus.aiunit.vision.d4a, T] */
        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            fqa fqa;
            myn myn;
            c9a c9a;
            c9a a2;
            if (this.$isAiMasterWatermark) {
                Context applicationContext = this.this$0.f7383a.getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                fqa = (h7a) (galleryApplication != null ? galleryApplication.a(h7a.class) : null);
                if (fqa != null) {
                    try {
                        String R6 = fqa.R6("market_name", null);
                        if (R6 == null) {
                            R6 = Build.MODEL;
                        }
                        Intrinsics.checkNotNull(R6);
                        Boolean l6 = fqa.l6("is_realme_brand", false);
                        boolean booleanValue = l6 != null ? l6.booleanValue() : false;
                        Boolean l62 = fqa.l6("is_oneplus_brand", false);
                        boolean booleanValue2 = l62 != null ? l62.booleanValue() : false;
                        Boolean l63 = fqa.l6("is_region_cn", false);
                        boolean booleanValue3 = l63 != null ? l63.booleanValue() : false;
                        Boolean l64 = fqa.l6("is_tablet", false);
                        boolean booleanValue4 = l64 != null ? l64.booleanValue() : false;
                        Integer d4 = fqa.d4(0, "first_api_level");
                        int intValue = d4 != null ? d4.intValue() : Build.VERSION.SDK_INT;
                        Boolean l65 = fqa.l6("feature_is_support_ipu_watermark", false);
                        w5f w5f = new w5f(R6, booleanValue, booleanValue2, booleanValue3, booleanValue4, l65 != null ? l65.booleanValue() : false, intValue);
                        AutoCloseableKt.closeFinally(fqa, null);
                        if (this.$isFromGroupPhoto) {
                            Context applicationContext2 = this.this$0.f7383a.getApplicationContext();
                            GalleryApplication galleryApplication2 = applicationContext2 instanceof GalleryApplication ? (GalleryApplication) applicationContext2 : null;
                            fqa = (fqa) (galleryApplication2 != null ? galleryApplication2.a(fqa.class) : null);
                            if (fqa != null) {
                                jsn jsn = this.$watermarkInfo;
                                Bitmap bitmap = this.$srcBitmap;
                                myn myn2 = this.this$0;
                                Function1<pqn, Unit> function1 = this.$addWatermarkFunc;
                                try {
                                    pqn b = fqa.b(bitmap, jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191));
                                    Bitmap bitmap2 = b.e;
                                    int height = bitmap2 != null ? bitmap2.getHeight() : 0;
                                    if (myn.a(myn2, height)) {
                                        b.b = WatermarkCode.DRAW_BACKGROUND_EXCEED_LIMIT;
                                        b.c = "exceed max texture limit " + height;
                                    }
                                    if (function1 != null) {
                                        function1.invoke(b);
                                        Unit unit = Unit.INSTANCE;
                                    }
                                    th = null;
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                        } else {
                            Context context = this.this$0.f7383a;
                            Bitmap bitmap3 = this.$srcBitmap;
                            cwc<Bitmap> cwc = syn.n;
                            syn a3 = syn.a.a(this.$watermarkInfo, w5f, false);
                            C0342a aVar = new C0342a(this.$addWatermarkFunc);
                            Lazy lazy = lsn.f6905a;
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(bitmap3, "inputBitmap");
                            Intrinsics.checkNotNullParameter(a3, "watermarkRecord");
                            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            Context applicationContext3 = context.getApplicationContext();
                            GalleryApplication galleryApplication3 = applicationContext3 instanceof GalleryApplication ? (GalleryApplication) applicationContext3 : null;
                            z8a z8a = (z8a) (galleryApplication3 != null ? galleryApplication3.a(z8a.class) : null);
                            if (z8a == null || (a2 = z8a.a.a(z8a, new lsn.a(), null, nsn.INSTANCE, 5)) == null) {
                                c9a = null;
                            } else {
                                r96 r96 = (r96) a2;
                                a4a a4a = r96.a().c(r96.a().n("watermarkTrack", IAvTrack.AvTrackType.VIDEO), r96.a().a(bitmap3), fhm.d, "");
                                AvEffect a4 = AvEffect.r.a(a3.e());
                                if (a4 != null) {
                                    objectRef.element = b4a.a.c(r96.a(), a4a, a4, true, new osn(a3, a2), 4);
                                }
                                c9a = a2;
                            }
                            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new msn(objectRef, c9a, aVar, bitmap3, context, null), 3, null);
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } else {
                    Function1<pqn, Unit> function12 = this.$addWatermarkFunc;
                    if (function12 != null) {
                        function12.invoke(new pqn(false, WatermarkCode.ADD_WATERMARK, "phoneInfo is null", null, null, null, null, 120));
                    }
                }
            } else {
                Context applicationContext4 = this.this$0.f7383a.getApplicationContext();
                GalleryApplication galleryApplication4 = applicationContext4 instanceof GalleryApplication ? (GalleryApplication) applicationContext4 : null;
                fqa = (aqa) (galleryApplication4 != null ? galleryApplication4.a(aqa.class) : null);
                if (fqa != null) {
                    jsn jsn2 = this.$watermarkInfo;
                    myn myn3 = this.this$0;
                    Bitmap bitmap4 = this.$srcBitmap;
                    Function1<pqn, Unit> function13 = this.$addWatermarkFunc;
                    try {
                        jsn a5 = jsn.a(jsn2, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
                        nwn nwn = jsn2.b;
                        if ((nwn != null ? nwn.f7819a : null) == WatermarkPattern.PATTERN_SPRING_FESTIVAL && jsn2.h != null) {
                            Typeface typeface = a5.i;
                            if (typeface == null) {
                                myn = myn3;
                                typeface = myn.f7383a.getResources().getFont(R$font.source_han_serif_cn_bold);
                                Intrinsics.checkNotNullExpressionValue(typeface, "getFont(...)");
                            } else {
                                myn = myn3;
                            }
                            a5 = jsn.a(a5, null, null, null, null, null, null, null, null, typeface, null, null, false, 7935);
                        } else {
                            myn = myn3;
                        }
                        pqn b2 = fqa.b(bitmap4, a5);
                        Bitmap bitmap5 = b2.e;
                        int height2 = bitmap5 != null ? bitmap5.getHeight() : 0;
                        if (myn.a(myn, height2)) {
                            b2.b = WatermarkCode.DRAW_BACKGROUND_EXCEED_LIMIT;
                            b2.c = "exceed max texture limit " + height2;
                        }
                        if (function13 != null) {
                            function13.invoke(b2);
                            Unit unit2 = Unit.INSTANCE;
                        }
                        th = null;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
        }
    }

    /* compiled from: WatermarkProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class b implements na1.b<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f7384a;

        public b(Function0<Unit> function0) {
            this.f7384a = function0;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean a() {
            return true;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.na1.b
        public final Unit b(na1.d dVar) {
            this.f7384a.invoke();
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean onRelease() {
            return true;
        }
    }

    public myn(Context context, rtl rtl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtl, "loader");
        this.f7383a = context;
        this.b = rtl;
    }

    public static final boolean a(myn myn, int i) {
        myn.getClass();
        if (i <= wp4.d.a()) {
            return false;
        }
        StringBuilder a2 = be8.a("[isResultHeightValid] bitmap height exceed. ", i, ", ");
        a2.append(wp4.d.a());
        kg8.K("WatermarkProcessor", a2.toString(), null);
        return true;
    }

    public final void b(Bitmap bitmap, jsn jsn, boolean z, Function1<? super pqn, Unit> function1) {
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        boolean j = jsn.j();
        StringBuilder a2 = ddo.a("[addWatermarkAsync] isAiMasterWatermark: ", j, ", srcBitmapSize: ");
        a2.append(bitmap.getWidth());
        a2.append(", ");
        a2.append(bitmap.getHeight());
        kg8.e("WatermarkProcessor", a2.toString(), null);
        c(new a(j, this, z, bitmap, jsn, function1));
    }

    public final void c(Function0<Unit> function0) {
        boolean isShutdown;
        rtl rtl = this.b;
        b bVar = new b(function0);
        jci jci = rtl.b;
        synchronized (jci) {
            na1 na1 = jci.f5840a;
            synchronized (na1) {
                isShutdown = na1.f7504a.isShutdown();
            }
            if (!isShutdown) {
                jci.b.add(new jci.a(bVar, null));
                jci.b();
            }
        }
    }
}
