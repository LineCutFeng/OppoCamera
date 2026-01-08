package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.hm4;
import com.oplus.aiunit.vision.rn;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveCoverProXDRModelDownloader.kt */
@SourceDebugExtension({"SMAP\nOliveCoverProXDRModelDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRModelDownloader.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/dwonload/OliveCoverProXDRModelDownloader\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,253:1\n29#2:254\n29#2:257\n29#2:259\n81#3:255\n81#3:258\n81#3:260\n1#4:256\n*S KotlinDebug\n*F\n+ 1 OliveCoverProXDRModelDownloader.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/dwonload/OliveCoverProXDRModelDownloader\n*L\n150#1:254\n200#1:257\n212#1:259\n150#1:255\n200#1:258\n212#1:260\n*E\n"})
/* loaded from: classes10.dex */
public final class jxd {

    /* renamed from: a */
    public static Integer f6083a;
    public static final Lazy b = LazyKt.lazy(e.INSTANCE);
    public static final d c = new d();
    public static volatile boolean d;
    public static rn.a e;
    public static hca<Bundle, Unit> f;

    /* compiled from: OliveCoverProXDRModelDownloader.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFromUser;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isFromUser = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lg2.c(new StringBuilder("[download] start. isFromUser = "), this.$isFromUser, ' ');
        }
    }

    /* compiled from: OliveCoverProXDRModelDownloader.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[download] isDownloading = true. return ";
        }
    }

    /* compiled from: OliveCoverProXDRModelDownloader.kt */
    @SourceDebugExtension({"SMAP\nOliveCoverProXDRModelDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRModelDownloader.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/dwonload/OliveCoverProXDRModelDownloader$download$3\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,253:1\n29#2:254\n81#3:255\n*S KotlinDebug\n*F\n+ 1 OliveCoverProXDRModelDownloader.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/dwonload/OliveCoverProXDRModelDownloader$download$3\n*L\n116#1:254\n116#1:255\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        public static final c INSTANCE = new c();

        /* compiled from: OliveCoverProXDRModelDownloader.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[download] isUpgradable = false";
            }
        }

        public c() {
            super(1);
        }

        public static final void invoke$lambda$1() {
            jxd.c.c(new c5i(ProcessResultCode.FAIL_DOWNLOAD_MISSING_INFO));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
        public final void invoke(boolean z) {
            if (z) {
                Integer num = jxd.f6083a;
                if (!jxd.a()) {
                    kg8.c("OliveCoverProXDRModelDownloader", 3, a.INSTANCE);
                    jxd.c.onSuccess();
                    return;
                }
                Context context = zt4.f13129a;
                th = 0;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Context applicationContext = context.getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
                IDownloadAbility iDownloadAbility = (IDownloadAbility) (galleryApplication != null ? galleryApplication.a(IDownloadAbility.class) : th);
                if (iDownloadAbility != null) {
                    try {
                        Context context2 = zt4.f13129a;
                        if (context2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context2 = th;
                        }
                        jxd.f6083a = iDownloadAbility.j4(IDownloadAbility.Priority.FOREGROUND_MAX, jxd.c, new sxd(context2, jxd.d()), true);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(iDownloadAbility, th);
                        }
                    }
                }
            } else if (!z) {
                t3c.a().postDelayed(new z31(1), 500);
            }
        }
    }

    /* compiled from: OliveCoverProXDRModelDownloader.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<ixd> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ixd invoke() {
            return new ixd();
        }
    }

    public static final boolean a() {
        int i;
        StringBuilder sb = new StringBuilder("isUpgradable: localVersion = ");
        sb.append(d().e());
        sb.append(" , cloudVersion = ");
        qpi qpi = d().e;
        int i2 = -1;
        if (qpi != null) {
            i = qpi.b;
        } else {
            i = -1;
        }
        sb.append(i);
        kg8.e("OliveCoverProXDRModelDownloader", sb.toString(), null);
        int e2 = d().e();
        qpi qpi2 = d().e;
        if (qpi2 != null) {
            i2 = qpi2.b;
        }
        if (e2 < i2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r1v12 */
    public static void b() {
        GalleryApplication galleryApplication;
        Object obj;
        Throwable th = null;
        kg8.e("OliveCoverProXDRModelDownloader", "cancelDownload", th);
        d = false;
        Integer num = f6083a;
        if (num != null) {
            int intValue = num.intValue();
            Context context = zt4.f13129a;
            Context context2 = context;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = th;
            }
            Context applicationContext = context2.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(IDownloadAbility.class);
            } else {
                obj = th;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) obj;
            if (iDownloadAbility != null) {
                try {
                    iDownloadAbility.Q5(intValue);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(iDownloadAbility, th2);
                    }
                }
            }
        }
    }

    public static void c(boolean z) {
        kg8.c("OliveCoverProXDRModelDownloader", 3, new a(z));
        if (e()) {
            kg8.c("OliveCoverProXDRModelDownloader", 3, b.INSTANCE);
            return;
        }
        d = z;
        c cVar = c.INSTANCE;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        tpi.b(context, new kxd(cVar), true, "OliveCoverProXDRModelDownloader");
    }

    public static y1d d() {
        return (y1d) b.getValue();
    }

    /* JADX INFO: finally extract failed */
    public static boolean e() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Integer num = f6083a;
        if (num != null) {
            int intValue = num.intValue();
            Context context = zt4.f13129a;
            Boolean bool = null;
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
                autoCloseable = galleryApplication.a(IDownloadAbility.class);
            } else {
                autoCloseable = null;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
            if (iDownloadAbility != null) {
                try {
                    Boolean valueOf = Boolean.valueOf(iDownloadAbility.c2(intValue));
                    AutoCloseableKt.closeFinally(iDownloadAbility, null);
                    bool = valueOf;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.closeFinally(iDownloadAbility, th);
                        throw th2;
                    }
                }
            }
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return false;
    }

    /* compiled from: OliveCoverProXDRModelDownloader.kt */
    /* loaded from: classes10.dex */
    public static final class d implements hm4.a {

        /* compiled from: OliveCoverProXDRModelDownloader.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ c5i $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(c5i c5i) {
                super(0);
                this.$result = c5i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onFailure] result = " + this.$result;
            }
        }

        /* compiled from: OliveCoverProXDRModelDownloader.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ c5i $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(c5i c5i) {
                super(0);
                this.$result = c5i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onFileDownloadFailure] result = " + this.$result;
            }
        }

        /* compiled from: OliveCoverProXDRModelDownloader.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onFileDownloadSuccess]";
            }
        }

        /* compiled from: OliveCoverProXDRModelDownloader.kt */
        /* renamed from: com.oplus.aiunit.vision.jxd$d$d */
        /* loaded from: classes10.dex */
        public static final class C0279d extends Lambda implements Function0<String> {
            public static final C0279d INSTANCE = new C0279d();

            public C0279d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSuccess]";
            }
        }

        @Override // com.oplus.aiunit.vision.hm4.a
        public final void a() {
            kg8.c("OliveCoverProXDRModelDownloader", 3, c.INSTANCE);
        }

        @Override // com.oplus.aiunit.vision.hm4.a
        public final void b(c5i c5i) {
            Intrinsics.checkNotNullParameter(c5i, "result");
            kg8.c("OliveCoverProXDRModelDownloader", 3, new b(c5i));
        }

        @Override // com.oplus.aiunit.vision.rn.a
        public final void c(c5i c5i) {
            Intrinsics.checkNotNullParameter(c5i, "result");
            kg8.c("OliveCoverProXDRModelDownloader", 3, new a(c5i));
            Integer num = jxd.f6083a;
            jxd.d = false;
            Integer num2 = jxd.f6083a;
            rn.a aVar = jxd.e;
            if (aVar != null) {
                aVar.c(c5i);
            }
        }

        @Override // com.oplus.aiunit.vision.rn.a
        public final void onProgress(int i) {
            Integer num = jxd.f6083a;
            rn.a aVar = jxd.e;
            if (aVar != null) {
                aVar.onProgress(i);
            }
        }

        @Override // com.oplus.aiunit.vision.rn.a
        public final void onSuccess() {
            kg8.c("OliveCoverProXDRModelDownloader", 3, C0279d.INSTANCE);
            Integer num = jxd.f6083a;
            jxd.d = false;
            Integer num2 = jxd.f6083a;
            rn.a aVar = jxd.e;
            if (aVar != null) {
                aVar.onSuccess();
            }
        }

        @Override // com.oplus.aiunit.vision.rn.a
        public final void onCancel() {
        }

        @Override // com.oplus.aiunit.vision.rn.a
        public final void onStart() {
        }
    }
}
