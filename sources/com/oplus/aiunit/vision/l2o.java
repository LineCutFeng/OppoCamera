package com.oplus.aiunit.vision;

import androidx.lifecycle.AndroidViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment;
import com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListViewModel;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WidgetDisplayListFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment$onSelectionFinished$1$1$onFinished$1", f = "WidgetDisplayListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nWidgetDisplayListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetDisplayListFragment.kt\ncom/oplus/gallery/widgetpage/ui/displaylist/WidgetDisplayListFragment$onSelectionFinished$1$1$onFinished$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,216:1\n11065#2:217\n11400#2,3:218\n*S KotlinDebug\n*F\n+ 1 WidgetDisplayListFragment.kt\ncom/oplus/gallery/widgetpage/ui/displaylist/WidgetDisplayListFragment$onSelectionFinished$1$1$onFinished$1\n*L\n156#1:217\n156#1:218,3\n*E\n"})
/* loaded from: classes11.dex */
public final class l2o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String[] $pathStrArray;
    int label;
    final /* synthetic */ WidgetDisplayListFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l2o(WidgetDisplayListFragment widgetDisplayListFragment, String[] strArr, Continuation<? super l2o> continuation) {
        super(2, continuation);
        this.this$0 = widgetDisplayListFragment;
        this.$pathStrArray = strArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l2o(this.this$0, this.$pathStrArray, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WidgetDisplayListViewModel widgetDisplayListViewModel;
        Boolean s;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            WidgetDisplayListFragment widgetDisplayListFragment = this.this$0;
            AndroidViewModel androidViewModel = widgetDisplayListFragment.k0;
            if (androidViewModel instanceof WidgetDisplayListViewModel) {
                widgetDisplayListViewModel = (WidgetDisplayListViewModel) androidViewModel;
            } else {
                widgetDisplayListViewModel = null;
            }
            if (widgetDisplayListViewModel != null) {
                String[] strArr = this.$pathStrArray;
                ArrayList arrayList = new ArrayList(strArr.length);
                for (String str : strArr) {
                    String str2 = fue.b(str).b;
                    Intrinsics.checkNotNullExpressionValue(str2, "getSuffix(...)");
                    arrayList.add(Boxing.boxInt(Integer.parseInt(str2)));
                }
                String str3 = widgetDisplayListFragment.S1;
                Intrinsics.checkNotNullParameter(arrayList, "galleryIds");
                Intrinsics.checkNotNullParameter(str3, "displayListId");
                a<qlc> aVar = widgetDisplayListViewModel.n;
                Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.WidgetDisplayListModel");
                ((o2o) aVar).getClass();
                Intrinsics.checkNotNullParameter(arrayList, "galleryIds");
                Intrinsics.checkNotNullParameter(str3, "displayListId");
                Integer e = e01.o().e(str3, arrayList);
                if (e != null) {
                    e.intValue();
                }
                int i = widgetDisplayListFragment.T1;
                if (i != 0) {
                    a<qlc> aVar2 = widgetDisplayListViewModel.n;
                    Intrinsics.checkNotNull(aVar2, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.WidgetDisplayListModel");
                    String str4 = (String) ((o2o) aVar2).c.getValue();
                    if (!(str4 == null || (s = e01.o().s(i, str4)) == null)) {
                        s.booleanValue();
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((l2o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
