package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.c4a;
import com.oplus.aiunit.vision.e3a;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.z8a;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.videoeditor.requestconverter.BuildConfig;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkCameraPreviewDrawer.kt */
@SourceDebugExtension({"SMAP\nWatermarkCameraPreviewDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkCameraPreviewDrawer.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraPreviewDrawer\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n29#2:160\n29#2:163\n81#3:161\n81#3:164\n1#4:162\n*S KotlinDebug\n*F\n+ 1 WatermarkCameraPreviewDrawer.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraPreviewDrawer\n*L\n57#1:160\n129#1:163\n57#1:161\n129#1:164\n*E\n"})
/* loaded from: classes10.dex */
public final class pon {

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f8592a;
    public final Function1<Bitmap, Unit> b;
    public final c9a c;
    public final IAvTrack d;
    public final IAvAsset e;
    public a4a f;
    public d4a g;
    public final com.oplus.gallery.framework.abilities.editing.sink.a h;

    /* compiled from: WatermarkCameraPreviewDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<pzj, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pzj pzj) {
            invoke(pzj);
            return Unit.INSTANCE;
        }

        public final void invoke(pzj pzj) {
            Intrinsics.checkNotNullParameter(pzj, "$this$createSession");
            pzj.f("watermark_camera_setting_session");
            pzj.e();
            pzj.d();
            pzj.g(wp4.d.a());
        }
    }

    /* compiled from: WatermarkCameraPreviewDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
        final /* synthetic */ pon this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(pon pon) {
            super(4);
            this.this$0 = pon;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
            invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(bitmap, "receiveBitmap");
            this.this$0.b.invoke(bitmap);
        }
    }

    /* compiled from: WatermarkCameraPreviewDrawer.kt */
    /* loaded from: classes10.dex */
    public static final class c implements e3a {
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

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public pon(Application application, Bitmap bitmap, Function1<? super Bitmap, Unit> function1) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        c9a a2;
        Intrinsics.checkNotNullParameter(application, "app");
        Intrinsics.checkNotNullParameter(bitmap, "inputBitmap");
        Intrinsics.checkNotNullParameter(function1, "onAddWatermarkCallback");
        this.f8592a = bitmap;
        this.b = function1;
        Context applicationContext = application.getApplicationContext();
        c9a c9a = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(z8a.class);
        } else {
            autoCloseable = null;
        }
        z8a z8a = (z8a) autoCloseable;
        if (!(z8a == null || (a2 = z8a.a.a(z8a, new c(), null, a.INSTANCE, 5)) == null)) {
            r96 r96 = (r96) a2;
            this.d = r96.a().n("watermarkTrack", IAvTrack.AvTrackType.VIDEO);
            c4a.a.a(r96.p);
            this.e = r96.a().a(this.f8592a);
            com.oplus.gallery.framework.abilities.editing.sink.a aVar = new com.oplus.gallery.framework.abilities.editing.sink.a(this.f8592a.getWidth(), this.f8592a.getHeight(), new b(this));
            this.h = aVar;
            r96.l.f12982a.a(IAvSink.AvSinkType.BITMAP, aVar, false);
            c9a = a2;
        }
        this.c = c9a;
    }

    public final void a() {
        GalleryApplication galleryApplication;
        c9a c9a = this.c;
        if (c9a != null) {
            Context context = zt4.f13129a;
            AutoCloseable autoCloseable = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(z8a.class);
            }
            z8a z8a = (z8a) autoCloseable;
            if (z8a != null) {
                z8a.r2(c9a.m());
            }
        }
        this.f8592a.recycle();
    }

    public final void b(syn syn) {
        String str;
        Intrinsics.checkNotNullParameter(syn, "record");
        c9a c9a = this.c;
        if (c9a != null) {
            bh1 a2 = c9a.a();
            com.oplus.gallery.framework.abilities.editing.sink.a aVar = this.h;
            if (aVar == null || (str = IAvSink.a.a(aVar)) == null) {
                str = "";
            }
            a2.a1(str, new qon(this, syn, c9a));
        }
    }
}
