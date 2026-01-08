package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: QuickImageMapManager.kt */
@SourceDebugExtension({"SMAP\nQuickImageMapManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickImageMapManager.kt\ncom/oplus/gallery/business_lib/cshot/QuickImageMapManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,750:1\n215#2,2:751\n215#2,2:755\n1855#3,2:753\n1855#3,2:758\n1#4:757\n*S KotlinDebug\n*F\n+ 1 QuickImageMapManager.kt\ncom/oplus/gallery/business_lib/cshot/QuickImageMapManager\n*L\n243#1:751,2\n327#1:755,2\n304#1:753,2\n696#1:758,2\n*E\n"})
/* loaded from: classes8.dex */
public final class uci {

    /* renamed from: a  reason: collision with root package name */
    public static final uci f10755a = new uci();
    public static final String b;
    public static boolean c;
    public static final g d;
    public static boolean e;
    public static ConcurrentHashMap<Long, Long> f;

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<loadItems> quickImageKVList is empty return!";
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.cshot.QuickImageMapManager$ensureMapFileLoaded$1$3", f = "QuickImageMapManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ uci $this_runCatching;
        int label;

        /* compiled from: QuickImageMapManager.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<loadItems> quickImageKVList is empty return!";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(uci uci, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$this_runCatching = uci;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$this_runCatching, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                uci uci = this.$this_runCatching;
                uci uci2 = uci.f10755a;
                uci.h();
                ConcurrentHashMap<Long, Long> concurrentHashMap = uci.f;
                boolean z = false;
                if (concurrentHashMap != null && (!concurrentHashMap.isEmpty())) {
                    z = true;
                }
                if (z) {
                    uci.a(this.$this_runCatching);
                    return Unit.INSTANCE;
                }
                kg8.H("QuickImageMapManager", 3, a.INSTANCE);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<ensureMapFileLoaded> loadData exception, filePath=" + uci.b;
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Object> {
        final /* synthetic */ int $dstMediaId;
        final /* synthetic */ Ref.IntRef $srcMediaId;

