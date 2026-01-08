package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StagingPipesII.kt */
@SourceDebugExtension({"SMAP\nStagingPipesII.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StagingPipesII.kt\ncom/oplus/gallery/cobox/ecs/scheduler/staging/StagingPipesII$onDispatching$1$executeStagedSystemsInSpecifiedPipe$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1855#2,2:195\n*S KotlinDebug\n*F\n+ 1 StagingPipesII.kt\ncom/oplus/gallery/cobox/ecs/scheduler/staging/StagingPipesII$onDispatching$1$executeStagedSystemsInSpecifiedPipe$1\n*L\n51#1:195,2\n*E\n"})
/* loaded from: classes8.dex */
public final class l6l extends Lambda implements Function3<d6l, Long, g6l, Unit> {
    final /* synthetic */ j6l this$0;

    /* compiled from: StagingPipesII.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ long $executingFrameTimestamp;
        final /* synthetic */ onn $lock;
        final /* synthetic */ e6l $system;
        final /* synthetic */ j6l this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(j6l j6l, onn onn, e6l e6l, long j) {
            super(0);
            this.this$0 = j6l;
            this.$lock = onn;
            this.$system = e6l;
            this.$executingFrameTimestamp = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Object obj;
            e6l e6l = this.$system;
            long j = this.$executingFrameTimestamp;
            try {
                Result.Companion companion = Result.Companion;
                e6l.h(e6l.f, j);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Result.m102exceptionOrNullimpl(obj);
            onn onn = this.$lock;
            synchronized (onn.f8133a) {
                try {
                    onn.b = true;
                    onn.f8133a.notifyAll();
                    Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        Result.Companion companion3 = Result.Companion;
                        Result.m99constructorimpl(ResultKt.createFailure(th2));
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            this.this$0.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l6l(j6l j6l) {
        super(3);
        this.this$0 = j6l;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(d6l d6l, Long l, g6l g6l) {
        invoke(d6l, l.longValue(), g6l);
        return Unit.INSTANCE;
    }

    public final void invoke(d6l d6l, long j, g6l g6l) {
        e6l e6l;
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(d6l, "stage");
        Intrinsics.checkNotNullParameter(g6l, "executingPipe");
        List<String> list = this.this$0.f5782a.get(d6l);
        if (list != null) {
            j6l j6l = this.this$0;
            for (String str : list) {
                Iterator it = j6l.b.c().iterator();
                while (true) {
                    e6l = null;
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    pol pol = (pol) obj;
                    if (!(pol instanceof e6l) || !Intrinsics.areEqual(((e6l) pol).d, str)) {
                        z = false;
                        continue;
                    } else {
                        z = true;
                        continue;
                    }
                    if (z) {
                        break;
                    }
                }
                if (obj instanceof e6l) {
                    e6l = (e6l) obj;
                }
                if (e6l != null) {
                    onn onn = new onn();
                    g6l.a(new a(j6l, onn, e6l, j), false);
                    synchronized (onn.f8133a) {
                        try {
                            Result.Companion companion = Result.Companion;
                            if (!onn.b) {
                                onn.f8133a.wait();
                            }
                            Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            try {
                                Result.Companion companion2 = Result.Companion;
                                Result.m99constructorimpl(ResultKt.createFailure(th));
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
            }
        }
    }
}
