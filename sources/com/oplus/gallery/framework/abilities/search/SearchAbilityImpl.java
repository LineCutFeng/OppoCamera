package com.oplus.gallery.framework.abilities.search;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import com.oplus.aiunit.vision.a2a;
import com.oplus.aiunit.vision.aai;
import com.oplus.aiunit.vision.amj;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bjj;
import com.oplus.aiunit.vision.ec5;
import com.oplus.aiunit.vision.et4;
import com.oplus.aiunit.vision.fl;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.hs;
import com.oplus.aiunit.vision.hw8;
import com.oplus.aiunit.vision.hwh;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l5a;
import com.oplus.aiunit.vision.m7a;
import com.oplus.aiunit.vision.mfb;
import com.oplus.aiunit.vision.n5a;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.nt7;
import com.oplus.aiunit.vision.nw8;
import com.oplus.aiunit.vision.ojj;
import com.oplus.aiunit.vision.pib;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.q65;
import com.oplus.aiunit.vision.qfb;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qzj;
import com.oplus.aiunit.vision.r65;
import com.oplus.aiunit.vision.rfb;
import com.oplus.aiunit.vision.s0m;
import com.oplus.aiunit.vision.t5o;
import com.oplus.aiunit.vision.tjb;
import com.oplus.aiunit.vision.uda;
import com.oplus.aiunit.vision.umj;
import com.oplus.aiunit.vision.v48;
import com.oplus.aiunit.vision.va3;
import com.oplus.aiunit.vision.vgi;
import com.oplus.aiunit.vision.vhj;
import com.oplus.aiunit.vision.vjb;
import com.oplus.aiunit.vision.whj;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.xgi;
import com.oplus.aiunit.vision.xij;
import com.oplus.aiunit.vision.xka;
import com.oplus.aiunit.vision.xxb;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.yka;
import com.oplus.aiunit.vision.z1a;
import com.oplus.aiunit.vision.zfa;
import com.oplus.aiunit.vision.zhj;
import com.oplus.aiunit.vision.zt4;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.framework.datatmp.R$array;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import net.sqlcipher.database.SQLiteDatabase;

