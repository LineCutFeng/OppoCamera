package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.explorepage.ExplorerViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ExplorerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.explorepage.ExplorerViewModel$loadMemoryData$1", f = "ExplorerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class qg7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $entrance;
    int label;
    final /* synthetic */ ExplorerViewModel this$0;

    /* compiled from: ExplorerViewModel.kt */
    @SourceDebugExtension({"SMAP\nExplorerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExplorerViewModel.kt\ncom/oplus/gallery/explorepage/ExplorerViewModel$loadMemoryData$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,555:1\n1549#2:556\n1620#2,3:557\n*S KotlinDebug\n*F\n+ 1 ExplorerViewModel.kt\ncom/oplus/gallery/explorepage/ExplorerViewModel$loadMemoryData$1$2\n*L\n265#1:556\n265#1:557,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<Integer, AlbumViewData, Unit> {
        final /* synthetic */ ExplorerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ExplorerViewModel explorerViewModel) {
            super(2);
            this.this$0 = explorerViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, AlbumViewData albumViewData) {
            invoke(num.intValue(), albumViewData);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, AlbumViewData albumViewData) {
            if (albumViewData != null) {
                albumViewData.setModelType("/Memories/MemoriesAlbum");
            }
            ExplorerViewModel explorerViewModel = this.this$0;
            if (i < explorerViewModel.o) {
                MutableLiveData<List<ac0>> mutableLiveData = explorerViewModel.t.b;
                List<AlbumViewData> filterNotNull = ArraysKt.filterNotNull(explorerViewModel.k);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(filterNotNull, 10));
                for (AlbumViewData albumViewData2 : filterNotNull) {
                    ax1 thumbnail = albumViewData2.getThumbnail();
                    arrayList.add(new ac0(thumbnail != null ? thumbnail.d() : null, (CharSequence) albumViewData2.getTitle(), (CharSequence) albumViewData2.getSubTitle(), false));
                }
                mutableLiveData.postValue(arrayList);
            }
        }
    }

    /* compiled from: ExplorerViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ExplorerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ExplorerViewModel explorerViewModel) {
            super(1);
            this.this$0 = explorerViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            if (i < 5) {
                Arrays.fill(this.this$0.k, i, 5, (Object) null);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qg7(ExplorerViewModel explorerViewModel, String str, Continuation<? super qg7> continuation) {
        super(2, continuation);
        this.this$0 = explorerViewModel;
        this.$entrance = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new qg7(this.this$0, this.$entrance, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ExplorerViewModel explorerViewModel = this.this$0;
            ExplorerViewModel.E(explorerViewModel, "/Memories/MemoriesAlbumSet", this.$entrance, 5, explorerViewModel.k, new a(explorerViewModel), new b(this.this$0), new c(this.this$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((qg7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: ExplorerViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ExplorerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ExplorerViewModel explorerViewModel) {
            super(1);
            this.this$0 = explorerViewModel;
        }

        public final void invoke(int i) {
            sum.a("loadMemoryData: count: ", i, "ExplorerViewModel", null);
            this.this$0.t.f7575a.postValue(Integer.valueOf(i));
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }
}
