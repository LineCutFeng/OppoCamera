package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListViewModel;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WidgetDisplayListViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListViewModel$getItemPaths$2", f = "WidgetDisplayListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nWidgetDisplayListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetDisplayListViewModel.kt\ncom/oplus/gallery/widgetpage/ui/displaylist/WidgetDisplayListViewModel$getItemPaths$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1603#2,9:51\n1855#2:60\n1856#2:62\n1612#2:63\n1#3:61\n*S KotlinDebug\n*F\n+ 1 WidgetDisplayListViewModel.kt\ncom/oplus/gallery/widgetpage/ui/displaylist/WidgetDisplayListViewModel$getItemPaths$2\n*L\n27#1:51,9\n27#1:60\n27#1:62\n27#1:63\n27#1:61\n*E\n"})
/* loaded from: classes11.dex */
public final class p2o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends fue>>, Object> {
    final /* synthetic */ int $count;
    final /* synthetic */ int $start;
    int label;
    final /* synthetic */ WidgetDisplayListViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p2o(int i, WidgetDisplayListViewModel widgetDisplayListViewModel, int i2, Continuation<? super p2o> continuation) {
        super(2, continuation);
        this.$count = i;
        this.this$0 = widgetDisplayListViewModel;
        this.$start = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new p2o(this.$count, this.this$0, this.$start, continuation);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends fue>> continuation) {
        return invoke(coroutineScope, (Continuation<? super List<fue>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<qlc> items;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = this.$count;
            if (i <= 0) {
                return CollectionsKt.emptyList();
            }
            a<qlc> aVar = this.this$0.n;
            if (aVar == null || (items = aVar.getItems(this.$start, i)) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (qlc qlc : items) {
                fue fue = qlc.b;
                if (fue != null) {
                    arrayList.add(fue);
                }
            }
            return arrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<fue>> continuation) {
        return ((p2o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
