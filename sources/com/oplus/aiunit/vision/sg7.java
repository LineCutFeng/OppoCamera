package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.explorepage.ExplorerViewModel;
import java.util.ArrayList;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ExplorerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.explorepage.ExplorerViewModel$onAppUiStateChange$1", f = "ExplorerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nExplorerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExplorerViewModel.kt\ncom/oplus/gallery/explorepage/ExplorerViewModel$onAppUiStateChange$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,555:1\n1549#2:556\n1620#2,3:557\n1549#2:560\n1620#2,3:561\n*S KotlinDebug\n*F\n+ 1 ExplorerViewModel.kt\ncom/oplus/gallery/explorepage/ExplorerViewModel$onAppUiStateChange$1\n*L\n147#1:556\n147#1:557,3\n150#1:560\n150#1:561,3\n*E\n"})
/* loaded from: classes8.dex */
public final class sg7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ExplorerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sg7(ExplorerViewModel explorerViewModel, Continuation<? super sg7> continuation) {
        super(2, continuation);
        this.this$0 = explorerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new sg7(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Drawable drawable;
        Drawable drawable2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ExplorerViewModel explorerViewModel = this.this$0;
            explorerViewModel.getClass();
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            Job unused = BuildersKt__Builders_commonKt.launch$default(explorerViewModel, tfj.i(dispatchers), null, new xg7(explorerViewModel, null), 2, null);
            ExplorerViewModel explorerViewModel2 = this.this$0;
            explorerViewModel2.getClass();
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(explorerViewModel2, tfj.i(dispatchers), null, new wg7(explorerViewModel2, null), 2, null);
            ExplorerViewModel explorerViewModel3 = this.this$0;
            MutableLiveData<List<ac0>> mutableLiveData = explorerViewModel3.s.b;
            List<AlbumViewData> filterNotNull = ArraysKt.filterNotNull(explorerViewModel3.j);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(filterNotNull, 10));
            for (AlbumViewData albumViewData : filterNotNull) {
                ax1 thumbnail = albumViewData.getThumbnail();
                if (thumbnail != null) {
                    drawable2 = thumbnail.d();
                } else {
                    drawable2 = null;
                }
                arrayList.add(new ac0(drawable2, albumViewData.getTitle(), String.valueOf(albumViewData.getTotalCount()), 8));
            }
            mutableLiveData.postValue(arrayList);
            ExplorerViewModel explorerViewModel4 = this.this$0;
            MutableLiveData<List<ac0>> mutableLiveData2 = explorerViewModel4.t.b;
            List<AlbumViewData> filterNotNull2 = ArraysKt.filterNotNull(explorerViewModel4.k);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(filterNotNull2, 10));
            for (AlbumViewData albumViewData2 : filterNotNull2) {
                ax1 thumbnail2 = albumViewData2.getThumbnail();
                if (thumbnail2 != null) {
                    drawable = thumbnail2.d();
                } else {
                    drawable = null;
                }
                arrayList2.add(new ac0(drawable, (CharSequence) albumViewData2.getTitle(), (CharSequence) albumViewData2.getSubTitle(), false));
            }
            mutableLiveData2.postValue(arrayList2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((sg7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
