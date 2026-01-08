package com.oplus.aiunit.vision;

import com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseSharedAlbumListViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel$onReloading$1", f = "BaseSharedAlbumListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class nv1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BaseSharedAlbumListViewModel<Object, Object> this$0;

    /* compiled from: BaseSharedAlbumListViewModel.kt */
    @SourceDebugExtension({"SMAP\nBaseSharedAlbumListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSharedAlbumListViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/BaseSharedAlbumListViewModel$onReloading$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1549#2:195\n1620#2,3:196\n*S KotlinDebug\n*F\n+ 1 BaseSharedAlbumListViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/BaseSharedAlbumListViewModel$onReloading$1$1\n*L\n120#1:195\n120#1:196,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<List<Object>, Unit> {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ BaseSharedAlbumListViewModel<Object, Object> this$0;

        /* compiled from: BaseSharedAlbumListViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel$onReloading$1$1$1", f = "BaseSharedAlbumListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.nv1$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0359a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isRefresh;
            final /* synthetic */ List<Object> $result;
            final /* synthetic */ List<Object> $viewDataList;
            int label;
            final /* synthetic */ BaseSharedAlbumListViewModel<Object, Object> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0359a(BaseSharedAlbumListViewModel<Object, Object> baseSharedAlbumListViewModel, boolean z, List<Object> list, List<Object> list2, Continuation<? super C0359a> continuation) {
                super(2, continuation);
                this.this$0 = baseSharedAlbumListViewModel;
                this.$isRefresh = z;
                this.$result = list;
                this.$viewDataList = list2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0359a(this.this$0, this.$isRefresh, this.$result, this.$viewDataList, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.H(this.$result, this.$viewDataList, this.$isRefresh);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0359a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoroutineScope coroutineScope, BaseSharedAlbumListViewModel<Object, Object> baseSharedAlbumListViewModel, boolean z) {
            super(1);
            this.$$this$launch = coroutineScope;
            this.this$0 = baseSharedAlbumListViewModel;
            this.$isRefresh = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<Object> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<Object> list) {
            ArrayList arrayList;
            if (list != null) {
                List<Object> list2 = list;
                BaseSharedAlbumListViewModel<Object, Object> baseSharedAlbumListViewModel = this.this$0;
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (Object obj : list2) {
                    arrayList.add(baseSharedAlbumListViewModel.E(obj));
                }
            } else {
                arrayList = null;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.$$this$launch, Dispatchers.getMain(), null, new C0359a(this.this$0, this.$isRefresh, list, arrayList, null), 2, null);
        }
    }

    /* compiled from: BaseSharedAlbumListViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ BaseSharedAlbumListViewModel<Object, Object> this$0;

        /* compiled from: BaseSharedAlbumListViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel$onReloading$1$2$1", f = "BaseSharedAlbumListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $code;
            final /* synthetic */ boolean $isRefresh;
            final /* synthetic */ String $msg;
            int label;
            final /* synthetic */ BaseSharedAlbumListViewModel<Object, Object> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseSharedAlbumListViewModel<Object, Object> baseSharedAlbumListViewModel, boolean z, int i, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = baseSharedAlbumListViewModel;
                this.$isRefresh = z;
                this.$code = i;
                this.$msg = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$isRefresh, this.$code, this.$msg, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    BaseSharedAlbumListViewModel<Object, Object> baseSharedAlbumListViewModel = this.this$0;
                    baseSharedAlbumListViewModel.f.postValue(Integer.valueOf(this.$code));
                    baseSharedAlbumListViewModel.f15451a = false;
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoroutineScope coroutineScope, BaseSharedAlbumListViewModel<Object, Object> baseSharedAlbumListViewModel, boolean z) {
            super(2);
            this.$$this$launch = coroutineScope;
            this.this$0 = baseSharedAlbumListViewModel;
            this.$isRefresh = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, String str) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.$$this$launch, Dispatchers.getMain(), null, new a(this.this$0, this.$isRefresh, i, str, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nv1(BaseSharedAlbumListViewModel<Object, Object> baseSharedAlbumListViewModel, boolean z, Continuation<? super nv1> continuation) {
        super(2, continuation);
        this.this$0 = baseSharedAlbumListViewModel;
        this.$isRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        nv1 nv1 = new nv1(this.this$0, this.$isRefresh, continuation);
        nv1.L$0 = obj;
        return nv1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ((kpi) this.this$0.b.getValue()).b(new b(coroutineScope, this.this$0, this.$isRefresh), new a(coroutineScope, this.this$0, this.$isRefresh));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((nv1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
