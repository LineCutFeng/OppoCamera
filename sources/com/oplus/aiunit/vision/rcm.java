package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import androidx.annotation.WorkerThread;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.yy4;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;

/* compiled from: TimelinePreLoader.kt */
@SourceDebugExtension({"SMAP\nTimelinePreLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelinePreLoader.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelinePreLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,574:1\n1549#2:575\n1620#2,3:576\n1855#2:581\n1856#2:583\n1855#2,2:584\n29#3:579\n81#4:580\n1#5:582\n13309#6,2:586\n*S KotlinDebug\n*F\n+ 1 TimelinePreLoader.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelinePreLoader\n*L\n213#1:575\n213#1:576,3\n247#1:581\n247#1:583\n323#1:584,2\n246#1:579\n246#1:580\n365#1:586,2\n*E\n"})
/* loaded from: classes8.dex */
public final class rcm {
    public static int c;
    public static int d;
    public static List<? extends qlc> e;
    public static c f;
    public static x8j g;
    public static List<Integer> h;
    public static boolean i;
    public static volatile boolean n;

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f9373a = LazyKt.lazy(a.INSTANCE);
    public static final ConcurrentHashMap<Integer, b> b = new ConcurrentHashMap<>();
    public static final AtomicReference<Boolean> j = new AtomicReference<>(null);
    public static final AtomicReference<String> k = new AtomicReference<>(null);
    public static final Lazy l = LazyKt.lazy(d.INSTANCE);
    public static final Lazy m = LazyKt.lazy(e.INSTANCE);

