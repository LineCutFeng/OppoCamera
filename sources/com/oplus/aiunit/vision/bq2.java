package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CShotPageManagementViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.cshot_page.viewmodel.pagemanagement.CShotPageManagementViewModel$notifyFastCaptureBrowsingIfNeeded$2", f = "CShotPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class bq2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ArrayList<Integer> $adjacentMediaIdList;
    final /* synthetic */ Integer $focusMediaId;
    final /* synthetic */ Ref.BooleanRef $isBrowsingFinal;
    final /* synthetic */ long $time;
    int label;
    final /* synthetic */ wp2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bq2(wp2 wp2, ArrayList<Integer> arrayList, Integer num, Ref.BooleanRef booleanRef, long j, Continuation<? super bq2> continuation) {
        super(2, continuation);
        this.this$0 = wp2;
        this.$adjacentMediaIdList = arrayList;
        this.$focusMediaId = num;
        this.$isBrowsingFinal = booleanRef;
        this.$time = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bq2(this.this$0, this.$adjacentMediaIdList, this.$focusMediaId, this.$isBrowsingFinal, this.$time, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<fue> allPath;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            wp2 wp2 = this.this$0;
            ArrayList<Integer> arrayList = this.$adjacentMediaIdList;
            Integer num = this.$focusMediaId;
            wp2.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            a<qlc> aVar = wp2.c.n;
            if (aVar == null || (allPath = aVar.getAllPath()) == null) {
                kg8.s("CShotPageManagementViewModel", 3, null, vp2.INSTANCE, 4);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (fue fue : allPath) {
                    qlc i = fwb.i(fue, false, false);
                    if (i != null && !arrayList.contains(Integer.valueOf(i.F())) && kr7.g(i)) {
                        arrayList2.add(Integer.valueOf(i.F()));
                    }
                }
                if (!arrayList2.isEmpty()) {
                    if (num != null) {
                        arrayList2.remove(Integer.valueOf(num.intValue()));
                    }
                    if (arrayList2.size() > 1) {
                        CollectionsKt.sortWith(arrayList2, new tp2());
                    }
                    arrayList.addAll(arrayList2);
                }
                kg8.c("CShotPageManagementViewModel", 5, new up2(arrayList, currentTimeMillis));
            }
            Integer num2 = this.$focusMediaId;
            if (num2 != null) {
                wp2 wp22 = this.this$0;
                Ref.BooleanRef booleanRef = this.$isBrowsingFinal;
                wp22.h(num2.intValue(), this.$time, this.$adjacentMediaIdList, booleanRef.element);
            }
            this.this$0.g = true;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bq2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
