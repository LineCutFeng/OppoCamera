package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShareInnerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$setUpFocusPosition$1", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nShareInnerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareInnerViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel$setUpFocusPosition$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1262:1\n1549#2:1263\n1620#2,3:1264\n766#2:1267\n857#2,2:1268\n*S KotlinDebug\n*F\n+ 1 ShareInnerViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel$setUpFocusPosition$1\n*L\n556#1:1263\n556#1:1264,3\n557#1:1267\n557#1:1268,2\n*E\n"})
/* loaded from: classes10.dex */
public final class y7k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShareInnerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y7k(ShareInnerViewModel shareInnerViewModel, Continuation<? super y7k> continuation) {
        super(2, continuation);
        this.this$0 = shareInnerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        y7k y7k = new y7k(this.this$0, continuation);
        y7k.L$0 = obj;
        return y7k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<fue> list;
        boolean z;
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ShareInnerViewModel shareInnerViewModel = this.this$0;
            fue fue = shareInnerViewModel.F;
            Unit unit = null;
            Integer num = null;
            int i2 = 0;
            if (fue != null) {
                a<qlc> aVar = shareInnerViewModel.n;
                if (aVar != null) {
                    num = Boxing.boxInt(aVar.getIndexOfItem(fue, 0));
                }
                kg8.b("ShareInnerViewModel", 3, "setUpFocusPosition itemPathIndex " + num + ", path " + shareInnerViewModel.F + ", model " + shareInnerViewModel.n);
                MutableLiveData<Integer> mutableLiveData = shareInnerViewModel.D;
                if (num != null) {
                    i = num.intValue();
                } else {
                    i = 0;
                }
                mutableLiveData.postValue(Boxing.boxInt(i));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                ShareInnerViewModel shareInnerViewModel2 = this.this$0;
                a<qlc> aVar2 = shareInnerViewModel2.n;
                if (aVar2 == null || (list = aVar2.getAllPath()) == null) {
                    list = CollectionsKt.emptyList();
                }
                Set<fue> selectedItems = shareInnerViewModel2.getSelectedItems();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(selectedItems, 10));
                for (fue fue2 : selectedItems) {
                    arrayList.add(Boxing.boxInt(list.indexOf(fue2)));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((Number) next).intValue() != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        arrayList2.add(next);
                    }
                }
                List sorted = CollectionsKt.sorted(arrayList2);
                if (shareInnerViewModel2.isPositiveOrderFromSetting()) {
                    Integer num2 = (Integer) CollectionsKt.lastOrNull((List<? extends Object>) sorted);
                    i2 = num2 != null ? num2.intValue() : shareInnerViewModel2.getTotalSize() - 1;
                } else {
                    Integer num3 = (Integer) CollectionsKt.firstOrNull((List<? extends Object>) sorted);
                    if (num3 != null) {
                        i2 = num3.intValue();
                    }
                }
                mq.b("setUpFocusPosition index ", i2, "ShareInnerViewModel", 3);
                shareInnerViewModel2.D.postValue(Boxing.boxInt(i2));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((y7k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
