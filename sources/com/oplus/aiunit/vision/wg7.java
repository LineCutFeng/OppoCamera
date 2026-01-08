package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.explorepage.ExplorerViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ExplorerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.explorepage.ExplorerViewModel$updateLocationCover$1", f = "ExplorerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nExplorerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExplorerViewModel.kt\ncom/oplus/gallery/explorepage/ExplorerViewModel$updateLocationCover$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,555:1\n1549#2:556\n1620#2,3:557\n37#3,2:560\n*S KotlinDebug\n*F\n+ 1 ExplorerViewModel.kt\ncom/oplus/gallery/explorepage/ExplorerViewModel$updateLocationCover$1\n*L\n304#1:556\n304#1:557,3\n306#1:560,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wg7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ExplorerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wg7(ExplorerViewModel explorerViewModel, Continuation<? super wg7> continuation) {
        super(2, continuation);
        this.this$0 = explorerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wg7(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List filterNotNull = ArraysKt.filterNotNull(this.this$0.i);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(filterNotNull, 10));
            Iterator it = filterNotNull.iterator();
            while (true) {
                Drawable drawable = null;
                if (it.hasNext()) {
                    ax1 thumbnail = ((AlbumViewData) it.next()).getThumbnail();
                    if (thumbnail != null) {
                        drawable = thumbnail.d();
                    }
                    arrayList.add(drawable);
                } else {
                    this.this$0.r.f10322a.postValue(ggl.e(new ggl(this.this$0.getStyle(StyleType.TYPE_EXPLORE_LOCATION_THUMB_STYLE)), null, (Drawable[]) arrayList.toArray(new Drawable[0]), 5));
                    return Unit.INSTANCE;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wg7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
