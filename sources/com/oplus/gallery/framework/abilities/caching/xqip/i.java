package com.oplus.gallery.framework.abilities.caching.xqip;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.a8a;
import com.oplus.aiunit.vision.a8o;
import com.oplus.aiunit.vision.abb;
import com.oplus.aiunit.vision.av2;
import com.oplus.aiunit.vision.b8o;
import com.oplus.aiunit.vision.c8a;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.k7o;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m62;
import com.oplus.aiunit.vision.m8o;
import com.oplus.aiunit.vision.n7o;
import com.oplus.aiunit.vision.n8o;
import com.oplus.aiunit.vision.o62;
import com.oplus.aiunit.vision.o8o;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.s7o;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.t7o;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.u7o;
import com.oplus.aiunit.vision.v7o;
import com.oplus.aiunit.vision.w35;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.z1a;
import com.oplus.channel.client.data.Action;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob;
import com.oplus.gallery.framework.abilities.caching.xqip.h;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;

/* compiled from: XqipCacheManager.kt */
@SourceDebugExtension({"SMAP\nXqipCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipCacheManager.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,409:1\n215#2,2:410\n215#2,2:412\n17#3,6:414\n*S KotlinDebug\n*F\n+ 1 XqipCacheManager.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheManager\n*L\n187#1:410,2\n208#1:412,2\n253#1:414,6\n*E\n"})
/* loaded from: classes9.dex */
public final class i implements g5a.g, c8a, yca {

    /* renamed from: a  reason: collision with root package name */
    public final z1a f14081a;
    public final Context b;
    public final com.oplus.gallery.framework.abilities.data.model.a<qlc> f;
    public final ConcurrentHashMap<String, XqipCacheJob> h;
    public final /* synthetic */ m8o c = new m8o();
    public final Lazy d = LazyKt.lazy(new u7o(this));
    public final AtomicInteger e = new AtomicInteger(0);
    public final Lazy g = LazyKt.lazy(new s7o(this));
    public final ConcurrentHashMap<String, h> i = new ConcurrentHashMap<>();
    public final Lazy j = LazyKt.lazy(new v7o(this));