    /* compiled from: TimelinePreLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        /* compiled from: TimelinePreLoader.kt */
        /* renamed from: com.oplus.aiunit.vision.rcm$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0425a extends Lambda implements Function0<String> {
            final /* synthetic */ String $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0425a(String str) {
                super(0);
                this.$it = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "path: " + this.$it;
            }
        }

        /* compiled from: TimelinePreLoader.kt */
        @SourceDebugExtension({"SMAP\nTimelinePreLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelinePreLoader.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelinePreLoader$PRELOAD_CACHE_BITMAP_PATH$2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,574:1\n1#2:575\n29#3:576\n81#4:577\n*S KotlinDebug\n*F\n+ 1 TimelinePreLoader.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelinePreLoader$PRELOAD_CACHE_BITMAP_PATH$2$2\n*L\n98#1:576\n98#1:577\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                String str;
                Context context = zt4.f13129a;
                th = 0;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                File externalCacheDir = context.getExternalCacheDir();
                if (!(externalCacheDir == null || (str = externalCacheDir.getAbsolutePath()) == null)) {
                    if (!(str.length() > 0)) {
                        str = th;
                    }
                    if (str != null) {
                        Context context2 = zt4.f13129a;
                        if (context2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context2 = th;
                        }
                        Context applicationContext = context2.getApplicationContext();
                        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
                        yla yla = (yla) (galleryApplication != null ? galleryApplication.a(yla.class) : th);
                        if (yla != null) {
                            try {
                                yla.w4(str);
                                Unit unit = Unit.INSTANCE;
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                        return str.concat("/preload");
                    }
                }
                str = "/storage/emulated/0/Android/data/com.coloros.gallery3d/cache";
                return str.concat("/preload");
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String i = bq4.i("external_cache_dir", null);
            kg8.c("TimelinePreLoader", 3, new C0425a(i));
            if (i != null) {
                return i.concat("/preload");
            }
            return (String) qi8.b("PRELOAD_CACHE_BITMAP_PATH getPath", b.INSTANCE);
        }
    }

    /* compiled from: TimelinePreLoader.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f9374a;
        public final int b;
        public final int c;
        public final Bitmap d;
        public final long e;
        public final String f;
        public final String g;

        public /* synthetic */ b(int i, int i2, int i3, Bitmap bitmap, long j, String str) {
            this(i, i2, i3, bitmap, j, str, null);
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f9374a == (bVar = (b) obj).f9374a && this.b == bVar.b && this.c == bVar.c && Intrinsics.areEqual(this.d, bVar.d) && this.e == bVar.e && Intrinsics.areEqual(this.f, bVar.f) && Intrinsics.areEqual(this.g, bVar.g)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int b = nl.b(this.f, u8b.a(this.e, mi.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f9374a) * 31, 31), 31), 31), 31), 31);
            String str = this.g;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return b + i;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ThumbItem(mediaId=");
            sb.append(this.f9374a);
            sb.append(", width=");
            sb.append(this.b);
            sb.append(", height=");
            sb.append(this.c);
            sb.append(", bitmap=");
            sb.append(this.d);
            sb.append(", dateModifiedInSec=");
            sb.append(this.e);
            sb.append(", extra=");
            sb.append(this.f);
            sb.append(", cacheFilePath=");
            return q15.a(sb, this.g, ')');
        }

        public b(int i, int i2, int i3, Bitmap bitmap, long j, String str, String str2) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(str, "extra");
            this.f9374a = i;
            this.b = i2;
            this.c = i3;
            this.d = bitmap;
            this.e = j;
            this.f = str;
            this.g = str2;
        }
    }

    /* compiled from: TimelinePreLoader.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<a> {
        public static final d INSTANCE = new d();

        /* compiled from: TimelinePreLoader.kt */
        /* loaded from: classes8.dex */
        public static final class a implements Function0<Unit> {
            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                rcm.i = true;
                u7n u7n = u7n.f10691a;
                Uri uri = jt8.b;
                Intrinsics.checkNotNullExpressionValue(uri, "getLocalContentUri(...)");
                u7n.getClass();
                u7n.e(uri, this);
                return Unit.INSTANCE;
            }
        }

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: TimelinePreLoader.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<CoroutineDispatcher> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CoroutineDispatcher invoke() {
            hwh hwh = tb5.f10271a;
            return ExecutorsKt.from((Executor) tb5.c.f5251a).limitedParallelism(4);
        }
    }

    /* compiled from: TimelinePreLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelinePreLoader$prepareBitmap$1$2", f = "TimelinePreLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ dka $ability;
        final /* synthetic */ boolean $isPreload;
        final /* synthetic */ qlc $item;
        final /* synthetic */ c $swConfig;
        int label;

        /* compiled from: TimelinePreLoader.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ dka $ability;
            final /* synthetic */ boolean $isPreload;
            final /* synthetic */ qlc $item;
            final /* synthetic */ c $swConfig;

            /* compiled from: TimelinePreLoader.kt */
            /* renamed from: com.oplus.aiunit.vision.rcm$f$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0426a extends Lambda implements Function0<String> {
                final /* synthetic */ qlc $item;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0426a(qlc qlc) {
                    super(0);
                    this.$item = qlc;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "delete invalid cache file of " + this.$item.F();
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, qlc qlc, c cVar, dka dka) {
                super(0);
                this.$isPreload = z;
                this.$item = qlc;
                this.$swConfig = cVar;
                this.$ability = dka;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:12:0x0034, code lost:
                if (r4 != false) goto L_0x0038;
             */
            @Override // kotlin.jvm.functions.Function0
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void invoke() {
                /*
                // Method dump skipped, instructions count: 364
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rcm.f.a.invoke():void");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(qlc qlc, boolean z, c cVar, dka dka, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$item = qlc;
            this.$isPreload = z;
            this.$swConfig = cVar;
            this.$ability = dka;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.$item, this.$isPreload, this.$swConfig, this.$ability, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                StringBuilder b = kj1.b(obj, "PreloadBitmap-");
                b.append(this.$item.F());
                qi8.b(b.toString(), new a(this.$isPreload, this.$item, this.$swConfig, this.$ability));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Bitmap a(String str) {
        tt7 tt7 = new tt7((String) f9373a.getValue(), str);
        if (tt7.e()) {
            qi8.d("getProLoadCacheBitmap:" + str);
            Bitmap decodeFile = BitmapFactory.decodeFile(tt7.f());
            qi8.g();
            return decodeFile;
        }
        kg8.e("TimelinePreLoader", "getProLoadCacheBitmap fileName = " + str + ", bitmap is null", null);
        return null;
    }

    public static String b(qlc qlc) {
        String str;
        String o = qlc.o();
        if (o != null) {
            wy4 wy4 = (wy4) yy4.a.a(o).get(CropRatio.RATIO_1_1);
            if (wy4 != null) {
                str = wy4.toString();
            } else {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public static c c(Context context) {
        boolean z;
        qi8.d("getTimePreloadConfigCache");
        String g2 = r8j.g(context, null, "time_pre_load_config_cache_key", null);
        if3.b("getTimePreloadConfigCache = ", g2, "TimelinePreLoader", null);
        if (g2 == null || g2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            c cVar = (c) ydb.c(g2, c.class);
            qi8.g();
            return cVar;
        }
        qi8.g();
        return null;
    }

    public static boolean d(x8j x8j, c cVar) {
        if (cVar.b() == x8j.g && cVar.c() == x8j.f && cVar.a() == x8j.i && cVar.d() == x8j.r) {
            return true;
        }
        return false;
    }

    public static boolean e(qlc qlc, int i2, int i3, b bVar) {
        if (bVar.f9374a == qlc.F() && bVar.b == i2 && bVar.c == i3) {
            if (bVar.e == qlc.p()) {
                if (Intrinsics.areEqual(bVar.f, b(qlc))) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    @WorkerThread
    public static final synchronized void f(Context context) {
        synchronized (rcm.class) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (!n) {
                n = true;
                c c2 = c(context);
                if (c2 != null) {
                    g(c2);
                } else {
                    c2 = null;
                }
                f = c2;
            }
        }
    }

    public static void g(c cVar) {
        ux1 ux1;
        ArrayList arrayList;
        boolean z;
        List<Integer> list;
        boolean z2;
        boolean z3;
        long currentTimeMillis = System.currentTimeMillis();
        int threadPriority = Process.getThreadPriority(Process.myTid());
        Process.setThreadPriority(-8);
        tt7 tt7 = new tt7("/storage/emulated/0/Android/data/com.coloros.gallery3d/cache/preload");
        HashSet hashSet = new HashSet();
        if (!tt7.e()) {
            kg8.l("TimelinePreLoader", 3, "filterFileInGivenDir: dirFile not exist, return", null);
        } else {
            tt7[] u = tt7.u();
            if (u == null) {
                kg8.l("TimelinePreLoader", 3, "filterFileInGivenDir: fileList is null, return", null);
            } else {
                for (tt7 tt72 : u) {
                    if (!tt72.p()) {
                        hashSet.add(tt72.f());
                    }
                }
            }
        }
        if (!hashSet.isEmpty()) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            qi8.d("getTimePreloadCacheMediaIds");
            String g2 = r8j.g(context, null, "time_pre_load_media_id_list_key", null);
            kg8.c("TimelinePreLoader", 3, new vcm(g2));
            if (g2 == null || g2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                list = (List) ydb.b(g2, new TypeToken<List<? extends Integer>>() { // from class: com.oplus.gallery.business_lib.timeline.viewmodel.TimelinePreLoader$getTimePreloadCacheMediaIds$listType$1
                });
                qi8.g();
            } else {
                qi8.g();
                list = null;
            }
            h = list;
            List<Integer> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    String z4 = com.oplus.gallery.standard_lib.file.utils.a.z(str);
                    Intrinsics.checkNotNull(z4);
                    List list3 = StringsKt__StringsKt.split$default(z4, new String[]{"_"}, false, 0, 6, (Object) null);
                    if (list3.size() != 4) {
                        kg8.l("TimelinePreLoader", 3, if3.a("preloadLastBitmap: title format error, title: ", z4, ", return"), null);
                    } else {
                        Integer s = w07.s((String) list3.get(0));
                        if (s != null) {
                            int intValue = s.intValue();
                            Long u2 = w07.u((String) list3.get(2));
                            if (u2 != null) {
                                long longValue = u2.longValue();
                                String str2 = (String) list3.get(3);
                                List<Integer> list4 = h;
                                if (list4 == null || !list4.contains(Integer.valueOf(intValue))) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                if (z3) {
                                    kg8.c("TimelinePreLoader", 3, new wcm(intValue));
                                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, (CoroutineDispatcher) m.getValue(), null, new xcm(intValue, str, cVar, longValue, str2, null), 2, null);
                                }
                            }
                        }
                    }
                }
            }
        }
        u7n u7n = u7n.f10691a;
        Uri uri = jt8.b;
        Intrinsics.checkNotNullExpressionValue(uri, "getLocalContentUri(...)");
        u7n.getClass();
        u7n.d(uri, (d.a) l.getValue());
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_positive_order", false);
        com.oplus.gallery.framework.abilities.data.model.a c2 = y45.c(bundle, "/Local/TimelineAlbum");
        if (c2 instanceof ux1) {
            ux1 = (ux1) c2;
        } else {
            ux1 = null;
        }
        if (ux1 != null) {
            ux1.reload();
            List<qlc> items = ux1.getItems(0, cVar.a());
            e = items;
            if (items != null) {
                List<qlc> list5 = items;
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                for (qlc qlc : list5) {
                    arrayList.add(Integer.valueOf(qlc.F()));
                }
            } else {
                arrayList = null;
            }
            if (!Intrinsics.areEqual(h, arrayList)) {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                r8j.l(context2, null, "time_pre_load_media_id_list_key", ydb.h(arrayList));
            }
            h(e, cVar, true);
            ux1.h(TimeNodeType.DAY);
            ux1.getSpecifiedCount();
        }
        Process.setThreadPriority(threadPriority);
        StringBuilder sb = new StringBuilder("preLoad. consume time: ");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis, sb, "TimelinePreLoader", null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005e, code lost:
        if (e(r3, r4, r5, r2) != false) goto L_0x0062;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void h(java.util.List r12, com.oplus.aiunit.vision.rcm.c r13, boolean r14) {
        /*
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            r1 = 0
            if (r0 == 0) goto L_0x0006
            goto L_0x000c
        L_0x0006:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L_0x000c:
            android.content.Context r0 = r0.getApplicationContext()
            boolean r2 = r0 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r2 == 0) goto L_0x0017
            com.oplus.gallery.framework.app.GalleryApplication r0 = (com.oplus.gallery.framework.app.GalleryApplication) r0
            goto L_0x0018
        L_0x0017:
            r0 = r1
        L_0x0018:
            if (r0 == 0) goto L_0x0021
            java.lang.Class<com.oplus.aiunit.vision.dka> r2 = com.oplus.aiunit.vision.dka.class
            java.lang.AutoCloseable r0 = r0.a(r2)
            goto L_0x0022
        L_0x0021:
            r0 = r1
        L_0x0022:
            com.oplus.aiunit.vision.dka r0 = (com.oplus.aiunit.vision.dka) r0
            if (r12 == 0) goto L_0x0087
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L_0x002c:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L_0x0087
            java.lang.Object r2 = r12.next()
            r3 = r2
            com.oplus.aiunit.vision.qlc r3 = (com.oplus.aiunit.vision.qlc) r3
            if (r14 == 0) goto L_0x0065
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.oplus.aiunit.vision.rcm$b> r2 = com.oplus.aiunit.vision.rcm.b
            if (r2 == 0) goto L_0x0061
            int r4 = r3.F()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r2 = r2.get(r4)
            com.oplus.aiunit.vision.rcm$b r2 = (com.oplus.aiunit.vision.rcm.b) r2
            if (r2 == 0) goto L_0x0061
            int r4 = r13.c()
            int r5 = r13.b()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            boolean r4 = e(r3, r4, r5, r2)
            if (r4 == 0) goto L_0x0061
            goto L_0x0062
        L_0x0061:
            r2 = r1
        L_0x0062:
            if (r2 == 0) goto L_0x0065
            goto L_0x002c
        L_0x0065:
            com.oplus.aiunit.vision.y41 r8 = com.oplus.aiunit.vision.y41.f12395a
            kotlin.Lazy r2 = com.oplus.aiunit.vision.rcm.m
            java.lang.Object r2 = r2.getValue()
            r9 = r2
            kotlinx.coroutines.CoroutineDispatcher r9 = (kotlinx.coroutines.CoroutineDispatcher) r9
            r10 = 0
            com.oplus.aiunit.vision.rcm$f r11 = new com.oplus.aiunit.vision.rcm$f
            r7 = 0
            r2 = r11
            r4 = r14
            r5 = r13
            r6 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            r2 = 2
            r3 = 0
            r4 = r8
            r5 = r9
            r6 = r10
            r7 = r11
            r8 = r2
            r9 = r3
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            goto L_0x002c
        L_0x0087:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rcm.h(java.util.List, com.oplus.aiunit.vision.rcm$c, boolean):void");
    }

    /* compiled from: TimelinePreLoader.kt */
    /* loaded from: classes8.dex */
    public static final class c {
        @SerializedName("minLoadCount")

        /* renamed from: a  reason: collision with root package name */
        private final int f9375a;
        @SerializedName("thumbnailType")
        private final int b;
        @SerializedName("slotW")
        private final int c;
        @SerializedName("slotH")
        private final int d;

        public c() {
            this(0, m6m.d(0), 0, 0);
        }

        public final int a() {
            return this.f9375a;
        }

        public final int b() {
            return this.d;
        }

        public final int c() {
            return this.c;
        }

        public final int d() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f9375a == cVar.f9375a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f9375a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TimePreloadConfigCache(minLoadCount=");
            sb.append(this.f9375a);
            sb.append(", thumbnailType=");
            sb.append(this.b);
            sb.append(", slotW=");
            sb.append(this.c);
            sb.append(", slotH=");
            return kj1.a(sb, this.d, ')');
        }

        public c(int i, int i2, int i3, int i4) {
            this.f9375a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }
    }
}
