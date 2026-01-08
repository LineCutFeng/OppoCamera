package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageInputArgumentViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel$getAssetsDurationsAsync$2", f = "CollageInputArgumentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCollageInputArgumentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageInputArgumentViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/input/CollageInputArgumentViewModel$getAssetsDurationsAsync$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1549#2:180\n1620#2,3:181\n*S KotlinDebug\n*F\n+ 1 CollageInputArgumentViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/input/CollageInputArgumentViewModel$getAssetsDurationsAsync$2\n*L\n99#1:180\n99#1:181,3\n*E\n"})
/* loaded from: classes8.dex */
public final class wa4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Long>>, Object> {
    final /* synthetic */ List<fue> $userAssetPath;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wa4(List<fue> list, Continuation<? super wa4> continuation) {
        super(2, continuation);
        this.$userAssetPath = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wa4(this.$userAssetPath, continuation);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Long>> continuation) {
        return invoke(coroutineScope, (Continuation<? super List<Long>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<fue> list = this.$userAssetPath;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (fue fue : list) {
                qlc i = fwb.i(fue, false, false);
                if (!(i instanceof qlc)) {
                    i = null;
                }
                if (i != null) {
                    j = (long) i.s();
                } else {
                    j = 0;
                }
                arrayList.add(Boxing.boxLong(j));
            }
            return arrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<Long>> continuation) {
        return ((wa4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