    /* compiled from: XqipCacheManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14082a;

        static {
            int[] iArr = new int[XqipCacheJob.LoadingStatus.values().length];
            try {
                iArr[XqipCacheJob.LoadingStatus.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XqipCacheJob.LoadingStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14082a = iArr;
        }
    }

    /* compiled from: XqipCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "canLoadXqip XqipDebugUtils.enableXqipCache=false, don't need to load cache.";
        }
    }

    /* compiled from: XqipCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isIgnoreMemLoaded;
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, i iVar) {
            super(0);
            this.$isIgnoreMemLoaded = z;
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "canLoadXqip isLoadAllDiskCache=" + this.$isIgnoreMemLoaded + ", loadAllCacheJob.loadedStatus=" + this.this$0.i().c + ", can load cache.";
        }
    }

    /* compiled from: XqipCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return Action.LIFE_CIRCLE_VALUE_DESTROY;
        }
    }

    /* compiled from: XqipCacheManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheManager$destroy$3", f = "XqipCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nXqipCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipCacheManager.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheManager$destroy$3\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,409:1\n215#2,2:410\n215#2,2:412\n*S KotlinDebug\n*F\n+ 1 XqipCacheManager.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheManager$destroy$3\n*L\n230#1:410,2\n233#1:412,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(i iVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                k7o e = this.this$0.j().e();
                e.getClass();
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new m62(e, null), 3, null);
                for (Map.Entry<String, XqipCacheJob> entry : this.this$0.h.entrySet()) {
                    entry.getValue().b();
                }
                for (Map.Entry<String, h> entry2 : this.this$0.i.entrySet()) {
                    h value = entry2.getValue();
                    com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = value.o.f2100a.get();
                    if (aVar != null) {
                        aVar.unregisterContentChangedListener(value.q);
                    }
                }
                this.this$0.i.clear();
                this.this$0.h.clear();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: XqipCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return Action.LIFE_CIRCLE_VALUE_RESUME;
        }
    }

    /* compiled from: XqipCacheManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheManager$resume$4", f = "XqipCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(i iVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.this$0.i.isEmpty()) {
                    this.this$0.m();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: XqipCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ long $totalCost;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j) {
            super(0);
            this.$totalCost = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startPrepareCache end totalCost=" + this.$totalCost;
        }
    }

    /* compiled from: XqipCacheManager.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.caching.xqip.i$i  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0782i extends Lambda implements Function0<String> {
        final /* synthetic */ av2 $cachePrepareOptions;
        final /* synthetic */ String $cacheToken;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0782i(String str, av2 av2) {
            super(0);
            this.$cacheToken = str;
            this.$cachePrepareOptions = av2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startPrepareCache cacheToken=" + this.$cacheToken + ", cachePrepareOptions=" + this.$cachePrepareOptions;
        }
    }

    /* compiled from: XqipCacheManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheManager$startPrepareCache$2", f = "XqipCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cacheToken;
        int label;
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(i iVar, String str, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = iVar;
            this.$cacheToken = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, this.$cacheToken, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.l(this.$cacheToken);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: XqipCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "stop statusCounter=" + this.this$0.e.get();
        }
    }

    /* compiled from: XqipCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ String $cacheToken;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str) {
            super(0);
            this.$cacheToken = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "stopPrepareCache cacheToken=" + this.$cacheToken;
        }
    }

    public i(Context context, z1a z1a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14081a = z1a;
        this.b = context;
        Bundle bundle = new Bundle();
        bundle.putString("path_str", t1l.k1.toString());
        bundle.putInt(RequestParamConstant.RSP_KEY_MODE, 3);
        bundle.putBoolean("is_positive_order", false);
        Unit unit = Unit.INSTANCE;
        this.f = y45.c(bundle, "/Local/TimelineAlbum");
        ConcurrentHashMap<String, XqipCacheJob> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put(i().f14078a, i());
        this.h = concurrentHashMap;
    }

    @Override // com.oplus.aiunit.vision.c8a
    public final void a(w35 w35) {
        Intrinsics.checkNotNullParameter(w35, "diffValuesSnapshot");
    }

    @Override // com.oplus.aiunit.vision.g5a.g
    public final void b(String str, av2 av2) {
        Intrinsics.checkNotNullParameter(str, "cacheToken");
        Intrinsics.checkNotNullParameter(av2, "cachePrepareOptions");
        kg8.i("XqipCacheManager", new C0782i(str, av2), 2);
        StorageType storageType = av2.d;
        if (!e8k.b(storageType)) {
            ConcurrentHashMap<String, h> concurrentHashMap = this.i;
            if (!concurrentHashMap.containsKey(str)) {
                h hVar = new h(this.f14081a, this, getTaskConfigStrategy().d(this, null), av2);
                concurrentHashMap.put(str, hVar);
                com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = hVar.o.f2100a.get();
                if (aVar != null) {
                    aVar.registerContentChangedListener(hVar.q);
                }
                concurrentHashMap.put(str, hVar);
            }
        }
        if (!e8k.b(storageType)) {
            kg8.i("XqipCacheManager", t7o.INSTANCE, 2);
        } else {
            ConcurrentHashMap<String, XqipCacheJob> concurrentHashMap2 = this.h;
            XqipCacheJob xqipCacheJob = concurrentHashMap2.get(str);
            if (xqipCacheJob != null) {
                xqipCacheJob.b();
                concurrentHashMap2.remove(str);
            }
            concurrentHashMap2.put(str, new XqipCacheJob(str, av2, j(), this.f14081a, this));
        }
        if (av2.e) {
            y41 y41 = y41.f12395a;
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            tfj.p pVar = tfj.f10336a;
            Intrinsics.checkNotNullParameter(dispatchers, "<this>");
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, (ExecutorCoroutineDispatcher) tfj.h.getValue(), null, new j(this, str, null), 2, null);
            return;
        }
        l(str);
    }

    @Override // com.oplus.aiunit.vision.g5a.g
    public final Integer c(int i, String str) {
        h.a aVar;
        Intrinsics.checkNotNullParameter(str, "cacheToken");
        h hVar = this.i.get(str);
        int i2 = 0;
        if (hVar != null) {
            CopyOnWriteArrayList<h.a> copyOnWriteArrayList = hVar.p;
            if (i < copyOnWriteArrayList.size()) {
                aVar = copyOnWriteArrayList.get(i);
            } else {
                aVar = null;
            }
            if (aVar != null) {
                if (aVar.c == 1) {
                    i2 = aVar.b;
                }
                return Integer.valueOf(i2);
            }
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.g5a.g
    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "cacheToken");
        kg8.i("XqipCacheManager", new l(str), 2);
        k(str);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // com.oplus.aiunit.vision.g5a.g
    public final void destroy() {
        th = 0;
        kg8.z("XqipCacheManager", th, d.INSTANCE);
        this.e.getAndSet(0);
        z1a z1a = this.f14081a;
        a8a a8a = (eoa) z1a.c(eoa.class);
        if (a8a != null) {
            try {
                a8a.W3(this);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        a8a = (a8a) z1a.c(a8a.class);
        if (a8a != null) {
            try {
                a8a.f6(this);
                Unit unit2 = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new e(this, th), 3, null);
    }

    @Override // com.oplus.aiunit.vision.c8a
    public final void e(Map<OperationType, List<Pair<ContentValues, ContentValues>>> map, boolean z) {
        Intrinsics.checkNotNullParameter(map, "diffDataMap");
        boolean z2 = false;
        if (h(false)) {
            o8o o8o = (o8o) this.j.getValue();
            o8o.getClass();
            Intrinsics.checkNotNullParameter(map, "batchMap");
            kg8.i("XqipLocalMediaChange", new n8o(map), 2);
            if (o8o.f7943a.e.get() > 0) {
                z2 = true;
            }
            if (z2) {
                ((a8o) o8o.b.getValue()).a(map);
            } else {
                o8o.c.putAll(map);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.g5a.g
    public final Bitmap f(int i, String str, boolean z) {
        h.a aVar;
        Intrinsics.checkNotNullParameter(str, "cacheToken");
        h hVar = this.i.get(str);
        if (hVar == null) {
            return null;
        }
        CopyOnWriteArrayList<h.a> copyOnWriteArrayList = hVar.p;
        if (i < copyOnWriteArrayList.size()) {
            aVar = copyOnWriteArrayList.get(i);
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return j().b(aVar.f14080a, z);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.g5a.g
    public final Bitmap g(abb abb, boolean z) {
        Intrinsics.checkNotNullParameter(abb, "cacheKey");
        return j().b(abb, z);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getAffinities() {
        this.c.getClass();
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getContainer() {
        this.c.getClass();
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getId() {
        this.c.getClass();
        return "XQIP";
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Lifecycle.Event getLifeCycleEvent() {
        return this.c.f7085a;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        this.c.getClass();
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return this.c.getTaskConfigStrategy();
    }

    public final boolean h(boolean z) {
        if (!b8o.f2263a) {
            kg8.i("XqipCacheManager", b.INSTANCE, 2);
            return false;
        } else if (!z && i().c != XqipCacheJob.LoadingStatus.COMPLETED) {
            return false;
        } else {
            kg8.c("XqipCacheManager", 3, new c(z, this));
            return true;
        }
    }

    public final XqipCacheJob i() {
        return (XqipCacheJob) this.g.getValue();
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isChild() {
        this.c.getClass();
        return false;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isInBackground() {
        m8o m8o = this.c;
        m8o.getClass();
        return yca.a.c(m8o);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isInForeground() {
        m8o m8o = this.c;
        m8o.getClass();
        return yca.a.d(m8o);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnDestroy() {
        m8o m8o = this.c;
        m8o.getClass();
        return yca.a.e(m8o);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnPause() {
        m8o m8o = this.c;
        m8o.getClass();
        return yca.a.f(m8o);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnPreload() {
        m8o m8o = this.c;
        m8o.getClass();
        return yca.a.g(m8o);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnStart() {
        m8o m8o = this.c;
        m8o.getClass();
        return yca.a.h(m8o);
    }

    public final n7o j() {
        return (n7o) this.d.getValue();
    }

    public final void k(String str) {
        ConcurrentHashMap<String, XqipCacheJob> concurrentHashMap = this.h;
        XqipCacheJob xqipCacheJob = concurrentHashMap.get(str);
        if (xqipCacheJob != null) {
            xqipCacheJob.b();
        }
        concurrentHashMap.remove(str);
        ConcurrentHashMap<String, h> concurrentHashMap2 = this.i;
        h hVar = concurrentHashMap2.get(str);
        if (hVar != null) {
            com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = hVar.o.f2100a.get();
            if (aVar != null) {
                aVar.unregisterContentChangedListener(hVar.q);
            }
            hVar.p.clear();
        }
        concurrentHashMap2.remove(str);
    }

    public final void l(String str) {
        m();
        if (h(Intrinsics.areEqual(str, "XQIP-ALL-DISK"))) {
            long currentTimeMillis = System.currentTimeMillis();
            h hVar = this.i.get(str);
            if (hVar != null) {
                Intrinsics.checkNotNull(hVar);
                hVar.o(false);
            }
            XqipCacheJob xqipCacheJob = this.h.get(str);
            if (xqipCacheJob != null) {
                xqipCacheJob.a();
            }
            kg8.i("XqipCacheManager", new h(System.currentTimeMillis() - currentTimeMillis), 2);
            return;
        }
        k(str);
    }

    public final void m() {
        if (h(true)) {
            int i = a.f14082a[i().c.ordinal()];
            if (i != 1 && i != 2) {
                i().a();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // com.oplus.aiunit.vision.g5a.g
    public final void resume() {
        th = 0;
        kg8.z("XqipCacheManager", th, f.INSTANCE);
        if (h(true)) {
            this.e.incrementAndGet();
            z1a z1a = this.f14081a;
            a8a a8a = (eoa) z1a.c(eoa.class);
            if (a8a != null) {
                try {
                    a8a.S4(this);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            a8a = (a8a) z1a.c(a8a.class);
            if (a8a != null) {
                try {
                    a8a.v4(this);
                    Unit unit2 = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            j().e().p(true);
            o8o o8o = (o8o) this.j.getValue();
            ConcurrentHashMap<OperationType, List<Pair<ContentValues, ContentValues>>> concurrentHashMap = o8o.c;
            if (true ^ concurrentHashMap.isEmpty()) {
                ((a8o) o8o.b.getValue()).a(MapsKt.toMutableMap(concurrentHashMap));
                concurrentHashMap.clear();
            }
            for (Map.Entry<String, h> entry : this.i.entrySet()) {
                entry.getValue().o(false);
            }
            y41 y41 = y41.f12395a;
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            tfj.p pVar = tfj.f10336a;
            Intrinsics.checkNotNullParameter(dispatchers, "<this>");
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, (ExecutorCoroutineDispatcher) tfj.h.getValue(), null, new g(this, th), 2, null);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // com.oplus.aiunit.vision.g5a.g
    public final void stop() {
        th = 0;
        kg8.z("XqipCacheManager", th, new k(this));
        if (this.e.decrementAndGet() <= 0) {
            eoa eoa = (eoa) this.f14081a.c(eoa.class);
            if (eoa != null) {
                try {
                    eoa.W3(this);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(eoa, th);
                    }
                }
            }
            n7o j2 = j();
            k7o e2 = j2.e();
            e2.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new o62(e2, th), 3, null);
            j2.e().p(false);
            ConcurrentHashMap<String, XqipCacheJob> concurrentHashMap = this.h;
            for (Map.Entry<String, XqipCacheJob> entry : concurrentHashMap.entrySet()) {
                entry.getValue().b();
            }
            i().b();
            concurrentHashMap.clear();
        }
    }
}
