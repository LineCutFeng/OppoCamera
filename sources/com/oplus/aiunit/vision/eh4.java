package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.oplus.aiunit.vision.xg4;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageSolutionViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.solution.CollageSolutionViewBinder$bind$2$1$1$1$1", f = "CollageSolutionViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class eh4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ xg4 $adapter;
    final /* synthetic */ List<qg4> $it;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eh4(xg4 xg4, List<qg4> list, Continuation<? super eh4> continuation) {
        super(2, continuation);
        this.$adapter = xg4;
        this.$it = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new eh4(this.$adapter, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SimpleItemAnimator simpleItemAnimator;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            xg4 xg4 = this.$adapter;
            List<qg4> list = this.$it;
            xg4.getClass();
            Intrinsics.checkNotNullParameter(list, "data");
            List<qg4> list2 = xg4.f;
            xg4.f = list;
            List<qg4> list3 = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            for (qg4 qg4 : list3) {
                arrayList.add(qg4.b.getId());
            }
            List<qg4> list4 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
            for (qg4 qg42 : list4) {
                arrayList2.add(qg42.b.getId());
            }
            if (Intrinsics.areEqual(arrayList, arrayList2)) {
                RecyclerView.ItemAnimator itemAnimator = xg4.f12103a.getItemAnimator();
                if (itemAnimator instanceof SimpleItemAnimator) {
                    simpleItemAnimator = (SimpleItemAnimator) itemAnimator;
                } else {
                    simpleItemAnimator = null;
                }
                if (simpleItemAnimator != null) {
                    int size = list2.size();
                    boolean z = false;
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            z = true;
                            break;
                        } else if (!Intrinsics.areEqual(list2.get(i).e, list.get(i).e)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    simpleItemAnimator.setSupportsChangeAnimations(!z);
                }
                DiffUtil.calculateDiff(new xg4.a(list2, list)).dispatchUpdatesTo(xg4);
            } else {
                xg4.notifyDataSetChanged();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((eh4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