        /* compiled from: QuickImageMapManager.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<getSrcMediaId> getSrcMediaId failed! return dstMediaId";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, Ref.IntRef intRef) {
            super(0);
            this.$dstMediaId = i;
            this.$srcMediaId = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object obj;
            uci uci = uci.f10755a;
            int i = this.$dstMediaId;
            Ref.IntRef intRef = this.$srcMediaId;
            try {
                Result.Companion companion = Result.Companion;
                ConcurrentHashMap<Long, Long> concurrentHashMap = uci.f;
                boolean z = false;
                if (concurrentHashMap != null && concurrentHashMap.containsKey(Long.valueOf((long) i))) {
                    z = true;
                }
                if (z) {
                    ConcurrentHashMap<Long, Long> concurrentHashMap2 = uci.f;
                    if (concurrentHashMap2 != null) {
                        i = (int) ((Number) MapsKt.getValue(concurrentHashMap2, Long.valueOf((long) i))).longValue();
                    }
                    intRef.element = i;
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj) != null) {
                kg8.H("QuickImageMapManager", 3, a.INSTANCE);
            }
            Integer valueOf = Integer.valueOf(this.$dstMediaId);
            if (Result.m105isFailureimpl(obj)) {
                return valueOf;
            }
            return obj;
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $mediaId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j) {
            super(0);
            this.$mediaId = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return tmc.a(new StringBuilder("[insertLockedPictureIfNeed] "), this.$mediaId, " not need to insert locked pictures, return!");
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFastCShotQuickImage;
        final /* synthetic */ long $tagFlags;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j, boolean z) {
            super(0);
            this.$tagFlags = j;
            this.$isFastCShotQuickImage = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<isQuickFile> tagFlags=" + this.$tagFlags + " isFastCShotQuickImage=" + this.$isFastCShotQuickImage;
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class g extends dn9 {

        /* compiled from: QuickImageMapManager.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.cshot.QuickImageMapManager$mediaObserver$1$onChange$1", f = "QuickImageMapManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $selfChange;
            final /* synthetic */ Uri $uri;
            int label;

            /* compiled from: QuickImageMapManager.kt */
            /* renamed from: com.oplus.aiunit.vision.uci$g$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0481a extends Lambda implements Function0<Unit> {
                final /* synthetic */ boolean $selfChange;
                final /* synthetic */ Uri $uri;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0481a(boolean z, Uri uri) {
                    super(0);
                    this.$selfChange = z;
                    this.$uri = uri;
                }

                /* JADX WARNING: Code restructure failed: missing block: B:8:0x0028, code lost:
                    if (r6.containsValue(java.lang.Long.valueOf(r4)) == true) goto L_0x002c;
                 */
                @Override // kotlin.jvm.functions.Function0
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final void invoke() {
                    /*
                        r6 = this;
                        com.oplus.aiunit.vision.uci r0 = com.oplus.aiunit.vision.uci.f10755a
                        boolean r1 = r6.$selfChange
                        android.net.Uri r6 = r6.$uri
                        r0.getClass()
                        r2 = 5
                        java.lang.String r3 = "QuickImageMapManager"
                        if (r1 == 0) goto L_0x0014
                        com.oplus.aiunit.vision.gdi r6 = com.oplus.aiunit.vision.gdi.INSTANCE
                        com.oplus.aiunit.vision.kg8.c(r3, r2, r6)
                        goto L_0x0039
                    L_0x0014:
                        com.oplus.aiunit.vision.uci.b()
                        long r4 = com.oplus.aiunit.vision.oc7.i(r6)
                        java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.lang.Long> r6 = com.oplus.aiunit.vision.uci.f
                        if (r6 == 0) goto L_0x002b
                        java.lang.Long r1 = java.lang.Long.valueOf(r4)
                        boolean r6 = r6.containsValue(r1)
                        r1 = 1
                        if (r6 != r1) goto L_0x002b
                        goto L_0x002c
                    L_0x002b:
                        r1 = 0
                    L_0x002c:
                        if (r1 == 0) goto L_0x0039
                        com.oplus.aiunit.vision.hdi r6 = new com.oplus.aiunit.vision.hdi
                        r6.<init>(r4)
                        com.oplus.aiunit.vision.kg8.c(r3, r2, r6)
                        r0.h()
                    L_0x0039:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uci.g.a.C0481a.invoke():void");
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, Uri uri, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$selfChange = z;
                this.$uri = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$selfChange, this.$uri, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    qi8.b("notifyFinalGenerated", new C0481a(this.$selfChange, this.$uri));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public g() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.c(Dispatchers.INSTANCE), null, new a(z, uri, null), 2, null);
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    @SourceDebugExtension({"SMAP\nQuickImageMapManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickImageMapManager.kt\ncom/oplus/gallery/business_lib/cshot/QuickImageMapManager$syncMapFile$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,750:1\n125#2:751\n152#2,3:752\n*S KotlinDebug\n*F\n+ 1 QuickImageMapManager.kt\ncom/oplus/gallery/business_lib/cshot/QuickImageMapManager$syncMapFile$1\n*L\n723#1:751\n723#1:752,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ ConcurrentHashMap<Long, Long> $map;

        /* compiled from: QuickImageMapManager.kt */
        @SourceDebugExtension({"SMAP\nQuickImageMapManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickImageMapManager.kt\ncom/oplus/gallery/business_lib/cshot/QuickImageMapManager$syncMapFile$1$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,750:1\n37#2,2:751\n*S KotlinDebug\n*F\n+ 1 QuickImageMapManager.kt\ncom/oplus/gallery/business_lib/cshot/QuickImageMapManager$syncMapFile$1$1\n*L\n722#1:751,2\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ ConcurrentHashMap<Long, Long> $map;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ConcurrentHashMap<Long, Long> concurrentHashMap) {
                super(0);
                this.$map = concurrentHashMap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("<syncMapFile>. ");
                Set<Map.Entry<Long, Long>> entrySet = this.$map.entrySet();
                Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
                String arrays = Arrays.toString(entrySet.toArray(new Map.Entry[0]));
                Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
                sb.append(arrays);
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ConcurrentHashMap<Long, Long> concurrentHashMap) {
            super(0);
            this.$map = concurrentHashMap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("QuickImageMapManager", 5, new a(this.$map));
            ConcurrentHashMap<Long, Long> concurrentHashMap = this.$map;
            ArrayList arrayList = new ArrayList(concurrentHashMap.size());
            for (Map.Entry<Long, Long> entry : concurrentHashMap.entrySet()) {
                arrayList.add(new nci(entry.getKey().longValue(), entry.getValue().longValue()));
            }
            pdb.b(uci.b, arrayList);
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<updateQuickMap> quickImageMap is not exits, return!";
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<updateQuickMap> imagePathMap is empty. return!";
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<updateQuickMap> srcMediaItem is null,  convert dstFile to final image!";
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ StringBuilder $debugLog;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(StringBuilder sb) {
            super(0);
            this.$debugLog = sb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<updateQuickMap>. " + ((Object) this.$debugLog);
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<updateQuickMap> quickImageMap is null, need remove data listener!";
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        sb.append(context.getFilesDir().getAbsoluteFile().toString());
        sb.append("/quick_image_map");
        b = sb.toString();
        d = new g();
    }

    public static final void a(uci uci) {
        uci.getClass();
        if (e) {
            kg8.c("QuickImageMapManager", 5, rci.INSTANCE);
            return;
        }
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(uri, "EXTERNAL_CONTENT_URI");
        et4.a(context, uri, true, d);
        e = true;
    }

    @JvmStatic
    @WorkerThread
    public static final void b() {
        Object obj;
        if (f == null) {
            f = new ConcurrentHashMap<>();
            uci uci = f10755a;
            try {
                Result.Companion companion = Result.Companion;
                qi8.d("loadItems");
                ArrayList a2 = pdb.a(nci[].class, b);
                if (a2.isEmpty()) {
                    kg8.c("QuickImageMapManager", 5, a.INSTANCE);
                    qi8.g();
                } else {
                    qi8.g();
                    Iterator it = a2.iterator();
                    while (it.hasNext()) {
                        nci nci = (nci) it.next();
                        ConcurrentHashMap<Long, Long> concurrentHashMap = f;
                        if (concurrentHashMap != null) {
                            concurrentHashMap.put(Long.valueOf(nci.a()), Long.valueOf(nci.b()));
                        }
                    }
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.c(Dispatchers.INSTANCE), null, new b(uci, null), 2, null);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.p("QuickImageMapManager", "QuickImageMapManager", r1, 3, c.INSTANCE);
            }
        }
    }

    @JvmStatic
    @WorkerThread
    public static final int c(int i2) {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i2;
        qi8.b("getSrcMediaId", new d(i2, intRef));
        return intRef.element;
    }

    public static void d(long j2) {
        if (!c) {
            kg8.H("QuickImageMapManager", 3, new e(j2));
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(j2));
        x2b.a aVar = new x2b.a();
        aVar.f6623a = 0;
        aVar.b = 17;
        aVar.f = new pci(0, contentValues);
        q15.c(aVar);
    }

    public static boolean e(yp7 yp7) {
        long j2;
        boolean z;
        Long l2 = yp7.c;
        if (l2 != null) {
            j2 = l2.longValue();
        } else {
            j2 = 0;
        }
        if ((33554432 & j2) != 0) {
            z = true;
        } else {
            z = false;
        }
        kg8.c("QuickImageMapManager", 5, new f(j2, z));
        if (kr7.f(j2, yp7.b) || z) {
            return true;
        }
        return false;
    }

    public static void g(tt7 tt7, Long l2) {
        try {
            Result.Companion companion = Result.Companion;
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new oci(l2, 0);
            aVar.g = "_data = ? ";
            aVar.h = new String[]{tt7.f()};
            Result.m99constructorimpl(new h6n(aVar).a());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
    }

    @WorkerThread
    public final synchronized void f() {
        ConcurrentHashMap<Long, Long> concurrentHashMap = f;
        if (concurrentHashMap == null) {
            kg8.l("QuickImageMapManager", 3, "<syncMapFile> quickImageMap is null return!", null);
        } else {
            qi8.b("syncMapFile", new h(concurrentHashMap));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:161:0x04a5  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x04b7  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x04bd  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x04ff  */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
        // Method dump skipped, instructions count: 1518
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uci.h():void");
    }
}
