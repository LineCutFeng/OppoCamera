package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.Size;
import android.view.Window;
import com.oplus.aiunit.vision.ch6;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.videoeditorpage.video.cache.CacheType;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TranscodingManager.kt */
@SourceDebugExtension({"SMAP\nTranscodingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscodingManager.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/TranscodingManager\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,556:1\n29#2:557\n29#2:558\n29#2:559\n29#2:560\n29#2:561\n29#2:562\n*S KotlinDebug\n*F\n+ 1 TranscodingManager.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/TranscodingManager\n*L\n226#1:557\n253#1:558\n280#1:559\n318#1:560\n321#1:561\n322#1:562\n*E\n"})
/* loaded from: classes11.dex */
public final class qom {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f9089a;
    public final Lazy b = LazyKt.lazy(j.INSTANCE);
    public final Lazy c = LazyKt.lazy(i.INSTANCE);
    public final Lazy d = LazyKt.lazy(a.INSTANCE);
    public final Lazy e = LazyKt.lazy(f.INSTANCE);
    public final Lazy f = LazyKt.lazy(k.INSTANCE);

    /* compiled from: TranscodingManager.kt */
    @SourceDebugExtension({"SMAP\nTranscodingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscodingManager.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/TranscodingManager$commonTransformChannel$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,556:1\n29#2:557\n81#3:558\n*S KotlinDebug\n*F\n+ 1 TranscodingManager.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/TranscodingManager$commonTransformChannel$2\n*L\n84#1:557\n84#1:558\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<uoa> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.uoa] */
        @Override // kotlin.jvm.functions.Function0
        public final uoa invoke() {
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            toa toa = (toa) (galleryApplication != null ? galleryApplication.a(toa.class) : th);
            if (toa == null) {
                return th;
            }
            try {
                TransformType transformType = TransformType.VIDEO;
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = th;
                }
                return toa.T3(transformType, context2, i77.k, TransformMode.APP_CACHE);
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(toa, th);
                }
            }
        }
    }

    /* compiled from: TranscodingManager.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createNewVideoInfo, get videoFileInfo failed";
        }
    }

    /* compiled from: TranscodingManager.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "hdrOliveToSdr, wrap olive uri failed";
        }
    }

    /* compiled from: TranscodingManager.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "hdrOliveToSdr, outputFilePath is null";
        }
    }

    /* compiled from: TranscodingManager.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "hdrOliveToSdr, tmpOutputFileUri is null";
        }
    }

    /* compiled from: TranscodingManager.kt */
    @SourceDebugExtension({"SMAP\nTranscodingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscodingManager.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/TranscodingManager$hdrTransformChannel$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,556:1\n29#2:557\n81#3:558\n*S KotlinDebug\n*F\n+ 1 TranscodingManager.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/TranscodingManager$hdrTransformChannel$2\n*L\n95#1:557\n95#1:558\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<uoa> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.uoa] */
        @Override // kotlin.jvm.functions.Function0
        public final uoa invoke() {
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            toa toa = (toa) (galleryApplication != null ? galleryApplication.a(toa.class) : th);
            if (toa == null) {
                return th;
            }
            try {
                TransformType transformType = TransformType.HDR_VIDEO;
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = th;
                }
                return toa.T3(transformType, context2, i77.k, TransformMode.APP_CACHE);
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(toa, th);
                }
            }
        }
    }

    /* compiled from: TranscodingManager.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "hdrVideoToSDR, outputFilePath is null";
        }
    }

    /* compiled from: TranscodingManager.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "hdrVideoToSDR, tmpOutputFileUri is null";
        }
    }

    /* compiled from: TranscodingManager.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_camera_support_8k", false, 6));
        }
    }

    /* compiled from: TranscodingManager.kt */
    /* loaded from: classes11.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (bq4.e("is_camera_support_dolby", false, 6) || bq4.e("is_camera_support_hlg", false, 6)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: TranscodingManager.kt */
    @SourceDebugExtension({"SMAP\nTranscodingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscodingManager.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/TranscodingManager$oliveTransformChannel$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,556:1\n29#2:557\n81#3:558\n*S KotlinDebug\n*F\n+ 1 TranscodingManager.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/TranscodingManager$oliveTransformChannel$2\n*L\n106#1:557\n106#1:558\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class k extends Lambda implements Function0<uoa> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.uoa] */
        @Override // kotlin.jvm.functions.Function0
        public final uoa invoke() {
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            toa toa = (toa) (galleryApplication != null ? galleryApplication.a(toa.class) : th);
            if (toa == null) {
                return th;
            }
            try {
                TransformType transformType = TransformType.OLIVE;
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = th;
                }
                return toa.T3(transformType, context2, i77.k, TransformMode.APP_CACHE);
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(toa, th);
                }
            }
        }
    }

    /* compiled from: TranscodingManager.kt */
    /* loaded from: classes11.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ uoa $channel;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(uoa uoa) {
            super(0);
            this.$channel = uoa;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startTransform, type:" + this.$channel.getType();
        }
    }

    /* compiled from: TranscodingManager.kt */
    /* loaded from: classes11.dex */
    public static final class m implements opm {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ oom f9090a;
        public final /* synthetic */ mom b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ Ref.ObjectRef<Uri> d;
        public final /* synthetic */ String e;

        public m(oom oom, mom mom, Object obj, Ref.ObjectRef<Uri> objectRef, String str) {
            this.f9090a = oom;
            this.b = mom;
            this.c = obj;
            this.d = objectRef;
            this.e = str;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.opm
        public final void a(HashMap hashMap, AbstractMap abstractMap) {
            Intrinsics.checkNotNullParameter(abstractMap, "filePathToUriMap");
            Intrinsics.checkNotNullParameter(hashMap, "convertedStatusMaps");
            this.d.element = abstractMap.get(this.e);
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void b(boolean z) {
            oom oom = this.f9090a;
            if (oom != null) {
                oom.onFinish();
            }
            Object obj = this.c;
            try {
                Result.Companion companion = Result.Companion;
                synchronized (obj) {
                    obj.notify();
                }
                Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.m99constructorimpl(ResultKt.createFailure(th));
            }
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void c(OplusEnvironment.StorageType storageType) {
            Intrinsics.checkNotNullParameter(storageType, "type");
            kg8.b("TranscodingManager", 3, "oliveToSdr, onNoStorage:" + storageType);
            Object obj = this.c;
            try {
                Result.Companion companion = Result.Companion;
                synchronized (obj) {
                    obj.notify();
                }
                Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.m99constructorimpl(ResultKt.createFailure(th));
            }
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onError(int i) {
            mq.b("onError:", i, "TranscodingManager", 3);
            oom oom = this.f9090a;
            if (oom != null) {
                oom.onError(i);
            }
            Object obj = this.c;
            try {
                Result.Companion companion = Result.Companion;
                synchronized (obj) {
                    obj.notify();
                }
                Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.m99constructorimpl(ResultKt.createFailure(th));
            }
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onProgress(int i) {
            mq.b("onProgress:", i, "TranscodingManager", 3);
            oom oom = this.f9090a;
            if (oom != null) {
                oom.onProgress(i);
            }
        }

        @Override // com.oplus.aiunit.vision.opm
        public final void onStart() {
            kg8.b("TranscodingManager", 3, "[onStart], progress:0");
            oom oom = this.f9090a;
            if (oom != null) {
                oom.a(this.b);
            }
        }
    }

    public qom(ch6 ch6) {
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        this.f9089a = ch6;
    }

    public static egn b(int i2, ch6.b bVar, o7h o7h) {
        String str = o7h.f9582a;
        Intrinsics.checkNotNullExpressionValue(str, "srcUri");
        return new egn(str, o7h.c, i2, bVar.b, bVar.f2794a.getWidth(), bVar.f2794a.getHeight(), bVar.b, bVar.f2794a.getWidth(), bVar.f2794a.getHeight(), o7h.i, false);
    }

    public final egn a(o7h o7h, mom mom, String str, tt7 tt7, int i2) {
        float f2;
        Size size;
        int i3;
        boolean z;
        Size size2;
        ch6.b E = this.f9089a.E(str);
        if (E == null) {
            kg8.s("TranscodingManager", 3, null, b.INSTANCE, 4);
            return null;
        }
        String f3 = tt7.f();
        float f4 = E.b;
        int width = E.f2794a.getWidth();
        int height = E.f2794a.getHeight();
        if (mom != null) {
            f2 = mom.e;
        } else {
            f2 = E.b;
        }
        if (mom == null || (size = mom.d) == null) {
            size = E.f2794a;
        }
        int width2 = size.getWidth();
        if (mom == null || (size2 = mom.d) == null) {
            i3 = E.f2794a.getHeight();
        } else {
            i3 = size2.getHeight();
        }
        long j2 = o7h.i;
        if (mom != null) {
            z = mom.g;
        } else {
            z = false;
        }
        return new egn(str, f3, i2, f4, width, height, f2, width2, i3, j2, z);
    }

    public final egn c(o7h o7h, ch6.b bVar, oom oom, mom mom) {
        Size size;
        i0d i0d;
        Uri parse;
        uoa uoa = (uoa) this.f.getValue();
        if (uoa == null) {
            kg8.l("TranscodingManager", 3, "hdrOliveToSdr, transformChannel is null", null);
            return null;
        }
        String str = o7h.f9582a;
        Intrinsics.checkNotNullExpressionValue(str, "srcUri");
        String a2 = xpc.a(str);
        if (a2 == null) {
            a2 = o7h.f9582a;
        }
        Intrinsics.checkNotNull(a2);
        Uri parse2 = Uri.parse(a2);
        String str2 = mom.h;
        if (str2 != null) {
            size = ewi.d(bVar.f2794a, null, str2);
        } else {
            size = bVar.f2794a;
        }
        ok7 ok7 = new ok7(o7h.n, size.getWidth(), size.getHeight(), null, null, mom.f, false, false, false, 984);
        String str3 = o7h.c;
        Intrinsics.checkNotNullExpressionValue(str3, "fileSystemPath");
        uoa.e(CollectionsKt.mutableListOf(new xjn(str3, parse2, RangesKt.coerceAtLeast(o7h.f / ((long) 1000), 3000L), o7h.i, o7h.n, ok7)));
        String str4 = o7h.c;
        Intrinsics.checkNotNullExpressionValue(str4, "fileSystemPath");
        Uri f2 = f(uoa, str4, oom, mom);
        if (f2 == null) {
            kg8.s("TranscodingManager", 3, null, e.INSTANCE, 4);
            return null;
        }
        GalleryFileProvider.Companion.getClass();
        String a3 = GalleryFileProvider.a.a(f2);
        if (a3 == null) {
            kg8.s("TranscodingManager", 3, null, d.INSTANCE, 4);
            return null;
        }
        Intrinsics.checkNotNullParameter(a3, "filePath");
        npd b2 = new xod(new tv7(a3)).b();
        if (b2 == null || (i0d = b2.h) == null || (parse = Uri.parse(xpc.b(f2, i0d.b, i0d.c))) == null) {
            kg8.s("TranscodingManager", 3, null, c.INSTANCE, 4);
            return null;
        }
        String uri = parse.toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        return a(o7h, mom, uri, new tt7(a3), 1);
    }

    public final egn d(o7h o7h, ch6.b bVar, oom oom, mom mom) {
        Size size;
        uoa uoa = (uoa) this.e.getValue();
        if (uoa == null) {
            kg8.l("TranscodingManager", 3, "hdrVideoToSDR, transformChannel is null", null);
            return null;
        }
        String str = mom.h;
        if (str != null) {
            size = ewi.d(bVar.f2794a, null, str);
        } else {
            size = bVar.f2794a;
        }
        ok7 ok7 = new ok7(o7h.n, size.getWidth(), size.getHeight(), null, null, mom.f, false, false, false, 984);
        String str2 = o7h.c;
        Intrinsics.checkNotNullExpressionValue(str2, "fileSystemPath");
        String str3 = o7h.f9582a;
        Intrinsics.checkNotNullExpressionValue(str3, "srcUri");
        uoa.e(CollectionsKt.mutableListOf(new xjn(str2, Uri.parse(str3), o7h.f / ((long) 1000), o7h.i, o7h.n, ok7)));
        String str4 = o7h.c;
        Intrinsics.checkNotNullExpressionValue(str4, "fileSystemPath");
        Uri f2 = f(uoa, str4, oom, mom);
        if (f2 == null) {
            kg8.s("TranscodingManager", 3, null, h.INSTANCE, 4);
            return null;
        }
        GalleryFileProvider.Companion.getClass();
        String a2 = GalleryFileProvider.a.a(f2);
        if (a2 == null) {
            kg8.s("TranscodingManager", 3, null, g.INSTANCE, 4);
            return null;
        }
        String uri = f2.toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        return a(o7h, mom, uri, new tt7(a2), 1);
    }

    public final egn e(int i2, ch6.b bVar, mom mom, oom oom, o7h o7h, String str) {
        Uri uri;
        Size size;
        Context context;
        boolean z;
        boolean z2;
        Activity activity;
        Window window;
        Long u;
        Long u2;
        uoa uoa = (uoa) this.d.getValue();
        if (uoa == null) {
            kg8.l("TranscodingManager", 3, "limitTo4k, transformChannel is null", null);
            return null;
        }
        long j2 = o7h.i;
        float f2 = mom.f;
        long j3 = 0;
        if (o7h.l) {
            String str2 = o7h.f9582a;
            Intrinsics.checkNotNullExpressionValue(str2, "srcUri");
            Uri parse = Uri.parse(str2);
            String queryParameter = parse.getQueryParameter("offset");
            if (!(queryParameter == null || (u2 = w07.u(queryParameter)) == null)) {
                j3 = u2.longValue();
            }
            String queryParameter2 = parse.getQueryParameter(SearchProtocol.QUERY_LENGTH);
            if (!(queryParameter2 == null || (u = w07.u(queryParameter2)) == null)) {
                j2 = u.longValue();
            }
            String str3 = o7h.f9582a;
            Intrinsics.checkNotNullExpressionValue(str3, "srcUri");
            String a2 = xpc.a(str3);
            if (a2 == null) {
                a2 = o7h.f9582a;
            }
            Intrinsics.checkNotNull(a2);
            uri = Uri.parse(a2);
        } else {
            String str4 = o7h.f9582a;
            Intrinsics.checkNotNullExpressionValue(str4, "srcUri");
            uri = Uri.parse(str4);
        }
        String str5 = mom.h;
        if (str5 != null) {
            size = ewi.d(bVar.f2794a, null, str5);
        } else {
            size = bVar.f2794a;
        }
        xx1[] xx1Arr = new xx1[1];
        String str6 = o7h.c;
        Intrinsics.checkNotNullExpressionValue(str6, "fileSystemPath");
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        fin fin = new fin(size.getWidth(), size.getHeight(), f2, null);
        String str7 = o7h.j;
        nt ntVar = nt.f7752a;
        WeakReference weakReference = (WeakReference) CollectionsKt.lastOrNull((List<? extends Object>) nt.b());
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null || (window = activity.getWindow()) == null) {
            z = false;
        } else {
            z = window.isWideColorGamut();
        }
        xx1Arr[0] = new ein(str6, context, uri, j3, j2, fin, str7, z, 256);
        uoa.e(CollectionsKt.mutableListOf(xx1Arr));
        String str8 = CacheType.VIDEO.getCacheTypeDir() + "limit4K_" + System.currentTimeMillis() + ".mp4";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("SaveVideoInfo", new afn(str8, new ok7(o7h.n, size.getWidth(), size.getHeight(), null, null, f2, false, false, false, 984)));
        linkedHashMap.put("VideoClipInfo", new fcn(uri, j3, j2, 0, o7h.f));
        if (!Intrinsics.areEqual(str, "gallery") || RangesKt.coerceAtLeast(bVar.f2794a.getWidth(), bVar.f2794a.getHeight()) < 7680) {
            z2 = false;
        } else {
            z2 = true;
        }
        linkedHashMap.put("SoftWareDecoding", Boolean.valueOf(z2));
        uoa.d(linkedHashMap);
        String str9 = o7h.c;
        Intrinsics.checkNotNullExpressionValue(str9, "fileSystemPath");
        f(uoa, str9, oom, mom);
        tt7 tt7 = new tt7(str8);
        GalleryFileProvider.a aVar = GalleryFileProvider.Companion;
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        aVar.getClass();
        String uri2 = GalleryFileProvider.a.b(context3, tt7).toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        return a(o7h, mom, uri2, tt7, i2);
    }

    public final Uri f(uoa uoa, String str, oom oom, mom mom) {
        kg8.c("TranscodingManager", 3, new l(uoa));
        long currentTimeMillis = System.currentTimeMillis();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object obj = new Object();
        uoa.a(new m(oom, mom, obj, objectRef, str));
        try {
            Result.Companion companion = Result.Companion;
            synchronized (obj) {
                obj.wait();
            }
            Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.e(Dispatchers.INSTANCE), null, new tom(this, obj, null), 2, null);
        try {
            synchronized (obj) {
                obj.wait();
            }
            Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        kg8.b("TranscodingManager", 3, "startTransform complete, type:" + uoa.getType() + ", cost:" + (System.currentTimeMillis() - currentTimeMillis));
        return (Uri) objectRef.element;
    }
}
