package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.l0l;
import com.oplus.gallery.cobox.solutions.SolutionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SolutionManager.kt */
@DebugMetadata(c = "com.oplus.gallery.cobox.solutions.CoBoxSolutionManager$loadSolutions$1$1", f = "SolutionManager.kt", i = {}, l = {Downloads.Impl.STATUS_WAITING_FOR_NETWORK}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSolutionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionManager.kt\ncom/oplus/gallery/cobox/solutions/CoBoxSolutionManager$loadSolutions$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,417:1\n1855#2,2:418\n*S KotlinDebug\n*F\n+ 1 SolutionManager.kt\ncom/oplus/gallery/cobox/solutions/CoBoxSolutionManager$loadSolutions$1$1\n*L\n163#1:418,2\n*E\n"})
/* loaded from: classes8.dex */
public final class e44 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Uri> $rootSolutionDirectories;
    int label;
    final /* synthetic */ g44 this$0;

    /* compiled from: SolutionManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.cobox.solutions.CoBoxSolutionManager$loadSolutions$1$1$2", f = "SolutionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ g44 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(g44 g44, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = g44;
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
                g44 g44 = this.this$0;
                m44 m44 = g44.c;
                h44 h44 = g44.b;
                m44.getClass();
                Intrinsics.checkNotNullParameter(h44, "solutions");
                m44.f7030a.invoke(h44);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SolutionManager.kt */
    @SourceDebugExtension({"SMAP\nSolutionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionManager.kt\ncom/oplus/gallery/cobox/solutions/CoBoxSolutionManager$loadSolutions$1$1$fillSolutionsByType$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,417:1\n1789#2,3:418\n*S KotlinDebug\n*F\n+ 1 SolutionManager.kt\ncom/oplus/gallery/cobox/solutions/CoBoxSolutionManager$loadSolutions$1$1$fillSolutionsByType$1\n*L\n170#1:418,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<List<szk>, SolutionType, Map<Integer, ? extends List<? extends szk>>> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        public final Map<Integer, List<szk>> invoke(List<szk> list, SolutionType solutionType) {
            Intrinsics.checkNotNullParameter(list, "source");
            Intrinsics.checkNotNullParameter(solutionType, "type");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (szk szk : list) {
                if (szk.getType() == solutionType) {
                    Collection collection = (List) linkedHashMap.get(Integer.valueOf(szk.d()));
                    if (collection == null) {
                        collection = new ArrayList();
                        linkedHashMap.put(Integer.valueOf(szk.d()), collection);
                    }
                    collection.add(szk);
                }
            }
            return linkedHashMap;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends android.net.Uri> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e44(List<? extends Uri> list, g44 g44, Continuation<? super e44> continuation) {
        super(2, continuation);
        this.$rootSolutionDirectories = list;
        this.this$0 = g44;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e44(this.$rootSolutionDirectories, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ArrayList a2 = tu4.a(obj);
            g44 g44 = this.this$0;
            for (Uri uri : this.$rootSolutionDirectories) {
                Map<l0l.a, Function0<e0l>> map = i0l.f5310a;
                Context context = g44.f4410a.getContext();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                List list = (List) new l0l().a(context, uri, new h0l(uri));
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                CollectionsKt__MutableCollectionsKt.addAll(a2, list);
            }
            b bVar = b.INSTANCE;
            g44 g442 = this.this$0;
            SolutionType solutionType = SolutionType.Template;
            Pair pair = TuplesKt.to(solutionType, bVar.invoke((b) a2, (ArrayList) solutionType));
            SolutionType solutionType2 = SolutionType.Poster;
            Pair pair2 = TuplesKt.to(solutionType2, bVar.invoke((b) a2, (ArrayList) solutionType2));
            SolutionType solutionType3 = SolutionType.Join;
            g442.b = new h44(MapsKt.mapOf(pair, pair2, TuplesKt.to(solutionType3, bVar.invoke((b) a2, (ArrayList) solutionType3))), this.$rootSolutionDirectories);
            MainCoroutineDispatcher B = this.this$0.d.B();
            a aVar = new a(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(B, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e44) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
