package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageEditFinishTrackViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.track.CollageEditFinishTrackViewModel$1$1$1", f = "CollageEditFinishTrackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCollageEditFinishTrackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageEditFinishTrackViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/track/CollageEditFinishTrackViewModel$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,397:1\n766#2:398\n857#2,2:399\n1549#2:401\n1620#2,3:402\n*S KotlinDebug\n*F\n+ 1 CollageEditFinishTrackViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/track/CollageEditFinishTrackViewModel$1$1$1\n*L\n57#1:398\n57#1:399,2\n57#1:401\n57#1:402,3\n*E\n"})
/* loaded from: classes8.dex */
public final class j84 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<qg4> $solutionStates;
    int label;
    final /* synthetic */ k84 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j84(k84 k84, List<qg4> list, Continuation<? super j84> continuation) {
        super(2, continuation);
        this.this$0 = k84;
        this.$solutionStates = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j84(this.this$0, this.$solutionStates, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            k84 k84 = this.this$0;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : this.$solutionStates) {
                if (((qg4) obj2).f8979a) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((qg4) it.next()).b);
            }
            k84.h = (szk) CollectionsKt.firstOrNull((List<? extends Object>) arrayList2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((j84) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
