package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIBestTakeOptimizer.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeOptimizer$startOptimizingAsync$2", f = "AIBestTakeOptimizer.kt", i = {0, 0}, l = {Constant.CODE_EXECUTE_CANCELED}, m = "invokeSuspend", n = {"cvFaceInfoListMap", "start$iv"}, s = {"L$0", "J$0"})
@SourceDebugExtension({"SMAP\nAIBestTakeOptimizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeOptimizer.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeOptimizer$startOptimizingAsync$2\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,727:1\n17#2,6:728\n215#3,2:734\n215#3,2:736\n*S KotlinDebug\n*F\n+ 1 AIBestTakeOptimizer.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeOptimizer$startOptimizingAsync$2\n*L\n320#1:728,6\n326#1:734,2\n334#1:736,2\n*E\n"})
/* loaded from: classes10.dex */
public final class t2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<y15, List<y15>> $infoListMap;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ m2 this$0;

    /* compiled from: AIBestTakeOptimizer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[BestTakeTimeCosting] startOptimizeAsync, optimize cost time:" + this.$it;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.aiunit.vision.y15, ? extends java.util.List<? extends com.oplus.aiunit.vision.y15>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t2(m2 m2Var, Map<y15, ? extends List<? extends y15>> map, Continuation<? super t2> continuation) {
        super(2, continuation);
        this.this$0 = m2Var;
        this.$infoListMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new t2(this.this$0, this.$infoListMap, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r15v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r15v16, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r15v17, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        T t;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        long j;
        int i;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            Ref.ObjectRef b = ou8.b(obj);
            m2 m2Var = this.this$0;
            Map<y15, List<y15>> map = this.$infoListMap;
            long currentTimeMillis = System.currentTimeMillis();
            this.L$0 = b;
            this.L$1 = b;
            this.J$0 = currentTimeMillis;
            this.label = 1;
            Object a2 = m2.a(m2Var, map, this);
            if (a2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef2 = b;
            objectRef = objectRef2;
            t = a2;
            j = currentTimeMillis;
        } else if (i2 == 1) {
            j = this.J$0;
            objectRef2 = (Ref.ObjectRef) this.L$1;
            objectRef = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            t = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef2.element = t;
        int i3 = 3;
        kg8.c("AIBestTakeOptimizer", 3, new a(System.currentTimeMillis() - j));
        m2 m2Var2 = this.this$0;
        for (Map.Entry entry : ((Map) objectRef.element).entrySet()) {
            y15 y15 = (y15) entry.getKey();
            List<y15> list = (List) entry.getValue();
            LinkedHashMap linkedHashMap = m2Var2.e;
            if (linkedHashMap.containsKey(y15)) {
                kg8.c("AIBestTakeOptimizer", i3, new w1(y15));
                List list2 = (List) linkedHashMap.get(y15);
                if (list2 != null) {
                    List mutableList = CollectionsKt.toMutableList((Collection) list2);
                    for (y15 y152 : list) {
                        Iterator it = mutableList.iterator();
                        int i4 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i = -1;
                                i4 = -1;
                                break;
                            }
                            if (((y15) it.next()).f12357a == y152.f12357a) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                i = -1;
                                break;
                            }
                            i4++;
                        }
                        if (i4 != i) {
                            mutableList.set(i4, y152);
                        } else {
                            mutableList.add(y152);
                        }
                    }
                    linkedHashMap.put(y15, mutableList);
                    Unit unit = Unit.INSTANCE;
                } else {
                    new x1(m2Var2, y15, list);
                }
            } else {
                linkedHashMap.put(y15, list);
            }
            i3 = 3;
        }
        this.this$0.j = false;
        kg8.b("AIBestTakeOptimizer", 3, "startOptimizeAsync, async end");
        rie rie = this.this$0.k;
        if (rie != null) {
            for (Map.Entry entry2 : ((Map) objectRef.element).entrySet()) {
                rie.a((y15) entry2.getKey(), (List) entry2.getValue());
            }
        }
        this.this$0.e.size();
        m2 m2Var3 = this.this$0;
        int i5 = m2Var3.f7013a;
        m2Var3.f(1);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((t2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