/* compiled from: SearchAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class SearchAbilityImpl extends fl implements yka {
    public static m7a s;
    public static uda t;
    public static zfa u;
    public static l5a v;
    public final Context b;
    public boolean n;
    public String o;
    public boolean q;
    public final SearchAbilityImpl c = this;
    public final vjb d = new vjb();
    public final nt7 e = new nt7();
    public final Lazy f = LazyKt.lazy(new a(this));
    public final Lazy g = LazyKt.lazy(new e(this));
    public final Lazy h = LazyKt.lazy(new h(this));
    public final Lazy i = LazyKt.lazy(new i(this));
    public final Lazy j = LazyKt.lazy(new b(this));
    public final Lazy k = LazyKt.lazy(new g(this));
    public volatile boolean l = true;
    public final Object m = new Object();
    public final Lazy p = LazyKt.lazy(k.INSTANCE);
    public final SearchAbilityImpl$localeChangeBroadcastReceiver$1 r = new SearchAbilityImpl$localeChangeBroadcastReceiver$1(this);

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<hw8> {
        final /* synthetic */ SearchAbilityImpl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SearchAbilityImpl searchAbilityImpl) {
            super(0);
            this.this$0 = searchAbilityImpl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final hw8 invoke() {
            return new hw8(this.this$0.b);
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ojj> {
        final /* synthetic */ SearchAbilityImpl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SearchAbilityImpl searchAbilityImpl) {
            super(0);
            this.this$0 = searchAbilityImpl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ojj invoke() {
            SearchAbilityImpl searchAbilityImpl = this.this$0;
            return new ojj(searchAbilityImpl.b, searchAbilityImpl.e, searchAbilityImpl.a1());
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $delayTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$delayTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initData] start initData, delayTime:" + this.$delayTime;
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("initData, cost time: ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<qfb> {
        final /* synthetic */ SearchAbilityImpl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SearchAbilityImpl searchAbilityImpl) {
            super(0);
            this.this$0 = searchAbilityImpl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final qfb invoke() {
            SearchAbilityImpl searchAbilityImpl = this.this$0;
            return new qfb(searchAbilityImpl.b, searchAbilityImpl.Y0(), this.this$0.e);
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.search.SearchAbilityImpl$notifyDataDirty$1", f = "SearchAbilityImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        int label;
        final /* synthetic */ SearchAbilityImpl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SearchAbilityImpl searchAbilityImpl, Uri uri, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = searchAbilityImpl;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, this.$uri, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.b.getContentResolver().notifyChange(this.$uri, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<aai> {
        final /* synthetic */ SearchAbilityImpl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SearchAbilityImpl searchAbilityImpl) {
            super(0);
            this.this$0 = searchAbilityImpl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final aai invoke() {
            qfb a1 = this.this$0.a1();
            xgi xgi = (xgi) this.this$0.h.getValue();
            hw8 Y0 = this.this$0.Y0();
            SearchAbilityImpl searchAbilityImpl = this.this$0;
            return new aai(a1, xgi, Y0, searchAbilityImpl.d, searchAbilityImpl.e, (xka) searchAbilityImpl.j.getValue());
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<xgi> {
        final /* synthetic */ SearchAbilityImpl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SearchAbilityImpl searchAbilityImpl) {
            super(0);
            this.this$0 = searchAbilityImpl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xgi invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new xgi(context, this.this$0.Y0(), this.this$0.d);
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<bjj> {
        final /* synthetic */ SearchAbilityImpl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(SearchAbilityImpl searchAbilityImpl) {
            super(0);
            this.this$0 = searchAbilityImpl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final bjj invoke() {
            return new bjj(this.this$0.a1(), (xgi) this.this$0.h.getValue());
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.search.SearchAbilityImpl$updateConfig$1", f = "SearchAbilityImpl.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SearchAbilityImpl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(SearchAbilityImpl searchAbilityImpl, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = searchAbilityImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ((xka) this.this$0.j.getValue()).init();
                nw8 nw8 = this.this$0.Y0().b;
                if (nw8 != null) {
                    z = nw8.f();
                } else {
                    z = false;
                }
                if (z) {
                    nw8 nw82 = this.this$0.Y0().b;
                    if (nw82 != null) {
                        nw82.a();
                    }
                    this.this$0.a1().d.c = null;
                    bjj bjj = (bjj) this.this$0.i.getValue();
                    Uri uri = amj.n;
                    Intrinsics.checkNotNullExpressionValue(uri, "LOCALE_CHANGE_RECOMMEND_UPDATING_URI");
                    bjj.getClass();
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    bjj.f.add(uri);
                    hw8.d(this.this$0.Y0().f5249a);
                    Context context = this.this$0.b;
                    if (context != null) {
                        Resources resources = context.getResources();
                        v48.U = new r65.a(R$array.model_this_year, resources);
                        v48.T = new r65.a(R$array.model_last_year, resources);
                        int i2 = R$array.model_previous_year;
                        v48.S = new r65.a(i2, resources);
                        v48.V = new r65.a(R$array.model_this_day, resources);
                        v48.W = new r65.a(R$array.model_recent, resources);
                        v48.h0 = new r65.a[]{v48.S, v48.T, v48.U, v48.V, v48.W};
                        v48.X = new r65.a(R$array.model_morning_six_to_nine, resources);
                        v48.Y = new r65.a(R$array.model_morning_nine_to_twelve, resources);
                        v48.S = new r65.a(i2, resources);
                        v48.Z = new r65.a(R$array.model_noon, resources);
                        v48.a0 = new r65.a(R$array.model_afternoon, resources);
                        v48.b0 = new r65.a(R$array.model_night, resources);
                        v48.c0 = new r65.a(R$array.model_at_night, resources);
                        r65.a aVar = new r65.a(R$array.model_early_morning, resources);
                        v48.d0 = aVar;
                        v48.e0 = new r65.a[]{v48.X, v48.Y, v48.Z, v48.a0, v48.b0, v48.c0, aVar};
                    }
                    Context context2 = this.this$0.b;
                    if (context2 != null) {
                        Resources resources2 = context2.getResources();
                        va3.z = new r65.a(R$array.model_this_year, resources2);
                        va3.A = new r65.a(R$array.model_last_year, resources2);
                        int i3 = R$array.model_previous_year;
                        va3.B = new r65.a(i3, resources2);
                        va3.D = new r65.a(R$array.model_cn_last_month, resources2);
                        va3.C = new r65.a(R$array.model_cn_this_month, resources2);
                        va3.F = new r65.a(R$array.model_cn_last_week, resources2);
                        va3.E = new r65.a(R$array.model_cn_this_week, resources2);
                        va3.I = new r65.a(R$array.model_cn_previous_day, resources2);
                        va3.H = new r65.a(R$array.model_cn_last_day, resources2);
                        va3.G = new r65.a(R$array.model_cn_this_day, resources2);
                        r65.a aVar2 = new r65.a(R$array.model_recent, resources2);
                        va3.Q = aVar2;
                        va3.V = new r65.a[]{va3.B, va3.A, va3.z, va3.D, va3.C, va3.F, va3.E, va3.I, va3.H, va3.G, aVar2};
                        va3.J = new r65.a(R$array.model_morning_six_to_nine, resources2);
                        va3.K = new r65.a(R$array.model_morning_nine_to_twelve, resources2);
                        va3.B = new r65.a(i3, resources2);
                        va3.L = new r65.a(R$array.model_noon, resources2);
                        va3.M = new r65.a(R$array.model_afternoon, resources2);
                        va3.N = new r65.a(R$array.model_night, resources2);
                        va3.O = new r65.a(R$array.model_at_night, resources2);
                        r65.a aVar3 = new r65.a(R$array.model_early_morning, resources2);
                        va3.P = aVar3;
                        va3.R = new r65.a[]{va3.J, va3.K, va3.L, va3.M, va3.N, va3.O, aVar3};
                    }
                }
                vgi vgi = ((xgi) this.this$0.h.getValue()).d;
                vgi.d = vgi.b(null, vgi.d);
                rfb.a();
                this.label = 1;
                if (DelayKt.delay(1000, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            SearchAbilityImpl searchAbilityImpl = this.this$0;
            Context context3 = searchAbilityImpl.b;
            String locale = xxb.a(context3).toString();
            Intrinsics.checkNotNullExpressionValue(locale, "toString(...)");
            if (!Intrinsics.areEqual(locale, searchAbilityImpl.o)) {
                searchAbilityImpl.o = locale;
                tjb.f().j(context3, true);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<ec5> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ec5 invoke() {
            hwh hwh = new hwh(new s0m("searchThr", 0, 14));
            ec5 ec5 = new ec5("search", 2, hwh.c, hwh);
            ((qzj) hwh.d.getValue()).e(ec5);
            return ec5;
        }
    }

    public SearchAbilityImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        if (bi8.V()) {
            kg8.e("Search.SearchAbilityImpl", "[onLoad]", null);
        }
        AppAbilityBrokerImpl appAbilityBrokerImpl = (AppAbilityBrokerImpl) z1a;
        s = (m7a) appAbilityBrokerImpl.c(m7a.class);
        t = (uda) appAbilityBrokerImpl.c(uda.class);
        u = (zfa) appAbilityBrokerImpl.c(zfa.class);
        l5a l5a = (l5a) appAbilityBrokerImpl.c(l5a.class);
        v = l5a;
        if (l5a != null) {
            l5a.r5((n5a) appAbilityBrokerImpl.c(n5a.class));
        }
    }

    @Override // com.oplus.aiunit.vision.yka
    public final void H0(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new f(this, uri, null), 2, null);
    }

    public final void L1() {
        if (!this.n) {
            bjj bjj = (bjj) this.i.getValue();
            bjj.getClass();
            Context context = this.b;
            Intrinsics.checkNotNullParameter(context, "context");
            if (!bjj.e) {
                kg8.E("Search.SearchContentObserver", "[register] register media provider content observer");
                bjj.e = true;
                Uri uri = amj.d;
                Intrinsics.checkNotNullExpressionValue(uri, "LOCAL_IMAGE_URI");
                et4.a(context, uri, true, bjj);
                Uri uri2 = amj.e;
                Intrinsics.checkNotNullExpressionValue(uri2, "LOCAL_VIDEO_URI");
                et4.a(context, uri2, true, bjj);
                Uri uri3 = amj.c;
                Intrinsics.checkNotNullExpressionValue(uri3, "LOCAL_FACE_URI");
                et4.a(context, uri3, true, bjj);
                Uri uri4 = amj.b;
                Intrinsics.checkNotNullExpressionValue(uri4, "LOCAL_LABEL_URI");
                et4.a(context, uri4, true, bjj);
                Uri uri5 = amj.g;
                Intrinsics.checkNotNullExpressionValue(uri5, "BACKGROUND_COLLECT_URI");
                et4.a(context, uri5, true, bjj);
                Uri uri6 = amj.h;
                Intrinsics.checkNotNullExpressionValue(uri6, "LOCAL_MEMORIES_URI");
                et4.a(context, uri6, true, bjj);
                Uri uri7 = amj.i;
                Intrinsics.checkNotNullExpressionValue(uri7, "LOCAL_ALBUM_NAME_URI");
                et4.a(context, uri7, true, bjj);
                Uri uri8 = amj.n;
                Intrinsics.checkNotNullExpressionValue(uri8, "LOCALE_CHANGE_RECOMMEND_UPDATING_URI");
                et4.a(context, uri8, true, bjj);
            }
        }
    }

    public final hw8 Y0() {
        return (hw8) this.f.getValue();
    }

    public final qfb a1() {
        return (qfb) this.g.getValue();
    }

    @Override // com.oplus.aiunit.vision.yka
    public final void h4() {
        fw4.b(y41.f12395a, new zhj(this));
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.oplus.aiunit.vision.o9i] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.oplus.aiunit.vision.xka] */
    /* JADX WARN: Type inference failed for: r0v21, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r2v19, types: [com.oplus.aiunit.vision.ghi] */
    /* JADX WARN: Type inference failed for: r2v20, types: [com.oplus.aiunit.vision.dhi] */
    /* JADX WARN: Type inference failed for: r2v21, types: [com.oplus.aiunit.vision.zgi] */
    /* JADX WARN: Type inference failed for: r2v22, types: [com.oplus.aiunit.vision.fhi] */
    /* JADX WARN: Type inference failed for: r2v23, types: [com.oplus.aiunit.vision.chi] */
    /* JADX WARN: Type inference failed for: r2v24, types: [com.oplus.aiunit.vision.ygi] */
    /* JADX WARN: Type inference failed for: r2v25, types: [com.oplus.aiunit.vision.ehi] */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.oplus.aiunit.vision.ihi] */
    /* JADX WARN: Type inference failed for: r2v27, types: [com.oplus.aiunit.vision.hhi] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0346  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x037a  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x03a3  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x03a5  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x03a9  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x03db  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x03dd  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x03e0  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x03e2  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x040a  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x040c  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0410  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x047c  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x0486  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0489 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x0452 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:220:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x011a  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.aiunit.vision.yka
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.Cursor o8(com.oplus.aiunit.vision.fbi r18) {
        /*
        // Method dump skipped, instructions count: 1177
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.search.SearchAbilityImpl.o8(com.oplus.aiunit.vision.fbi):android.database.Cursor");
    }

    public final void q1(long j2) {
        kg8.c("Search.SearchAbilityImpl", 3, new c(j2));
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.m) {
            if (!this.l) {
                kg8.K("Search.SearchAbilityImpl", "initData, data is initialized, return", null);
            } else {
                if (j2 > 0) {
                    try {
                        Thread.sleep(j2);
                    } catch (InterruptedException e2) {
                        kg8.o("Search.SearchAbilityImpl", "[initData] ", e2);
                    }
                }
                qi8.d("Search.SearchAbilityImpl-" + j2 + ".init");
                ((xka) this.j.getValue()).init();
                Pattern pattern = xij.f12138a;
                xij.f = ps7.d();
                kg8.e("SearchCommonUtils", "initSearchFeature, sRegion is " + xij.f, null);
                rfb.a();
                L1();
                Uri uri = amj.g;
                Intrinsics.checkNotNullExpressionValue(uri, "BACKGROUND_COLLECT_URI");
                H0(uri);
                hw8.d(Y0().f5249a);
                ((t5o) this.p.getValue()).j(new vhj(this));
                ((t5o) this.p.getValue()).j(new whj(this));
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction((String) y11.a.c.getValue());
                intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
                nf2 nf2 = nf2.f7573a;
                Context context = this.b;
                SearchAbilityImpl$localeChangeBroadcastReceiver$1 searchAbilityImpl$localeChangeBroadcastReceiver$1 = this.r;
                nf2.getClass();
                nf2.e(context, searchAbilityImpl$localeChangeBroadcastReceiver$1, intentFilter);
                this.q = true;
                qi8.g();
                this.l = false;
            }
            Unit unit = Unit.INSTANCE;
        }
        kg8.c("Search.SearchAbilityImpl", 3, new d(currentTimeMillis));
    }

    @Override // com.oplus.aiunit.vision.yka
    public final void release() {
        this.e.c();
        vgi vgi = ((xgi) this.h.getValue()).d;
        yfa.c(vgi.f11254a, vgi.b, vgi.c, vgi.d, vgi.e, vgi.f, vgi.h, vgi.g);
        mfb mfb = a1().d;
        mfb.f7161a = null;
        mfb.b = null;
        mfb.c = null;
        mfb.d = null;
        ConcurrentHashMap<Integer, String> concurrentHashMap = mfb.g;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        mfb.g = null;
        ConcurrentHashMap<Integer, List<String>> concurrentHashMap2 = mfb.h;
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.clear();
        }
        mfb.h = null;
        ConcurrentHashMap<Integer, HashSet<Integer>> concurrentHashMap3 = mfb.i;
        if (concurrentHashMap3 != null) {
            concurrentHashMap3.clear();
        }
        mfb.i = null;
        ConcurrentHashMap<String, q65> concurrentHashMap4 = mfb.j;
        if (concurrentHashMap4 != null) {
            concurrentHashMap4.clear();
        }
        mfb.j = null;
        mfb.k = null;
        mfb.l = null;
        mfb.f = null;
        mfb.e = null;
        if (this.q) {
            nf2 nf2 = nf2.f7573a;
            Context context = this.b;
            SearchAbilityImpl$localeChangeBroadcastReceiver$1 searchAbilityImpl$localeChangeBroadcastReceiver$1 = this.r;
            nf2.getClass();
            nf2.i(context, searchAbilityImpl$localeChangeBroadcastReceiver$1);
        }
        bjj bjj = (bjj) this.i.getValue();
        bjj.getClass();
        Context context2 = this.b;
        Intrinsics.checkNotNullParameter(context2, "context");
        if (bjj.e) {
            kg8.E("Search.SearchContentObserver", "[unregister] unregister media provider content observer");
            bjj.e = false;
            et4.b(context2, bjj);
        }
        SQLiteDatabase sQLiteDatabase = pib.b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
        pib.b = null;
        umj.c.clear();
        kg8.b("LabelGraphSearchAbility", 3, "closeCVGraph");
        hs.f5191a.clear();
        ((xka) this.j.getValue()).release();
        this.n = true;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        if (bi8.V()) {
            kg8.e("Search.SearchAbilityImpl", "[onUnload]", null);
        }
        m7a m7a = s;
        if (m7a != null) {
            m7a.close();
        }
        s = null;
        uda uda = t;
        if (uda != null) {
            uda.close();
        }
        t = null;
        zfa zfa = u;
        if (zfa != null) {
            zfa.close();
        }
        u = null;
        l5a l5a = v;
        if (l5a != null) {
            l5a.close();
        }
        v = null;
    }

    @Override // com.oplus.aiunit.vision.yka
    public final void t4(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        if (this.l) {
            kg8.K("Search.SearchAbilityImpl", "updateConfig, skip in cold launch", null);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new j(this, null), 2, null);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
