package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.collagepage.ui.details.bounds.CollageColorListAdapter;
import com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsAdapter;
import com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsViewBinder;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageDetailsMenuBoundsViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsViewBinder$bind$3$1$1$1", f = "CollageDetailsMenuBoundsViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCollageDetailsMenuBoundsViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageDetailsMenuBoundsViewBinder.kt\ncom/oplus/gallery/collagepage/ui/details/bounds/CollageDetailsMenuBoundsViewBinder$bind$3$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n350#2,7:197\n*S KotlinDebug\n*F\n+ 1 CollageDetailsMenuBoundsViewBinder.kt\ncom/oplus/gallery/collagepage/ui/details/bounds/CollageDetailsMenuBoundsViewBinder$bind$3$1$1$1\n*L\n100#1:197,7\n*E\n"})
/* loaded from: classes8.dex */
public final class x74 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CollageDetailsMenuBoundsAdapter $boundsAdapter;
    final /* synthetic */ EditorLinearListView $boundsListView;
    final /* synthetic */ CollageColorListAdapter $colorAdapter;
    final /* synthetic */ List<oj1> $colorList;
    final /* synthetic */ CollageDetailsMenuBoundsViewModel.c $detailsMenuViewState;
    int label;
    final /* synthetic */ CollageDetailsMenuBoundsViewBinder this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x74(CollageColorListAdapter collageColorListAdapter, CollageDetailsMenuBoundsViewModel.c cVar, List<oj1> list, CollageDetailsMenuBoundsViewBinder collageDetailsMenuBoundsViewBinder, CollageDetailsMenuBoundsAdapter collageDetailsMenuBoundsAdapter, EditorLinearListView editorLinearListView, Continuation<? super x74> continuation) {
        super(2, continuation);
        this.$colorAdapter = collageColorListAdapter;
        this.$detailsMenuViewState = cVar;
        this.$colorList = list;
        this.this$0 = collageDetailsMenuBoundsViewBinder;
        this.$boundsAdapter = collageDetailsMenuBoundsAdapter;
        this.$boundsListView = editorLinearListView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new x74(this.$colorAdapter, this.$detailsMenuViewState, this.$colorList, this.this$0, this.$boundsAdapter, this.$boundsListView, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<oj1> list;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CollageColorListAdapter collageColorListAdapter = this.$colorAdapter;
            a84 a84 = this.$detailsMenuViewState.f13878a;
            if (a84 == null || (list = a84.f1824a) == null) {
                list = CollectionsKt.emptyList();
            }
            collageColorListAdapter.O(list);
            CollageColorListAdapter collageColorListAdapter2 = this.$colorAdapter;
            List<oj1> list2 = this.$colorList;
            CollageDetailsMenuBoundsViewModel.c cVar = this.$detailsMenuViewState;
            Iterator<oj1> it = list2.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                oj1 next = it.next();
                a84 a842 = cVar.f13878a;
                if (a842 == null || next.f8079a != a842.b) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    break;
                }
                i++;
            }
            collageColorListAdapter2.L(i);
            CollageDetailsMenuBoundsViewBinder collageDetailsMenuBoundsViewBinder = this.this$0;
            CollageDetailsMenuBoundsViewModel.c cVar2 = this.$detailsMenuViewState;
            CollageDetailsMenuBoundsAdapter collageDetailsMenuBoundsAdapter = this.$boundsAdapter;
            EditorLinearListView editorLinearListView = this.$boundsListView;
            Intrinsics.checkNotNullExpressionValue(editorLinearListView, "$boundsListView");
            collageDetailsMenuBoundsViewBinder.a(cVar2, collageDetailsMenuBoundsAdapter, editorLinearListView);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((x74) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
