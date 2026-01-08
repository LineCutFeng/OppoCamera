package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.aiunit.vision.k7d;
import com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import com.oplus.stdmpp.pixelatesdk.PicPrivacyParser;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Function;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MosaicSensitiveDetector.kt */
@SourceDebugExtension({"SMAP\nMosaicSensitiveDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicSensitiveDetector.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/detection/MosaicSensitiveDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,509:1\n1#2:510\n1855#3,2:511\n1855#3,2:513\n56#4:515\n29#4:516\n56#4:518\n29#4:519\n81#5:517\n81#5:520\n*S KotlinDebug\n*F\n+ 1 MosaicSensitiveDetector.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/detection/MosaicSensitiveDetector\n*L\n272#1:511,2\n318#1:513,2\n353#1:515\n353#1:516\n361#1:518\n361#1:519\n353#1:517\n361#1:520\n*E\n"})
/* loaded from: classes10.dex */
public final class w5d implements CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11565a;
    public final CoroutineScope b;
    public final a c;
    public final c d;
    public d e;
    public MosaicStatus.SensitiveDetection f = MosaicStatus.SensitiveDetection.NotSupport.UnsupportedDevice;
    public final gyj g = new gyj();
    public final AtomicBoolean h = new AtomicBoolean();

    /* compiled from: MosaicSensitiveDetector.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(d6d d6d);
    }

    /* compiled from: MosaicSensitiveDetector.kt */
    /* loaded from: classes10.dex */
    public interface c {
        void a(NotificationAction notificationAction);
    }

    /* compiled from: MosaicSensitiveDetector.kt */
    /* loaded from: classes10.dex */
    public interface d {
    }

    /* compiled from: MosaicSensitiveDetector.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init] released, can't init";
        }
    }

    /* compiled from: MosaicSensitiveDetector.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init] initWhenConfigUpdated";
        }
    }

    /* compiled from: MosaicSensitiveDetector.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ w5d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(w5d w5d) {
            super(0);
            this.this$0 = w5d;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.a(false);
        }
    }

    /* compiled from: MosaicSensitiveDetector.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[registerDetectionPluginDownloadListener]";
        }
    }

    public w5d(Application application, CoroutineScope coroutineScope, k7d.j jVar, k7d.k kVar) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(jVar, "contentLoader");
        Intrinsics.checkNotNullParameter(kVar, "notificationPublisher");
        this.f11565a = application;
        this.b = coroutineScope;
        this.c = jVar;
        this.d = kVar;
    }

    public static LinkedHashSet b(Size size, List list) {
        float f2;
        float width = (float) size.getWidth();
        float height = (float) size.getHeight();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SensitiveRegion sensitiveRegion = (SensitiveRegion) it.next();
            if (sensitiveRegion.getPolygon().length < 8) {
                f2 = width;
            } else {
                float f3 = ((float) sensitiveRegion.getPolygon()[0]) / width;
                float f4 = ((float) sensitiveRegion.getPolygon()[1]) / height;
                float f5 = ((float) sensitiveRegion.getPolygon()[2]) / width;
                float f6 = ((float) sensitiveRegion.getPolygon()[3]) / height;
                float f7 = ((float) sensitiveRegion.getPolygon()[4]) / width;
                float f8 = ((float) sensitiveRegion.getPolygon()[5]) / height;
                float f9 = ((float) sensitiveRegion.getPolygon()[6]) / width;
                float f10 = ((float) sensitiveRegion.getPolygon()[7]) / height;
                float minOf = ComparisonsKt.minOf(f3, f5, f7, f9);
                float maxOf = ComparisonsKt.maxOf(f3, f5, f7, f9);
                float minOf2 = ComparisonsKt.minOf(f4, f6, f8, f10);
                f2 = width;
                float maxOf2 = ComparisonsKt.maxOf(f4, f6, f8, f10);
                if (minOf <= 1.0f && minOf2 <= 1.0f && maxOf >= 0.0f && maxOf2 >= 0.0f) {
                    linkedHashSet.add(new MosaicStatus.b(size, new float[]{f3, f4, f5, f6, f7, f8, f9, f10}));
                }
            }
            width = f2;
        }
        return linkedHashSet;
    }

    public final void a(boolean z) {
        MosaicStatus.SensitiveDetection sensitiveDetection;
        MosaicStatus.SensitiveDetection sensitiveDetection2;
        if (this.h.get()) {
            kg8.H("MosaicSensitiveDetector", 3, e.INSTANCE);
        } else if (!bq4.e("feature_is_support_privacy_protection_assistant", false, 4)) {
            e(MosaicStatus.SensitiveDetection.NotSupport.UnsupportedDevice);
        } else {
            gyj gyj = this.g;
            gyj.getClass();
            Context context = this.f11565a;
            Intrinsics.checkNotNullParameter(context, "context");
            int support = PicPrivacyParser.getSupport(context.getApplicationContext());
            sum.a("[getSupport]:sensitiveMosaicExecutor getSupport is ", support, "SensitiveMosaicExecutor", null);
            switch (support) {
                case 100:
                    sensitiveDetection2 = MosaicStatus.SensitiveDetection.b.f14831a;
                    sensitiveDetection = sensitiveDetection2;
                    z = false;
                    break;
                case 101:
                    sensitiveDetection2 = MosaicStatus.SensitiveDetection.NotSupport.UnsupportedDevice;
                    sensitiveDetection = sensitiveDetection2;
                    z = false;
                    break;
                case 102:
                    if (!bq4.e("is_support_auto_mosaic", true, 4)) {
                        if (!z) {
                            sensitiveDetection = MosaicStatus.SensitiveDetection.NotSupport.DetectorError;
                            break;
                        } else {
                            sensitiveDetection = MosaicStatus.SensitiveDetection.NotSupport.UnsupportedDevice;
                            break;
                        }
                    } else {
                        if (bq4.e("is_need_download_auto_mosaic_model", false, 4)) {
                            sensitiveDetection2 = MosaicStatus.SensitiveDetection.g.f14836a;
                        } else {
                            sensitiveDetection2 = MosaicStatus.SensitiveDetection.b.f14831a;
                        }
                        sensitiveDetection = sensitiveDetection2;
                        z = false;
                        break;
                    }
                default:
                    sensitiveDetection2 = MosaicStatus.SensitiveDetection.NotSupport.UnsupportedDevice;
                    sensitiveDetection = sensitiveDetection2;
                    z = false;
                    break;
            }
            e(sensitiveDetection);
            if (this.f.isDetecting()) {
                f fVar = new Object() { // from class: com.oplus.aiunit.vision.w5d.f
                    public final boolean equals(Object obj) {
                        if (!(obj instanceof vla) || !(obj instanceof FunctionAdapter)) {
                            return false;
                        }
                        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                    }

                    @Override // kotlin.jvm.internal.FunctionAdapter
                    public final Function<?> getFunctionDelegate() {
                        return new FunctionReferenceImpl(1, w5d.this, w5d.class, "onSensitiveDetectorInitialized", "onSensitiveDetectorInitialized(Lcom/oplus/stdmpp/pixelatesdk/PicPrivacyParser$InitResult;)V", 0);
                    }

                    public final int hashCode() {
                        return getFunctionDelegate().hashCode();
                    }

                    @Override // com.oplus.aiunit.vision.vla
                    public final void onSuccess(PicPrivacyParser.InitResult initResult) {
                        w5d w5d = w5d.this;
                        w5d.getClass();
                        kg8.c("MosaicSensitiveDetector", 3, new b6d(initResult));
                        w5d.c.a(new d6d(w5d));
                    }
                };
                gyj.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                gyj.e = fVar;
                PicPrivacyParser.initAsync(context, (PicPrivacyParser.InitCallBack) gyj.j.getValue());
            } else if (this.f.getNeedDownload()) {
                d();
            } else if (z) {
                kg8.c("MosaicSensitiveDetector", 3, g.INSTANCE);
                Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getDefault(), null, new g6d(this, new h(this), null), 2, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final void d() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        if (!this.h.get()) {
            kg8.c("MosaicSensitiveDetector", 3, i.INSTANCE);
            Context context = this.f11565a;
            Context applicationContext = context.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                autoCloseable = galleryApplication.a(w1a.class);
            } else {
                autoCloseable = th;
            }
            if (autoCloseable != 0) {
                try {
                    w1a w1a = (w1a) autoCloseable;
                    AIUnitPlugin aIUnitPlugin = AIUnitPlugin.AUTO_MOSAIC;
                    String c2 = aIUnitPlugin.getDownloadPlugin().c();
                    String str = "";
                    if (c2 == null) {
                        c2 = str;
                    }
                    w1a.d2(c2);
                    String c3 = aIUnitPlugin.getDownloadPlugin().c();
                    if (c3 != null) {
                        str = c3;
                    }
                    w1a.x7(context, str, new b());
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(autoCloseable, th2);
                    }
                }
            }
        }
    }

    public final void e(MosaicStatus.SensitiveDetection sensitiveDetection) {
        MosaicStatus.SensitiveDetection.i iVar;
        Bitmap bitmap;
        if (this.h.get()) {
            if (sensitiveDetection instanceof MosaicStatus.SensitiveDetection.i) {
                iVar = (MosaicStatus.SensitiveDetection.i) sensitiveDetection;
            } else {
                iVar = null;
            }
            if (!(iVar == null || (bitmap = iVar.f14838a) == null)) {
                bitmap.recycle();
                Unit unit = Unit.INSTANCE;
            }
        }
        if (!Intrinsics.areEqual(this.f, sensitiveDetection)) {
            this.f = sensitiveDetection;
            d dVar = this.e;
            if (dVar != null) {
                ((q2i) dVar).a(sensitiveDetection);
            }
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    /* compiled from: MosaicSensitiveDetector.kt */
    @SourceDebugExtension({"SMAP\nMosaicSensitiveDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicSensitiveDetector.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/detection/MosaicSensitiveDetector$MosaicAIUnitDownloadListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,509:1\n1#2:510\n*E\n"})
    /* loaded from: classes10.dex */
    public final class b implements jh {

        /* compiled from: MosaicSensitiveDetector.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onCancel]";
            }
        }

        /* compiled from: MosaicSensitiveDetector.kt */
        /* renamed from: com.oplus.aiunit.vision.w5d$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0527b extends Lambda implements Function0<String> {
            final /* synthetic */ int $err;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0527b(int i) {
                super(0);
                this.$err = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onFail] err=" + this.$err;
            }
        }

        /* compiled from: MosaicSensitiveDetector.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onInstall]";
            }
        }

        /* compiled from: MosaicSensitiveDetector.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onPrepare]";
            }
        }

        /* compiled from: MosaicSensitiveDetector.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onStart]";
            }
        }

        /* compiled from: MosaicSensitiveDetector.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSuccess]";
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        public static float b(long j, long j2) {
            if (j <= 0) {
                return 0.0f;
            }
            return RangesKt.coerceIn(((float) j2) / ((float) j), 0.0f, 1.0f);
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onCancel() {
            kg8.c("MosaicSensitiveDetector", 3, a.INSTANCE);
            w5d.this.e(MosaicStatus.SensitiveDetection.g.f14836a);
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onFail(int i) {
            kg8.c("MosaicSensitiveDetector", 3, new C0527b(i));
            w5d.this.e(MosaicStatus.SensitiveDetection.g.f14836a);
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onInstall() {
            kg8.c("MosaicSensitiveDetector", 3, c.INSTANCE);
            w5d.this.e(MosaicStatus.SensitiveDetection.d.f14833a);
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onPrepare(long j, long j2) {
            kg8.c("MosaicSensitiveDetector", 3, d.INSTANCE);
            w5d.this.e(new MosaicStatus.SensitiveDetection.c(b(j, j2)));
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onProgress(long j, long j2, long j3) {
            w5d.this.e(new MosaicStatus.SensitiveDetection.c(b(j, j2)));
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onStart(long j, long j2) {
            kg8.c("MosaicSensitiveDetector", 3, e.INSTANCE);
            w5d.this.e(new MosaicStatus.SensitiveDetection.c(b(j, j2)));
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void onSuccess(long j, long j2, boolean z) {
            kg8.c("MosaicSensitiveDetector", 3, f.INSTANCE);
            MosaicStatus.SensitiveDetection.f fVar = MosaicStatus.SensitiveDetection.f.f14835a;
            w5d w5d = w5d.this;
            w5d.e(fVar);
            Job unused = BuildersKt__Builders_commonKt.launch$default(w5d, Dispatchers.getDefault(), null, new g6d(w5d, null, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.jh
        public final void a() {
        }
    }
}
