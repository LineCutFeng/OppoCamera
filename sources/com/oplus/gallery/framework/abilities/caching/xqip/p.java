package com.oplus.gallery.framework.abilities.caching.xqip;

import com.oplus.aiunit.vision.av2;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.n7o;
import com.oplus.aiunit.vision.p8o;
import com.oplus.aiunit.vision.q8o;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rxi;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.w7o;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.yu2;
import com.oplus.aiunit.vision.z1a;
import com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheDataLoader;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: XqipCacheProcessor.kt */
@SourceDebugExtension({"SMAP\nXqipCacheProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipCacheProcessor.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipMemoryCacheProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,825:1\n1864#2,3:826\n*S KotlinDebug\n*F\n+ 1 XqipCacheProcessor.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipMemoryCacheProcessor\n*L\n439#1:826,3\n*E\n"})
/* loaded from: classes9.dex */
public final class p extends a {
    public final av2 c;
    public final z1a d;
    public final AtomicBoolean e = new AtomicBoolean(false);

    /* compiled from: XqipCacheProcessor.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.caching.xqip.XqipMemoryCacheProcessor$getLoadingRange$dataResult$1$1", f = "XqipCacheProcessor.kt", i = {}, l = {456}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super XqipCacheDataLoader.a>, Object> {
        final /* synthetic */ XqipCacheDataLoader $xqipCountLoader;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(XqipCacheDataLoader xqipCacheDataLoader, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$xqipCountLoader = xqipCacheDataLoader;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$xqipCountLoader, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CompletableDeferred<XqipCacheDataLoader.a> completableDeferred = this.$xqipCountLoader.p;
                this.label = 1;
                obj = completableDeferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super XqipCacheDataLoader.a> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: XqipCacheProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getLoadingRange fail, error=" + this.$it;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p(av2 av2, n7o n7o, z1a z1a, yca yca) {
        super(yca);
        Intrinsics.checkNotNullParameter(av2, "cachePrepareOptions");
        Intrinsics.checkNotNullParameter(n7o, "xqipCache");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        this.c = av2;
        this.d = z1a;
    }

    @Override // com.oplus.aiunit.vision.x7o
    public final void a() {
        this.e.set(true);
    }

    @Override // com.oplus.aiunit.vision.x7o
    public final boolean b() {
        boolean z;
        this.e.set(false);
        z1a z1a = this.d;
        dka dka = (dka) z1a.c(dka.class);
        if (dka != null) {
            try {
                eoa eoa = (eoa) z1a.c(eoa.class);
                th = null;
                if (eoa != null) {
                    IntRange f = f(eoa);
                    if (w65.k(f) <= a.b) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        kg8.i("XqipMemoryCacheProcessor", new p8o(f), 2);
                        AutoCloseableKt.closeFinally(eoa, th);
                        return false;
                    }
                    e(eoa, dka, f);
                    Unit unit = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(eoa, th);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(dka, th);
                }
            }
        }
        return true;
    }

    public final void e(eoa eoa, dka dka, IntRange intRange) {
        Object obj;
        int first = intRange.getFirst();
        while (!this.e.get() && a.c() && first < intRange.getLast()) {
            XqipCacheDataLoader.LoadType loadType = XqipCacheDataLoader.LoadType.MEDIAITEM;
            av2 av2 = this.c;
            int i = first + 500;
            XqipCacheDataLoader d = d(loadType, new av2(av2.f2100a, new IntRange(first, i), null, av2.d, av2.e, 4));
            eoa.D2(d);
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl((XqipCacheDataLoader.a) BuildersKt__BuildersKt.runBlocking$default(null, new q(d, null), 1, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.i("XqipMemoryCacheProcessor", new q8o(r4), 2);
            }
            XqipCacheDataLoader.a aVar = new XqipCacheDataLoader.a(0, null, null, 7);
            boolean r3 = Result.m105isFailureimpl(obj);
            XqipCacheDataLoader.a aVar2 = obj;
            if (r3) {
                aVar2 = aVar;
            }
            int i2 = 0;
            for (Object obj2 : ((XqipCacheDataLoader.a) aVar2).b) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                w7o w7o = w7o.f11595a;
                rxi rxi = new rxi(m6m.d(0), 0, 0, null, null, null, 62);
                yu2.c cVar = yu2.c.b;
                Intrinsics.checkNotNullParameter(cVar, "<set-?>");
                rxi.g = cVar;
                Unit unit = Unit.INSTANCE;
                w7o.getClass();
                w7o.b(dka, (qlc) obj2, rxi);
                i2 = i3;
            }
            first = i;
        }
    }

    public final IntRange f(eoa eoa) {
        XqipCacheDataLoader.a aVar;
        XqipCacheDataLoader.LoadType loadType = XqipCacheDataLoader.LoadType.COUNT;
        av2 av2 = this.c;
        XqipCacheDataLoader d = d(loadType, av2);
        eoa.D2(d);
        try {
            Result.Companion companion = Result.Companion;
            aVar = Result.m99constructorimpl((XqipCacheDataLoader.a) BuildersKt__BuildersKt.runBlocking$default(null, new a(d, null), 1, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            aVar = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(aVar);
        if (r0 != null) {
            kg8.i("XqipMemoryCacheProcessor", new b(r0), 2);
        }
        XqipCacheDataLoader.a aVar2 = new XqipCacheDataLoader.a(0, null, null, 7);
        if (Result.m105isFailureimpl(aVar)) {
            aVar = aVar2;
        }
        XqipCacheDataLoader.a aVar3 = (XqipCacheDataLoader.a) aVar;
        if (Intrinsics.areEqual(av2.b, IntRange.Companion.getEMPTY())) {
            return new IntRange(0, aVar3.f14076a);
        }
        return av2.b;
    }
}
