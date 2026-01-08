package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.explorepage.ExplorerViewModel;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ExplorerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.explorepage.ExplorerViewModel$loadPersonData$1", f = "ExplorerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class rg7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $entrance;
    int label;
    final /* synthetic */ ExplorerViewModel this$0;

    /* compiled from: ExplorerViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ExplorerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ExplorerViewModel explorerViewModel) {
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
            this.this$0.q.c.postValue(xxb.b(Integer.valueOf(i)));
        }
    }

    /* compiled from: ExplorerViewModel.kt */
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
            ExplorerViewModel explorerViewModel = this.this$0;
            explorerViewModel.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(explorerViewModel, tfj.i(Dispatchers.INSTANCE), null, new xg7(explorerViewModel, null), 2, null);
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
            if (i < 4) {
                Arrays.fill(this.this$0.h, i, 4, (Object) null);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rg7(ExplorerViewModel explorerViewModel, String str, Continuation<? super rg7> continuation) {
        super(2, continuation);
        this.this$0 = explorerViewModel;
        this.$entrance = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rg7(this.this$0, this.$entrance, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ExplorerViewModel explorerViewModel = this.this$0;
            ExplorerViewModel.E(explorerViewModel, "/Person/ExplorePersonAlbumSet", this.$entrance, 4, explorerViewModel.h, new a(explorerViewModel), new b(this.this$0), new c(this.this$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rg7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
