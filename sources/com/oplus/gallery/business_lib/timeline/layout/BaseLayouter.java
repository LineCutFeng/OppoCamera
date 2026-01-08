package com.oplus.gallery.business_lib.timeline.layout;

import android.graphics.Rect;
import androidx.annotation.CheckResult;
import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.bme;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.dbe;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.glb;
import com.oplus.aiunit.vision.is1;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kq1;
import com.oplus.aiunit.vision.lae;
import com.oplus.aiunit.vision.lwh;
import com.oplus.aiunit.vision.mae;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.okd;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tq1;
import com.oplus.aiunit.vision.uq1;
import com.oplus.aiunit.vision.vj5;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.y9e;
import com.oplus.aiunit.vision.z53;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import org.apache.commons.codec.language.Soundex;

/* compiled from: BaseLayouter.kt */
@SourceDebugExtension({"SMAP\nBaseLayouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseLayouter.kt\ncom/oplus/gallery/business_lib/timeline/layout/BaseLayouter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,948:1\n1#2:949\n13309#3,2:950\n*S KotlinDebug\n*F\n+ 1 BaseLayouter.kt\ncom/oplus/gallery/business_lib/timeline/layout/BaseLayouter\n*L\n673#1:950,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseLayouter {
    public static final Lazy<ExecutorCoroutineDispatcher> Q = LazyKt.lazy(a.INSTANCE);
    public int A;
    public int B;
    public int C;
    public boolean E;
    public int H;
    public int I;
    public int J;
    public int K;
    public Job M;
    public boolean O;
    public volatile boolean P;

    /* renamed from: a */
    public final bme f13650a;
    public final CoroutineScope b;
    public final CoroutineDispatcher c;
    public glb d;
    public Pair<Integer, Integer> g;
    public int h;
    public int j;
    public int k;
    public IntRange l;
    public IntRange m;
    public IntRange n;
    public IntRange o;
    public IntRange p;
    public int v;
    public mae w;
    public dbe x;
    public lae y;
    public final String e = "TIMELINE.BaseLayouter";
    public boolean f = true;
    public final ArrayList q = new ArrayList();
    public final ReentrantReadWriteLock r = new ReentrantReadWriteLock();
    public final ArrayList s = new ArrayList();
    public final ReentrantReadWriteLock t = new ReentrantReadWriteLock();
    public final BaseLayouter$itemDecorations$1 u = new BaseLayouter$itemDecorations$1(this);
    public int i;
    public int z = this.i;
    public int D = -10000000;
    public final Rect F = new Rect();
    public final Lazy G = LazyKt.lazy(h.INSTANCE);
    public final ArrayList L = new ArrayList();
    public final ReentrantLock N = new ReentrantLock(true);

    /* compiled from: BaseLayouter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("Layouter", 0));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: BaseLayouter.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $itemIndex;
        final /* synthetic */ int $itemOffset;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.IntRef intRef, int i) {
            super(0);
            this.$itemIndex = intRef;
            this.$itemOffset = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "findFirstVisibleItemIndex, itemIndex = " + this.$itemIndex.element + ", itemOffset = " + this.$itemOffset;
        }
    }

    /* compiled from: BaseLayouter.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.layout.BaseLayouter$layoutAsync$1", f = "BaseLayouter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $height;
        final /* synthetic */ int $width;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BaseLayouter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseLayouter baseLayouter, int i, int i2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = baseLayouter;
            this.$width = i;
            this.$height = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.this$0, this.$width, this.$height, continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BaseLayouter baseLayouter = this.this$0;
                int i = this.$width;
                int i2 = this.$height;
                Lazy<ExecutorCoroutineDispatcher> lazy = BaseLayouter.Q;
                baseLayouter.I(i, i2, false, (CoroutineScope) this.L$0, -1);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseLayouter.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $preUpdateVisibleRange;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ BaseLayouter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(CoroutineScope coroutineScope, boolean z, BaseLayouter baseLayouter) {
            super(0);
            this.$scope = coroutineScope;
            this.$preUpdateVisibleRange = z;
            this.this$0 = baseLayouter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("layoutCompleted scope:");
            sb.append(this.$scope);
            sb.append(" preUpdateVisibleRange:");
            sb.append(this.$preUpdateVisibleRange);
            sb.append(" nodeLayoutParamsAsync.size:");
            return z53.b(this.this$0.L, sb);
        }
    }

    /* compiled from: BaseLayouter.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.layout.BaseLayouter$layoutCompleted$2", f = "BaseLayouter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $anchorItemIndex;
        final /* synthetic */ boolean $preUpdateVisibleRange;
        final /* synthetic */ int $width;
        int label;
        final /* synthetic */ BaseLayouter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseLayouter baseLayouter, int i, int i2, boolean z, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = baseLayouter;
            this.$width = i;
            this.$anchorItemIndex = i2;
            this.$preUpdateVisibleRange = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, this.$width, this.$anchorItemIndex, this.$preUpdateVisibleRange, continuation);
        }

        /* JADX INFO: finally extract failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.N.isLocked()) {
                    kg8.e(this.this$0.v(), "layoutSync: locking, skip", null);
                    return Unit.INSTANCE;
                }
                this.this$0.N.lock();
                BaseLayouter baseLayouter = this.this$0;
                ReentrantReadWriteLock reentrantReadWriteLock = baseLayouter.t;
                ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
                if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                    i = reentrantReadWriteLock.getReadHoldCount();
                } else {
                    i = 0;
                }
                for (int i2 = 0; i2 < i; i2++) {
                    readLock.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                ArrayList arrayList = baseLayouter.s;
                try {
                    arrayList.clear();
                    arrayList.addAll(baseLayouter.L);
                    baseLayouter.u.clear();
                    Unit unit = Unit.INSTANCE;
                    for (int i3 = 0; i3 < i; i3++) {
                        readLock.lock();
                    }
                    writeLock.unlock();
                    BaseLayouter baseLayouter2 = this.this$0;
                    baseLayouter2.h = this.$width;
                    int S = baseLayouter2.S();
                    BaseLayouter baseLayouter3 = this.this$0;
                    int i4 = baseLayouter3.A;
                    if (!baseLayouter3.s.isEmpty()) {
                        BaseLayouter baseLayouter4 = this.this$0;
                        baseLayouter4.M(baseLayouter4.s);
                        BaseLayouter baseLayouter5 = this.this$0;
                        if (baseLayouter5.u()) {
                            obj2 = CollectionsKt.first((List<? extends Object>) this.this$0.s);
                        } else {
                            obj2 = CollectionsKt.last((List<? extends Object>) this.this$0.s);
                        }
                        baseLayouter5.z = ((okd) obj2).g;
                        BaseLayouter baseLayouter6 = this.this$0;
                        IntRange intRange = new IntRange(0, ((okd) CollectionsKt.last((List<? extends Object>) this.this$0.s)).o);
                        baseLayouter6.getClass();
                        Intrinsics.checkNotNullParameter(intRange, "<set-?>");
                        baseLayouter6.l = intRange;
                        BaseLayouter baseLayouter7 = this.this$0;
                        IntRange intRange2 = new IntRange(0, ((okd) CollectionsKt.last((List<? extends Object>) this.this$0.s)).i);
                        baseLayouter7.getClass();
                        Intrinsics.checkNotNullParameter(intRange2, "<set-?>");
                        baseLayouter7.m = intRange2;
                    } else {
                        BaseLayouter baseLayouter8 = this.this$0;
                        baseLayouter8.z = 0;
                        IntRange.Companion companion = IntRange.Companion;
                        IntRange empty = companion.getEMPTY();
                        Intrinsics.checkNotNullParameter(empty, "<set-?>");
                        baseLayouter8.l = empty;
                        BaseLayouter baseLayouter9 = this.this$0;
                        IntRange empty2 = companion.getEMPTY();
                        baseLayouter9.getClass();
                        Intrinsics.checkNotNullParameter(empty2, "<set-?>");
                        baseLayouter9.m = empty2;
                    }
                    int i5 = this.$anchorItemIndex;
                    if (i5 > -1) {
                        BaseLayouter baseLayouter10 = this.this$0;
                        baseLayouter10.N(false, i5, baseLayouter10.F);
                        baseLayouter10.A = ((Number) tgc.f(Integer.valueOf(baseLayouter10.F.centerY() - (baseLayouter10.i / 2)), Integer.valueOf(baseLayouter10.T()), Integer.valueOf(baseLayouter10.S()))).intValue();
                    } else {
                        this.this$0.g(S, i4);
                    }
                    this.this$0.L();
                    if (BaseLayouter.Y(this.this$0, true, 3)) {
                        BaseLayouter baseLayouter11 = this.this$0;
                        mae mae = baseLayouter11.w;
                        if (mae != null) {
                            mae.c(baseLayouter11.d.f4628a, baseLayouter11.n, baseLayouter11.o, baseLayouter11.p, this.$preUpdateVisibleRange);
                        }
                        if (this.$preUpdateVisibleRange) {
                            this.this$0.D = Integer.MAX_VALUE;
                        }
                    }
                    kg8.e(this.this$0.v(), "layoutSync. completed, revert=" + this.this$0.u() + ", itemRange=" + this.this$0.m, null);
                    this.this$0.N.unlock();
                    this.this$0.O = false;
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    for (int i6 = 0; i6 < i; i6++) {
                        readLock.lock();
                    }
                    writeLock.unlock();
                    throw th;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseLayouter.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "layoutSyncInternal. return scope active is false.";
        }
    }

    /* compiled from: BaseLayouter.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $height;
        final /* synthetic */ boolean $preUpdateVisibleRange;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ int $width;
        final /* synthetic */ BaseLayouter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, int i2, CoroutineScope coroutineScope, boolean z, BaseLayouter baseLayouter) {
            super(0);
            this.$width = i;
            this.$height = i2;
            this.$scope = coroutineScope;
            this.$preUpdateVisibleRange = z;
            this.this$0 = baseLayouter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("layoutSyncInternal. size=");
            sb.append(this.$width);
            sb.append(Soundex.SILENT_MARKER);
            sb.append(this.$height);
            sb.append(",isActive=");
            CoroutineScope coroutineScope = this.$scope;
            sb.append(coroutineScope != null ? Boolean.valueOf(CoroutineScopeKt.isActive(coroutineScope)) : null);
            sb.append(" preVisibleRange=");
            sb.append(this.$preUpdateVisibleRange);
            sb.append(" layouter:");
            sb.append(this.this$0);
            return sb.toString();
        }
    }

    /* compiled from: BaseLayouter.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Integer> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(ogj.a(1));
        }
    }

    public BaseLayouter(glb glb, bme bme, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.f13650a = bme;
        this.b = coroutineScope;
        this.c = coroutineDispatcher;
        this.d = glb;
        IntRange.Companion companion = IntRange.Companion;
        this.l = companion.getEMPTY();
        this.m = companion.getEMPTY();
        this.n = companion.getEMPTY();
        this.o = companion.getEMPTY();
        this.p = companion.getEMPTY();
    }

    public static void H(BaseLayouter baseLayouter, int i, int i2, boolean z, int i3, int i4) {
        if ((i4 & 16) != 0) {
            i3 = -1;
        }
        kg8.i(baseLayouter.v(), new tq1(baseLayouter, z), 2);
        if (!baseLayouter.P) {
            Job job = baseLayouter.M;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            baseLayouter.I(i, i2, z, null, i3);
        }
    }

    public static int Q(BaseLayouter baseLayouter, int i) {
        mae mae;
        int intValue = ((Number) tgc.f(Integer.valueOf(baseLayouter.A + i), Integer.valueOf(baseLayouter.T()), Integer.valueOf(baseLayouter.S()))).intValue();
        int i2 = intValue - baseLayouter.A;
        baseLayouter.A = intValue;
        if (!(i2 == 0 || !Y(baseLayouter, false, 7) || (mae = baseLayouter.w) == null)) {
            mae.c(baseLayouter.d.f4628a, baseLayouter.n, baseLayouter.o, baseLayouter.p, false);
        }
        dbe dbe = baseLayouter.x;
        if (dbe != null) {
            dbe.c();
        }
        return i2;
    }

    public static void U(BaseLayouter baseLayouter, int i) {
        mae mae;
        if (i != baseLayouter.A) {
            baseLayouter.A = ((Number) tgc.f(Integer.valueOf(i), Integer.valueOf(baseLayouter.T()), Integer.valueOf(baseLayouter.S()))).intValue();
            if (Y(baseLayouter, false, 7) && (mae = baseLayouter.w) != null) {
                mae.c(baseLayouter.d.f4628a, baseLayouter.n, baseLayouter.o, baseLayouter.p, false);
            }
            dbe dbe = baseLayouter.x;
            if (dbe != null) {
                dbe.c();
            }
        }
    }

    public static /* synthetic */ boolean Y(BaseLayouter baseLayouter, boolean z, int i) {
        int i2;
        ArrayList arrayList;
        if ((i & 1) != 0) {
            i2 = baseLayouter.A;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            arrayList = baseLayouter.s;
        } else {
            arrayList = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return baseLayouter.X(i2, arrayList, z);
    }

    public static /* synthetic */ Pair s(BaseLayouter baseLayouter, int i, int i2, Rect rect, boolean z, boolean z2, int i3) {
        boolean z3;
        boolean z4;
        if ((i3 & 4) != 0) {
            rect = null;
        }
        if ((i3 & 8) != 0) {
            z3 = true;
        } else {
            z3 = z;
        }
        if ((i3 & 32) != 0) {
            z4 = true;
        } else {
            z4 = z2;
        }
        return baseLayouter.r(i, i2, rect, z3, z4);
    }

    public final boolean A(int i) {
        Rect rect = this.F;
        N(true, i, rect);
        if (rect.bottom < 0 || rect.top > this.i) {
            return false;
        }
        return true;
    }

    public final boolean B() {
        if (this.z > this.i - MathKt.roundToInt(x() * ((float) this.I))) {
            return true;
        }
        return false;
    }

    @CheckResult
    public final IntRange C(int i) {
        boolean z;
        ArrayList arrayList = this.s;
        if (i < 0 || i >= arrayList.size()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return IntRange.Companion.getEMPTY();
        }
        okd okd = (okd) arrayList.get(i);
        return new IntRange(okd.h, okd.i);
    }

    @MainThread
    public void D(int i, int i2, boolean z) {
        boolean z2;
        mae mae;
        if (i <= 0 || i2 <= 0) {
            kg8.o(v(), cfi.a("layoutAsync. Invalidate length. width=", i, ", height=", i2), null);
            return;
        }
        int S = S();
        boolean z3 = false;
        if (this.i != i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.i = i2;
        }
        if ((z2 || this.h != i) && c() > 0) {
            z3 = true;
        }
        this.P = z3;
        if (z || this.h != i || this.O) {
            kg8.e(v(), cfi.a("layoutAsync. width=", i, ", height=", i2), null);
            Job job = this.M;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.M = BuildersKt__Builders_commonKt.launch$default(this.b, this.c, null, new c(this, i, i2, null), 2, null);
            return;
        }
        k3c.a(bl2.a("layoutAsync. No change, skipping. width=", i, ", height=", i2, ", forceRefresh="), z, v(), null);
        if (z2) {
            if (u()) {
                this.A = (S() - S) + this.A;
            }
            f();
            if (Y(this, true, 3) && (mae = this.w) != null) {
                mae.c(this.d.f4628a, this.n, this.o, this.p, false);
            }
        }
    }

    public final void E(CoroutineScope coroutineScope, boolean z, int i, int i2) {
        kg8.c(v(), 3, new d(coroutineScope, z, this));
        boolean z2 = false;
        this.P = false;
        if (coroutineScope != null && !CoroutineScopeKt.isActive(coroutineScope)) {
            z2 = true;
        }
        if (!z2) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.b, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new e(this, i, i2, z, null), 2, null);
            return;
        }
        String v = v();
        kg8.K(v, "layoutSync, scope.isActive=" + CoroutineScopeKt.isActive(coroutineScope) + ", return!", null);
    }

    @CheckResult
    public final int F() {
        return this.z + this.j + this.k + 0 + this.C;
    }

    public abstract void G(int i, CoroutineScope coroutineScope);

    /* JADX WARNING: Removed duplicated region for block: B:12:0x001c A[Catch: all -> 0x0139, TRY_LEAVE, TryCatch #2 {, blocks: (B:6:0x0010, B:12:0x001c, B:18:0x002e, B:36:0x007a, B:39:0x009b, B:41:0x00a0, B:43:0x00ad, B:45:0x00b9, B:47:0x00cb, B:48:0x00d0, B:49:0x00f0, B:51:0x00f8, B:53:0x00fc, B:54:0x0109, B:55:0x010e, B:58:0x011c, B:19:0x004a, B:20:0x0052, B:22:0x0056, B:28:0x0063, B:33:0x006e, B:35:0x0074, B:38:0x007e), top: B:65:0x0010 }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void I(int r17, int r18, boolean r19, kotlinx.coroutines.CoroutineScope r20, int r21) {
        /*
        // Method dump skipped, instructions count: 316
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.layout.BaseLayouter.I(int, int, boolean, kotlinx.coroutines.CoroutineScope, int):void");
    }

    @CheckResult
    public final int J(int i) {
        okd o = o(i);
        if (o != null) {
            return o.f8095a;
        }
        return -1;
    }

    public kq1 K(int i) {
        return new kq1();
    }

    public void L() {
        lae lae = this.y;
        if (lae != null) {
            lae.a();
        }
    }

    public final void M(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "nodeList");
        if ((!arrayList.isEmpty()) && bi8.f2380a) {
            kg8.c(v(), 3, new uq1(new IntRange(((okd) CollectionsKt.first((List<? extends Object>) arrayList)).k, ((okd) CollectionsKt.last((List<? extends Object>) arrayList)).l), new IntRange(((okd) CollectionsKt.first((List<? extends Object>) arrayList)).n, ((okd) CollectionsKt.last((List<? extends Object>) arrayList)).o), new IntRange(((okd) CollectionsKt.first((List<? extends Object>) arrayList)).h, ((okd) CollectionsKt.last((List<? extends Object>) arrayList)).i)));
        }
    }

    public abstract void N(boolean z, int i, Rect rect);

    public void O(boolean z, int i, Rect rect) {
        boolean z2;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        ArrayList arrayList = this.s;
        if (i < 0 || i >= arrayList.size()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            okd okd = (okd) arrayList.get(i);
            rect.set(okd.b, okd.c, okd.e, okd.g);
            if (z) {
                rect.offset(0, -this.A);
                return;
            }
            return;
        }
        Intrinsics.checkNotNullParameter(rect, "<this>");
        rect.left = -10000000;
        rect.top = -10000000;
        rect.right = -10000000;
        rect.bottom = -10000000;
    }

    public abstract void P(boolean z, int i, Rect rect);

    public final void R(int i) {
        boolean z;
        IntRange intRange = this.m;
        int first = intRange.getFirst();
        if (i > intRange.getLast() || first > i) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Rect rect = this.F;
            N(false, i, rect);
            int centerY = rect.centerY();
            int i2 = this.i;
            int i3 = this.j;
            U(this, centerY - ((((i2 - i3) - this.k) / 2) + i3));
        }
    }

    @CheckResult
    public final int S() {
        return T() + RangesKt.coerceAtLeast(F() - this.i, 0);
    }

    @CheckResult
    public final int T() {
        return -(this.j + this.C);
    }

    public void V(boolean z) {
        if (this.f != z) {
            this.f = z;
            D(this.h, this.i, true);
        }
    }

    public final void W(int i) {
        this.I = i;
        this.K = i + this.d.g;
    }

    public abstract boolean X(int i, List<okd> list, boolean z);

    public final void a(int i, boolean z) {
        if (z) {
            U(this, i);
        } else {
            Q(this, 0);
        }
    }

    @CheckResult
    public final int b() {
        return w65.k(this.m);
    }

    @CheckResult
    public int c() {
        return this.s.size();
    }

    public int d(int i, glb glb) {
        Intrinsics.checkNotNullParameter(glb, "config");
        int i2 = glb.f;
        int i3 = glb.b;
        return RangesKt.coerceAtLeast((int) ((float) Math.ceil((double) ((((float) (i - ((i3 - 1) * i2))) * 1.0f) / ((float) i3)))), 1);
    }

    @CheckResult
    public int e() {
        boolean z;
        boolean z2;
        Object second = s(this, this.h / 2, this.i / 2, null, false, false, 60).getSecond();
        if (((Number) second).intValue() != -1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            second = null;
        }
        Integer num = (Integer) second;
        if (num != null) {
            return num.intValue();
        }
        int min = Math.min(this.H, this.I);
        vj5[] values = vj5.values();
        for (vj5 vj5 : values) {
            Object second2 = s(this, (this.h / 2) + (vj5.getX() * min), (this.i / 2) + (vj5.getY() * min), null, false, false, 60).getSecond();
            if (((Number) second2).intValue() != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                second2 = null;
            }
            Integer num2 = (Integer) second2;
            if (num2 != null) {
                return num2.intValue();
            }
        }
        kg8.K(v(), "centerItemIndex. can't find item in center add all direction.", null);
        return -1;
    }

    public final int f() {
        int intValue = ((Number) tgc.f(Integer.valueOf(this.A), Integer.valueOf(T()), Integer.valueOf(S()))).intValue();
        int i = intValue - this.A;
        this.A = intValue;
        return i;
    }

    public void g(int i, int i2) {
        if (u()) {
            this.A = (S() - i) + this.A;
            this.B = f() + (S() - i);
            return;
        }
        this.B = f();
    }

    @CheckResult
    public final <T extends kq1> T h(int i) {
        Integer valueOf = Integer.valueOf(i);
        BaseLayouter$itemDecorations$1 baseLayouter$itemDecorations$1 = this.u;
        T t = (T) ((kq1) baseLayouter$itemDecorations$1.get((Object) valueOf));
        if (t == null) {
            t = (T) K(i);
            baseLayouter$itemDecorations$1.put(Integer.valueOf(i), t);
        }
        if (t instanceof kq1) {
            return t;
        }
        return null;
    }

    @CheckResult
    public <T extends is1> T i(int i) {
        boolean z;
        ArrayList arrayList = this.s;
        if (i < 0 || i >= arrayList.size()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            T t = (T) ((okd) arrayList.get(i)).q;
            if (t instanceof is1) {
                return t;
            }
        }
        return null;
    }

    public abstract void j(int i, int i2, boolean z, int i3, y9e y9e);

    public final Pair<Integer, Integer> k() {
        Ref.IntRef intRef = new Ref.IntRef();
        int intValue = ((Number) s(this, 0, 0, null, false, false, 60).getSecond()).intValue();
        intRef.element = intValue;
        if (intValue == -1) {
            intRef.element = this.p.getFirst();
        }
        int i = intRef.element;
        Rect rect = this.F;
        N(false, i, rect);
        int i2 = rect.top - this.A;
        kg8.c(v(), 3, new b(intRef, i2));
        return new Pair<>(Integer.valueOf(intRef.element), Integer.valueOf(i2));
    }

    public List<Integer> l(int i, int i2) {
        return CollectionsKt.emptyList();
    }

    public int m(int i) {
        return -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0020  */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int n(int r7, int r8, int r9) {
        /*
            r6 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r6.t
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            r1 = -1
            if (r7 > r8) goto L_0x0098
            java.util.ArrayList r2 = r6.s
            r3 = 1
            r4 = 0
            if (r7 < 0) goto L_0x001d
            int r5 = r2.size()     // Catch: all -> 0x001a
            if (r7 >= r5) goto L_0x001d
            r5 = r3
            goto L_0x001e
        L_0x001a:
            r6 = move-exception
            goto L_0x0094
        L_0x001d:
            r5 = r4
        L_0x001e:
            if (r5 == 0) goto L_0x0098
            if (r8 < 0) goto L_0x0029
            int r5 = r2.size()     // Catch: all -> 0x001a
            if (r8 >= r5) goto L_0x0029
            r4 = r3
        L_0x0029:
            if (r4 != 0) goto L_0x002c
            goto L_0x0098
        L_0x002c:
            java.lang.Object r4 = r2.get(r7)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x001a
            int r4 = r4.h     // Catch: all -> 0x001a
            if (r9 < r4) goto L_0x0090
            java.lang.Object r4 = r2.get(r8)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x001a
            int r4 = r4.i     // Catch: all -> 0x001a
            if (r9 <= r4) goto L_0x0041
            goto L_0x0090
        L_0x0041:
            if (r7 != r8) goto L_0x0047
            r0.unlock()
            return r7
        L_0x0047:
            int r1 = r8 - r7
            java.lang.Object r4 = r2.get(r7)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x001a
            int r4 = r4.h     // Catch: all -> 0x001a
            int r4 = r9 - r4
            int r4 = r4 * r1
            java.lang.Object r1 = r2.get(r8)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r1 = (com.oplus.aiunit.vision.okd) r1     // Catch: all -> 0x001a
            int r1 = r1.i     // Catch: all -> 0x001a
            java.lang.Object r5 = r2.get(r7)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r5 = (com.oplus.aiunit.vision.okd) r5     // Catch: all -> 0x001a
            int r5 = r5.h     // Catch: all -> 0x001a
            int r1 = r1 - r5
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r3)     // Catch: all -> 0x001a
            int r4 = r4 / r1
            int r4 = r4 + r7
            java.lang.Object r1 = r2.get(r4)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r1 = (com.oplus.aiunit.vision.okd) r1     // Catch: all -> 0x001a
            int r1 = r1.i     // Catch: all -> 0x001a
            if (r9 <= r1) goto L_0x007c
            int r4 = r4 + 1
            int r4 = r6.n(r4, r8, r9)     // Catch: all -> 0x001a
            goto L_0x008c
        L_0x007c:
            java.lang.Object r8 = r2.get(r4)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r8 = (com.oplus.aiunit.vision.okd) r8     // Catch: all -> 0x001a
            int r8 = r8.h     // Catch: all -> 0x001a
            if (r9 >= r8) goto L_0x008c
            int r4 = r4 + -1
            int r4 = r6.n(r7, r4, r9)     // Catch: all -> 0x001a
        L_0x008c:
            r0.unlock()
            return r4
        L_0x0090:
            r0.unlock()
            return r1
        L_0x0094:
            r0.unlock()
            throw r6
        L_0x0098:
            r0.unlock()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.layout.BaseLayouter.n(int, int, int):int");
    }

    public final okd o(int i) {
        boolean z;
        okd okd;
        boolean z2;
        ReentrantReadWriteLock.ReadLock readLock = this.t.readLock();
        readLock.lock();
        ArrayList arrayList = this.s;
        try {
            int size = arrayList.size();
            int i2 = this.v;
            boolean z3 = true;
            if (i2 < 0 || i2 >= size) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                okd okd2 = (okd) arrayList.get(i2);
                int i3 = okd2.h;
                if (i > okd2.i || i3 > i) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    return okd2;
                }
            }
            this.v = n(0, arrayList.size() - 1, i);
            int size2 = arrayList.size();
            int i4 = this.v;
            if (i4 < 0 || i4 >= size2) {
                z3 = false;
            }
            if (z3) {
                okd = (okd) arrayList.get(i4);
            } else {
                okd = null;
            }
            return okd;
        } finally {
            readLock.unlock();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0020  */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int p(int r8, int r9, int r10) {
        /*
            r7 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r7.t
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            r1 = -1
            if (r8 > r9) goto L_0x009a
            java.util.ArrayList r2 = r7.s
            r3 = 1
            r4 = 0
            if (r8 < 0) goto L_0x001d
            int r5 = r2.size()     // Catch: all -> 0x001a
            if (r8 >= r5) goto L_0x001d
            r5 = r3
            goto L_0x001e
        L_0x001a:
            r7 = move-exception
            goto L_0x0096
        L_0x001d:
            r5 = r4
        L_0x001e:
            if (r5 == 0) goto L_0x009a
            if (r9 < 0) goto L_0x0029
            int r5 = r2.size()     // Catch: all -> 0x001a
            if (r9 >= r5) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            r3 = r4
        L_0x002a:
            if (r3 != 0) goto L_0x002d
            goto L_0x009a
        L_0x002d:
            java.lang.Object r3 = r2.get(r8)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r3 = (com.oplus.aiunit.vision.okd) r3     // Catch: all -> 0x001a
            int r3 = r3.c     // Catch: all -> 0x001a
            if (r10 < r3) goto L_0x0092
            java.lang.Object r3 = r2.get(r9)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r3 = (com.oplus.aiunit.vision.okd) r3     // Catch: all -> 0x001a
            int r3 = r3.g     // Catch: all -> 0x001a
            if (r10 < r3) goto L_0x0042
            goto L_0x0092
        L_0x0042:
            if (r8 != r9) goto L_0x0048
            r0.unlock()
            return r8
        L_0x0048:
            float r1 = (float) r8
            int r3 = r9 - r8
            float r3 = (float) r3
            java.lang.Object r4 = r2.get(r8)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x001a
            int r4 = r4.c     // Catch: all -> 0x001a
            int r4 = r10 - r4
            float r4 = (float) r4     // Catch: all -> 0x001a
            java.lang.Object r5 = r2.get(r9)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r5 = (com.oplus.aiunit.vision.okd) r5     // Catch: all -> 0x001a
            int r5 = r5.g     // Catch: all -> 0x001a
            java.lang.Object r6 = r2.get(r8)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r6 = (com.oplus.aiunit.vision.okd) r6     // Catch: all -> 0x001a
            int r6 = r6.c     // Catch: all -> 0x001a
            int r5 = r5 - r6
            float r5 = (float) r5     // Catch: all -> 0x001a
            float r4 = r4 / r5
            float r4 = r4 * r3
            float r4 = r4 + r1
            int r1 = (int) r4     // Catch: all -> 0x001a
            java.lang.Object r3 = r2.get(r1)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r3 = (com.oplus.aiunit.vision.okd) r3     // Catch: all -> 0x001a
            int r3 = r3.g     // Catch: all -> 0x001a
            if (r10 < r3) goto L_0x007e
            int r1 = r1 + 1
            int r1 = r7.p(r1, r9, r10)     // Catch: all -> 0x001a
            goto L_0x008e
        L_0x007e:
            java.lang.Object r9 = r2.get(r1)     // Catch: all -> 0x001a
            com.oplus.aiunit.vision.okd r9 = (com.oplus.aiunit.vision.okd) r9     // Catch: all -> 0x001a
            int r9 = r9.c     // Catch: all -> 0x001a
            if (r10 >= r9) goto L_0x008e
            int r1 = r1 + -1
            int r1 = r7.p(r8, r1, r10)     // Catch: all -> 0x001a
        L_0x008e:
            r0.unlock()
            return r1
        L_0x0092:
            r0.unlock()
            return r1
        L_0x0096:
            r0.unlock()
            throw r7
        L_0x009a:
            r0.unlock()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.layout.BaseLayouter.p(int, int, int):int");
    }

    public final int q(int i) {
        return p(0, this.s.size() - 1, i);
    }

    public abstract Pair r(int i, int i2, Rect rect, boolean z, boolean z2);

    public final int t() {
        return ((Number) this.G.getValue()).intValue();
    }

    public boolean u() {
        return this.f;
    }

    public String v() {
        return this.e;
    }

    public final gam w(int i) {
        ReentrantReadWriteLock.ReadLock readLock = this.r.readLock();
        readLock.lock();
        try {
            return (gam) CollectionsKt.getOrNull(this.q, i);
        } finally {
            readLock.unlock();
        }
    }

    public float x() {
        return 2.0f;
    }

    @CheckResult
    public final boolean y() {
        if (this.A == S()) {
            return true;
        }
        return false;
    }

    @CheckResult
    public final boolean z() {
        if (this.A == T()) {
            return true;
        }
        return false;
    }
}
