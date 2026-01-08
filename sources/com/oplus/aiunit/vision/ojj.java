package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.MatrixCursor;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.material.internal.ViewUtils;
import com.oplus.aiunit.vision.co5;
import com.oplus.aiunit.vision.ev0;
import com.oplus.aiunit.vision.qfb;
import com.oplus.aiunit.vision.yzb;
import com.oplus.andes.photos.kit.search.common.DataObserver$Operation;
import com.oplus.dmp.sdk.InitConfig;
import com.oplus.dmp.sdk.SearchManager;
import com.oplus.dmp.sdk.analyzer.local.dict.entity.LocalAnalyzerConfigure;
import com.oplus.gallery.foundation.database.trigger.DataOperationProcessorType;
import com.oplus.gallery.framework.abilities.search.SearchAbilityImpl;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.codec.language.Soundex;

/* compiled from: SearchImpl.kt */
@SourceDebugExtension({"SMAP\nSearchImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchImpl.kt\ncom/oplus/gallery/framework/abilities/search/isolate/SearchImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Cursor.kt\nandroidx/core/database/CursorKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,819:1\n215#2,2:820\n1#3:822\n1549#4:823\n1620#4,3:824\n1855#4,2:833\n1855#4,2:835\n34#5:827\n60#5:828\n73#5:829\n112#5:830\n13309#6,2:831\n*S KotlinDebug\n*F\n+ 1 SearchImpl.kt\ncom/oplus/gallery/framework/abilities/search/isolate/SearchImpl\n*L\n431#1:820,2\n508#1:823\n508#1:824,3\n559#1:833,2\n606#1:835,2\n527#1:827\n528#1:828\n529#1:829\n530#1:830\n538#1:831,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ojj implements xka {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8086a;
    public final nt7 b;
    public final qfb c;
    public final mfb d;
    public final jn5 e;
    public final String f = Thread.currentThread().getId() + Soundex.SILENT_MARKER + Thread.currentThread().getName();
    public boolean g;
    public final boolean h;
    public final Lazy i;
    public final e j;
    public final f k;
    public final b l;

    /* compiled from: SearchImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<C0371a> {
        public static final a INSTANCE = new a();

        /* compiled from: SearchImpl.kt */
        /* renamed from: com.oplus.aiunit.vision.ojj$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0371a implements yzb.b {
            @Override // com.oplus.aiunit.vision.yzb.b
            public final void d(String str, String str2) {
                kg8.e(str, str2, null);
            }

            @Override // com.oplus.aiunit.vision.yzb.b
            public final void e(String str, String str2, Throwable th) {
                kg8.o(str, str2, th);
            }

            @Override // com.oplus.aiunit.vision.yzb.b
            public final void i(String str, String str2) {
                kg8.A(str, str2);
            }

            @Override // com.oplus.aiunit.vision.yzb.b
            public final void w(String str, String str2, Throwable th) {
                kg8.K(str, str2, th);
            }

            @Override // com.oplus.aiunit.vision.yzb.b
            public final void e(String str, String str2) {
                kg8.o(str, str2, null);
            }

            @Override // com.oplus.aiunit.vision.yzb.b
            public final void w(String str, String str2) {
                kg8.K(str, str2, null);
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0371a invoke() {
            return new C0371a();
        }
    }

    /* compiled from: SearchImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b implements ev0.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ojj f8087a;

        public b(ojj ojj) {
            this.f8087a = ojj;
        }

        @Override // com.oplus.aiunit.vision.ev0.a
        public final void a() {
            kg8.e("Search.SearchImpl", "[andesSearchRusListener] Andes RUS update", null);
            this.f8087a.init();
        }
    }

    /* compiled from: SearchImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.search.isolate.SearchImpl$init$1", f = "SearchImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ojj this$0;

        /* compiled from: SearchImpl.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.search.isolate.SearchImpl$init$1$1", f = "SearchImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ojj this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ojj ojj, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = ojj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ev0 ev0 = ev0.j;
                    b bVar = this.this$0.l;
                    ev0.getClass();
                    ev0.k = bVar;
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: SearchImpl.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.search.isolate.SearchImpl$init$1$2", f = "SearchImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ojj this$0;

            /* compiled from: SearchImpl.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                public static final a INSTANCE = new a();

                public a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[init] AndesSearch feature not support";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ojj ojj, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = ojj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            /* JADX WARNING: Code restructure failed: missing block: B:55:0x0211, code lost:
                if (r5 == false) goto L_0x0213;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:59:0x021b, code lost:
                if (com.oplus.aiunit.vision.bi8.V() != false) goto L_0x021d;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:60:0x021d, code lost:
                r4.d.f7139a.submit(new com.oplus.aiunit.vision.mu0(0, r4, com.oplus.gallery.framework.abilities.search.SearchAbilityImpl.t));
             */
            /* JADX WARNING: Code restructure failed: missing block: B:70:0x0251, code lost:
                if (r5 == false) goto L_0x0253;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:74:0x025b, code lost:
                if (com.oplus.aiunit.vision.bi8.V() != false) goto L_0x025d;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:75:0x025d, code lost:
                r4.d.f7139a.submit(new com.oplus.aiunit.vision.lgo(1, r4, com.oplus.gallery.framework.abilities.search.SearchAbilityImpl.u));
             */
            /* JADX WARNING: Code restructure failed: missing block: B:85:0x0291, code lost:
                if (r1 == false) goto L_0x0293;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:89:0x029b, code lost:
                if (com.oplus.aiunit.vision.bi8.V() != false) goto L_0x029d;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:90:0x029d, code lost:
                r4.d.f7139a.submit(new com.oplus.aiunit.vision.lu0(0, r4, com.oplus.gallery.framework.abilities.search.SearchAbilityImpl.v));
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r43) {
                /*
                // Method dump skipped, instructions count: 891
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ojj.c.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ojj ojj, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = ojj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.this$0, continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new a(this.this$0, null), 3, null);
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new b(this.this$0, null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SearchImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $canInjectDict;
        final /* synthetic */ ojj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, ojj ojj) {
            super(0);
            this.$canInjectDict = z;
            this.this$0 = ojj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "init, canInjectDict=" + this.$canInjectDict + ", isKeywordCacheLoaded=" + this.this$0.d.m;
        }
    }

    /* compiled from: SearchImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e implements qfb.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ojj f8088a;

        public e(ojj ojj) {
            this.f8088a = ojj;
        }

        @Override // com.oplus.aiunit.vision.qfb.a
        public final void a() {
            CopyOnWriteArrayList<kt0> copyOnWriteArrayList;
            CopyOnWriteArrayList<yt0> copyOnWriteArrayList2;
            boolean z;
            boolean z2;
            kg8.e("Search.SearchImpl", "[cacheReady] keywordCache", null);
            this.f8088a.getClass();
            if (ojj.e()) {
                this.f8088a.d();
                ojj ojj = this.f8088a;
                ojj.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                ut0 ut0 = new ut0();
                List<Integer> list = ojj.d.f7161a;
                if (list != null) {
                    CopyOnWriteArrayList<Integer> copyOnWriteArrayList3 = new CopyOnWriteArrayList<>();
                    ut0.f10965a = copyOnWriteArrayList3;
                    copyOnWriteArrayList3.addAll(list);
                }
                List<Integer> list2 = ojj.d.b;
                if (list2 != null) {
                    CopyOnWriteArrayList<Integer> copyOnWriteArrayList4 = new CopyOnWriteArrayList<>();
                    ut0.b = copyOnWriteArrayList4;
                    copyOnWriteArrayList4.addAll(list2);
                }
                Set<String> set = ojj.d.d;
                if (set != null) {
                    CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                    ut0.d = copyOnWriteArraySet;
                    copyOnWriteArraySet.addAll(set);
                }
                List<String[]> list3 = ojj.d.c;
                if (list3 != null) {
                    ut0.c = new CopyOnWriteArrayList<>();
                    ut0.c = new CopyOnWriteArrayList<>();
                    for (String[] strArr : list3) {
                        String[] strArr2 = new String[strArr.length];
                        for (int i = 0; i < strArr.length; i++) {
                            strArr2[i] = strArr[i];
                        }
                        ut0.c.add(strArr2);
                    }
                }
                List<of0> list4 = ojj.d.k;
                if (list4 != null) {
                    ArrayList arrayList = new ArrayList(list4.size());
                    for (of0 of0 : list4) {
                        kt0 kt0 = new kt0();
                        kt0.f6457a = of0.f8018a;
                        Integer num = of0.b;
                        if (num != null) {
                            num.intValue();
                        }
                        kt0.b = of0.c;
                        ArrayList arrayList2 = new ArrayList();
                        kt0.c = arrayList2;
                        arrayList2.addAll(of0.f);
                        kt0.d = new ArrayList();
                        Iterator it = of0.g.iterator();
                        while (it.hasNext()) {
                            jlc jlc = (jlc) it.next();
                            xt0 xt0 = new xt0(0, 0, 0.0f, 0.0f, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
                            xt0.f12256a = jlc.b;
                            xt0.b = jlc.f5943a;
                            xt0.c = jlc.c;
                            xt0.d = jlc.d;
                            xt0.f = jlc.f;
                            xt0.g = jlc.g;
                            kt0.d.add(xt0);
                        }
                        new ArrayList().addAll(of0.h);
                        kt0.b = of0.c;
                        arrayList.add(kt0);
                    }
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>(arrayList);
                } else {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                }
                ut0.i = copyOnWriteArrayList;
                ConcurrentHashMap<Integer, HashSet<Integer>> concurrentHashMap = ojj.d.i;
                if (concurrentHashMap != null) {
                    ut0.g = new ConcurrentHashMap<>();
                    for (Map.Entry<Integer, HashSet<Integer>> entry : concurrentHashMap.entrySet()) {
                        Integer key = entry.getKey();
                        HashSet<Integer> value = entry.getValue();
                        if (value != null) {
                            ut0.g.put(key, new HashSet<>(value));
                        }
                    }
                }
                ConcurrentHashMap<Integer, List<String>> concurrentHashMap2 = ojj.d.h;
                if (concurrentHashMap2 != null) {
                    ut0.f = new ConcurrentHashMap<>();
                    for (Map.Entry<Integer, List<String>> entry2 : concurrentHashMap2.entrySet()) {
                        Integer key2 = entry2.getKey();
                        List<String> value2 = entry2.getValue();
                        if (value2 != null) {
                            ut0.f.put(key2, new ArrayList(value2));
                        }
                    }
                }
                ConcurrentHashMap<Integer, String> concurrentHashMap3 = ojj.d.g;
                if (concurrentHashMap3 != null) {
                    ConcurrentHashMap<Integer, String> concurrentHashMap4 = new ConcurrentHashMap<>();
                    ut0.e = concurrentHashMap4;
                    concurrentHashMap4.putAll(concurrentHashMap3);
                }
                List<tsc> list5 = ojj.d.l;
                if (list5 != null) {
                    ArrayList arrayList3 = new ArrayList(list5.size());
                    for (tsc tsc : list5) {
                        yt0 yt0 = new yt0();
                        yt0.f12704a = tsc.f10493a;
                        yt0.b = tsc.b;
                        yt0.c = tsc.c;
                        yt0.d = tsc.d;
                        arrayList3.add(yt0);
                    }
                    copyOnWriteArrayList2 = new CopyOnWriteArrayList<>(arrayList3);
                } else {
                    copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                }
                ut0.j = copyOnWriteArrayList2;
                ConcurrentHashMap<String, nt0> concurrentHashMap5 = new ConcurrentHashMap<>();
                ConcurrentHashMap<String, q65> concurrentHashMap6 = ojj.d.j;
                if (concurrentHashMap6 != null) {
                    for (String str : concurrentHashMap6.keySet()) {
                        q65 q65 = concurrentHashMap6.get(str);
                        if (q65 != null) {
                            nt0 nt0 = new nt0();
                            nt0.f7753a = q65.b;
                            nt0.b = new ArrayList();
                            Iterator it2 = q65.c.iterator();
                            while (it2.hasNext()) {
                                jlc jlc2 = (jlc) it2.next();
                                xt0 xt02 = new xt0(0, 0, 0.0f, 0.0f, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
                                xt02.f12256a = jlc2.b;
                                xt02.b = jlc2.f5943a;
                                xt02.c = jlc2.c;
                                xt02.d = jlc2.d;
                                xt02.f = jlc2.f;
                                xt02.g = jlc2.g;
                                nt0.b.add(xt02);
                            }
                            Intrinsics.checkNotNull(str);
                            concurrentHashMap5.put(str, nt0);
                        }
                    }
                }
                ut0.h = concurrentHashMap5;
                ut0.k = ojj.d.m;
                nu0 nu0 = nu0.e;
                if (!nu0.c()) {
                    yzb.h("AndesPhotosKit", "[notifyKeywordCacheDataChanged] Please init kit first!!!");
                } else {
                    nu0.f7770a.a(ut0);
                }
                ev0.j.getClass();
                ev0.b bVar = ev0.l;
                if (bVar == null || !bVar.l()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it3 = ggh.b().a().iterator();
                    while (it3.hasNext()) {
                        hgh hgh = (hgh) it3.next();
                        String str2 = hgh.b;
                        int i2 = hgh.f5058a;
                        List<String> list6 = hgh.c;
                        if (list6 != null) {
                            for (String str3 : list6) {
                                if (str3.length() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    linkedHashMap.put(str3, String.valueOf(i2));
                                }
                            }
                        }
                        linkedHashMap.put(str2, String.valueOf(i2));
                    }
                    nu0 nu02 = nu0.e;
                    if (!nu02.c()) {
                        yzb.h("AndesPhotosKit", "[notifyConfigPoiRouteDataChanged] Please init kit first!!!");
                    } else {
                        nu02.f7770a.getClass();
                        ArrayList arrayList4 = new ArrayList();
                        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                            arrayList4.add(new vu0("poi", 1792, (String) entry3.getValue(), (String) entry3.getKey()));
                        }
                        yzb.a("GalleryDataChangeReceiver", "[onPoiRouteDataChanged] poiDataList size:" + arrayList4.size());
                        nb7.h(arrayList4, true);
                    }
                }
                kg8.c("Search.SearchImpl", 3, new xjj(currentTimeMillis));
            }
        }
    }

    /* compiled from: SearchImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f implements co5.d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ojj f8089a;

        public f(ojj ojj) {
            this.f8089a = ojj;
        }

        @Override // com.oplus.aiunit.vision.co5.d
        public final void a() {
            if (!this.f8089a.h) {
                kg8.K("Search.SearchImpl", "[onQueryUpdateMediaData] Query all mediaData not completed, skip", null);
                return;
            }
            nu0 nu0 = nu0.e;
            DataObserver$Operation dataObserver$Operation = DataObserver$Operation.UPDATE;
            nu0.d(new vjj(), dataObserver$Operation, hjc.d(dataObserver$Operation));
        }

        @Override // com.oplus.aiunit.vision.co5.d
        public final void b() {
            if (!this.f8089a.h) {
                kg8.K("Search.SearchImpl", "[onQueryDeleteMediaData] Query all mediaData not completed, ignore", null);
                return;
            }
            nu0 nu0 = nu0.e;
            DataObserver$Operation dataObserver$Operation = DataObserver$Operation.DELETE;
            nu0.d(new sd5(), dataObserver$Operation, hjc.d(dataObserver$Operation));
        }
    }

    public ojj(Context context, nt7 nt7, qfb qfb) {
        Boolean l6;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nt7, "festivalSelector");
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        this.f8086a = context;
        this.b = nt7;
        this.c = qfb;
        this.d = qfb.d;
        this.e = new jn5(context, qfb);
        m7a m7a = SearchAbilityImpl.s;
        boolean z = false;
        if (!(m7a == null || (l6 = m7a.l6("andes_search_sync_all_completed", false)) == null)) {
            z = l6.booleanValue();
        }
        this.h = z;
        this.i = LazyKt.lazy(a.INSTANCE);
        this.j = new e(this);
        this.k = new f(this);
        this.l = new b(this);
    }

    public static int b(Integer num, String str) {
        if (num == null) {
            ArrayList arrayList = eyb.f;
            Intrinsics.checkNotNullParameter(str, "locationString");
            Iterator it = eyb.f.iterator();
            while (it.hasNext()) {
                y9i y9i = (y9i) it.next();
                String str2 = y9i.d;
                Intrinsics.checkNotNullExpressionValue(str2, "mCompletedQuery");
                if (StringsKt__StringsKt.contains$default(str2, str, false, 2, (Object) null)) {
                    return y9i.b;
                }
            }
            return 3840;
        }
        ArrayList arrayList2 = eyb.f;
        switch (num.intValue()) {
            case 1:
                return 256;
            case 2:
                return 512;
            case 3:
                return ViewUtils.EDGE_TO_EDGE_FLAGS;
            case 4:
                return 1024;
            case 5:
                return VideoUtils.VIDEO_RESOLUTION_1280;
            case 6:
                return 1536;
            case 7:
            default:
                return 3840;
            case 8:
                return 1792;
        }
    }

    public static void c(MatrixCursor matrixCursor, MatrixCursor matrixCursor2) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        String[] strArr = com.oplus.andes.photos.kit.search.data.a.e;
        Intrinsics.checkNotNullExpressionValue(strArr, "COLUMN_NAME");
        for (int i = 0; i < 15; i++) {
            int columnIndexOrThrow = matrixCursor.getColumnIndexOrThrow(strArr[i]);
            int type = matrixCursor.getType(columnIndexOrThrow);
            if (type != 0) {
                if (type != 1) {
                    if (type != 2) {
                        if (type != 3) {
                            if (type != 4) {
                                obj = Unit.INSTANCE;
                            } else if (!matrixCursor.isNull(columnIndexOrThrow)) {
                                obj = matrixCursor.getBlob(columnIndexOrThrow);
                            }
                            arrayList.add(obj);
                        } else if (!matrixCursor.isNull(columnIndexOrThrow)) {
                            obj = matrixCursor.getString(columnIndexOrThrow);
                            arrayList.add(obj);
                        }
                    } else if (!matrixCursor.isNull(columnIndexOrThrow)) {
                        obj = Float.valueOf(matrixCursor.getFloat(columnIndexOrThrow));
                        arrayList.add(obj);
                    }
                } else if (!matrixCursor.isNull(columnIndexOrThrow)) {
                    obj = Integer.valueOf(matrixCursor.getInt(columnIndexOrThrow));
                    arrayList.add(obj);
                }
            }
            obj = null;
            arrayList.add(obj);
        }
        matrixCursor2.addRow(arrayList);
    }

    public static boolean e() {
        Boolean l6;
        m7a m7a = SearchAbilityImpl.s;
        if (m7a == null || (l6 = m7a.l6("feature_is_support_andes_search", false)) == null) {
            return false;
        }
        return l6.booleanValue();
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x03ce  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x03d7  */
    @Override // com.oplus.aiunit.vision.xka
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.MatrixCursor a(java.lang.String r26, int r27, java.lang.Integer r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.Integer r32) {
        /*
        // Method dump skipped, instructions count: 1068
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ojj.a(java.lang.String, int, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer):android.database.MatrixCursor");
    }

    /* JADX WARNING: Removed duplicated region for block: B:162:0x0610  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x0615 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
        // Method dump skipped, instructions count: 1684
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ojj.d():void");
    }

    @Override // com.oplus.aiunit.vision.xka
    public final void init() {
        Object obj;
        boolean z;
        boolean z2;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new c(this, null), 2, null);
        if (e()) {
            Context context = this.f8086a;
            Uri uri = co5.f2919a;
            Intrinsics.checkNotNullParameter(context, "context");
            boolean z3 = false;
            if (co5.l.compareAndSet(false, true)) {
                try {
                    Result.Companion companion = Result.Companion;
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    co5.e = applicationContext;
                    co5.c cVar = new co5.c(context);
                    Uri uriFor = Settings.Global.getUriFor("debug_gamemode_value");
                    Intrinsics.checkNotNullExpressionValue(uriFor, "getUriFor(...)");
                    et4.a(context, uriFor, false, cVar);
                    co5.d = cVar;
                    co5.b = TextUtils.equals(Settings.Global.getString(context.getContentResolver(), "debug_gamemode_value"), "1");
                    kg8.c("DmpSearchSyncHelper", 3, po5.INSTANCE);
                    kn5 kn5 = co5.f;
                    co5.f fVar = co5.m;
                    kn5.getClass();
                    Intrinsics.checkNotNullParameter(fVar, "listener");
                    kn5.f11796a.add(fVar);
                    mn5 mn5 = co5.g;
                    co5.g gVar = co5.n;
                    mn5.getClass();
                    Intrinsics.checkNotNullParameter(gVar, "listener");
                    mn5.f11796a.add(gVar);
                    bo5 bo5 = co5.h;
                    co5.h hVar = co5.o;
                    bo5.getClass();
                    Intrinsics.checkNotNullParameter(hVar, "listener");
                    bo5.f11796a.add(hVar);
                    ConcurrentHashMap<DataOperationProcessorType, ksd> concurrentHashMap = u35.f10630a;
                    u35.b(DataOperationProcessorType.LOCAL_MEDIA_DIFF, co5.i, false);
                    u35.b(DataOperationProcessorType.OCR_PAGES_DIFF, co5.j, false);
                    u35.b(DataOperationProcessorType.SCAN_LABEL_DIFF, co5.k, false);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    kg8.m("DmpSearchSyncHelper", 3, r0, qo5.INSTANCE);
                }
            }
            if (!e() || !yij.c || !bi8.V()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                Uri uri2 = co5.f2919a;
                co5.c = this.k;
            }
            long currentTimeMillis = System.currentTimeMillis();
            jn5 jn5 = this.e;
            AtomicBoolean atomicBoolean = jn5.c;
            if (atomicBoolean.compareAndSet(false, true)) {
                Context context2 = jn5.f5962a;
                Intrinsics.checkNotNullParameter(context2, "context");
                SearchManager.getInstance().init(context2, new InitConfig(new int[]{1}, new LocalAnalyzerConfigure.Builder().setAsTermDictUseNerDict(true).setFilterStopWord(false).setCutAll(false).build()));
                SearchManager.getInstance().getAnalyzer();
            }
            if (!atomicBoolean.get()) {
                kg8.o("Search.SearchImpl", "[init] dmp init failed, skip AndesPhotoKit init", null);
                z2 = false;
            } else {
                dv0 dv0 = nu0.e.b;
                dv0.getClass();
                Intrinsics.checkNotNullParameter(jn5, "dmpAbility");
                pma pma = dv0.j.f10222a;
                nn5 nn5 = dv0.i;
                nn5.f = pma;
                yzb.g("DmpProxy", "[initEngine] start.");
                nn5.e = jn5;
                SearchManager d2 = jn5.d();
                nn5.f7663a = d2;
                d2.getDmpDictManager();
                nn5.a();
                nn5.e(tt0.d().getSharedPreferences("ANDES_SEARCH_KIT", 0).getFloat("sp_current_sync_ratio", 0.0f));
                StringBuilder sb = new StringBuilder("[init] dmp init costTime:");
                kg8 kg8 = kg8.f6299a;
                xn.c(currentTimeMillis, sb, "Search.SearchImpl", null);
                z2 = true;
            }
            if (z2 && this.d.m) {
                z3 = true;
            }
            kg8.c("Search.SearchImpl", 3, new d(z3, this));
            if (z3) {
                d();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xka
    public final void release() {
        boolean z;
        ev0.j.getClass();
        Context context = null;
        ev0.k = null;
        if (e()) {
            dv0 dv0 = nu0.e.b;
            wbd wbd = dv0.f;
            vda vda = wbd.f11633a;
            if (vda != null) {
                vda.stop();
            }
            vda vda2 = wbd.f11633a;
            if (vda2 != null) {
                vda2.release();
            }
            avd avd = dv0.g;
            aga aga = avd.f2109a;
            if (aga != null) {
                aga.stop();
            }
            aga aga2 = avd.f2109a;
            if (aga2 != null) {
                aga2.release();
            }
            ej8 ej8 = dv0.e;
            ej8.a(null);
            ej8.f3708a = null;
            ej8.b = null;
            sa7.f9821a = null;
            qfb qfb = this.c;
            qfb.getClass();
            e eVar = this.j;
            Intrinsics.checkNotNullParameter(eVar, "listener");
            CopyOnWriteArraySet<qfb.a> copyOnWriteArraySet = qfb.f;
            if (copyOnWriteArraySet != null) {
                copyOnWriteArraySet.remove(eVar);
            }
            CopyOnWriteArraySet<qfb.a> copyOnWriteArraySet2 = qfb.f;
            if (copyOnWriteArraySet2 == null || !copyOnWriteArraySet2.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                qfb.f = null;
            }
            co5.c = null;
            if (co5.l.compareAndSet(true, false)) {
                co5.c cVar = co5.d;
                if (cVar != null) {
                    Context context2 = co5.e;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    } else {
                        context = context2;
                    }
                    et4.b(context, cVar);
                }
                ConcurrentHashMap<DataOperationProcessorType, ksd> concurrentHashMap = u35.f10630a;
                u35.c(DataOperationProcessorType.LOCAL_MEDIA_DIFF, co5.i, false);
                u35.c(DataOperationProcessorType.OCR_PAGES_DIFF, co5.j, false);
                u35.c(DataOperationProcessorType.SCAN_LABEL_DIFF, co5.k, false);
                kn5 kn5 = co5.f;
                co5.f fVar = co5.m;
                kn5.getClass();
                Intrinsics.checkNotNullParameter(fVar, "listener");
                kn5.f11796a.remove(fVar);
                mn5 mn5 = co5.g;
                co5.g gVar = co5.n;
                mn5.getClass();
                Intrinsics.checkNotNullParameter(gVar, "listener");
                mn5.f11796a.remove(gVar);
                bo5 bo5 = co5.h;
                co5.h hVar = co5.o;
                bo5.getClass();
                Intrinsics.checkNotNullParameter(hVar, "listener");
                bo5.f11796a.remove(hVar);
                co5.p.quitSafely();
            }
        }
    }
}
