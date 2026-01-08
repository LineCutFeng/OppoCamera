package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeOptimizer.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeOptimizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeOptimizer.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeOptimizer$fetchSingleOptimizingResult$2$7\n+ 2 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n*L\n1#1,727:1\n68#2,6:728\n*S KotlinDebug\n*F\n+ 1 AIBestTakeOptimizer.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeOptimizer$fetchSingleOptimizingResult$2$7\n*L\n571#1:728,6\n*E\n"})
/* loaded from: classes10.dex */
public final class f2 implements rie {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y15 f3930a;
    public final /* synthetic */ m2 b;
    public final /* synthetic */ Continuation<List<? extends y15>> c;

    /* compiled from: AIBestTakeOptimizer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<y15> $list;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.y15> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<? extends y15> list) {
            super(0);
            this.$list = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "fetchSingleOptimizingResult, call list: " + this.$list;
        }
    }

    /* compiled from: AIBestTakeOptimizer.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "fetchSingleOptimizingResult, callEndListener find in aiFaceOptimizeResultMap";
        }
    }

    /* compiled from: AIBestTakeOptimizer.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ Continuation<List<? extends y15>> $continuation;

        /* compiled from: AIBestTakeOptimizer.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "fetchSingleOptimizingResult, callEndListener emptyList";
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.coroutines.Continuation<? super java.util.List<? extends com.oplus.aiunit.vision.y15>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Continuation<? super List<? extends y15>> continuation) {
            super(0);
            this.$continuation = continuation;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("AIBestTakeOptimizer", 3, a.INSTANCE);
            Continuation<List<? extends y15>> continuation = this.$continuation;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m99constructorimpl(CollectionsKt.emptyList()));
        }
    }

    public f2(y15 y15, m2 m2Var, SafeContinuation safeContinuation) {
        this.f3930a = y15;
        this.b = m2Var;
        this.c = safeContinuation;
    }

    @Override // com.oplus.aiunit.vision.rie
    public final void a(y15 y15, List<? extends y15> list) {
        boolean z;
        boolean z2;
        y15 y152 = this.f3930a;
        boolean z3 = false;
        if (y15 == null || y15.f12357a != y152.f12357a) {
            z = false;
        } else {
            z = true;
        }
        Continuation<List<? extends y15>> continuation = this.c;
        Map.Entry entry = null;
        m2 m2Var = this.b;
        if (z) {
            kg8.c("AIBestTakeOptimizer", 3, new a(list));
            m2Var.k = null;
            List<? extends y15> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                z3 = true;
            }
            if (z3) {
                Result.Companion companion = Result.Companion;
                continuation.resumeWith(Result.m99constructorimpl(CollectionsKt.emptyList()));
                return;
            }
            m2Var.c(y152.f12357a);
            m2Var.f(1);
            continuation.resumeWith(Result.m99constructorimpl(list));
        } else if (y15 == null && list == null) {
            m2Var.k = null;
            Iterator it = m2Var.e.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) it.next();
                if (((y15) entry2.getKey()).f12357a == y152.f12357a) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (z2) {
                    entry = entry2;
                    break;
                }
            }
            if (entry != null) {
                kg8.c("AIBestTakeOptimizer", 3, b.INSTANCE);
                Result.Companion companion2 = Result.Companion;
                continuation.resumeWith(Result.m99constructorimpl(entry.getValue()));
                Unit unit = Unit.INSTANCE;
                return;
            }
            new c(continuation);
        }
    }
}
