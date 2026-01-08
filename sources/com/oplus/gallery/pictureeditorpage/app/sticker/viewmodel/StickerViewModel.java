package com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel;

import android.app.Application;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.jkh;
import com.oplus.aiunit.vision.kal;
import com.oplus.aiunit.vision.ual;
import com.oplus.aiunit.vision.v9l;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.foundation.util.lifecycle.SingleLiveEvent;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: StickerViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/sticker/viewmodel/StickerViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStickerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/sticker/viewmodel/StickerViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,405:1\n2634#2:406\n2634#2:409\n2634#2:411\n2634#2:414\n2634#2:417\n2634#2:419\n2634#2:421\n766#2:423\n857#2,2:424\n1549#2:427\n1620#2,3:428\n766#2:431\n857#2,2:432\n1549#2:434\n1620#2,3:435\n766#2:438\n857#2,2:439\n1549#2:441\n1620#2,3:442\n1774#2,4:445\n1774#2,4:449\n1#3:407\n1#3:408\n1#3:410\n1#3:412\n1#3:413\n1#3:415\n1#3:416\n1#3:418\n1#3:420\n1#3:422\n1#3:426\n*S KotlinDebug\n*F\n+ 1 StickerViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/sticker/viewmodel/StickerViewModel\n*L\n161#1:406\n171#1:409\n188#1:411\n197#1:414\n207#1:417\n220#1:419\n231#1:421\n244#1:423\n244#1:424,2\n244#1:427\n244#1:428,3\n272#1:431\n272#1:432,2\n272#1:434\n272#1:435,3\n273#1:438\n273#1:439,2\n273#1:441\n273#1:442,3\n298#1:445,4\n312#1:449,4\n161#1:407\n171#1:410\n188#1:412\n197#1:415\n207#1:418\n220#1:420\n231#1:422\n*E\n"})
/* loaded from: classes10.dex */
public final class StickerViewModel extends BaseViewModel {
    public final ual b;
    public final MutableLiveData<List<StickerItem>> c;
    public final MutableLiveData d;
    public final MutableLiveData<List<StickerItem>> e;
    public final MutableLiveData f;
    public final MutableLiveData<jkh> h;
    public final SingleLiveEvent<StickerItem> i;
    public final SingleLiveEvent j;
    public final LiveData<Map<Integer, List<StickerItem>>> k;

    /* renamed from: a  reason: collision with root package name */
    public final int f15317a = 1;
    public final MutableLiveData<StickerItem> g = new MutableLiveData<>();

    /* compiled from: StickerViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$1", f = "StickerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StickerViewModel this$0;

        /* compiled from: StickerViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$1$2", f = "StickerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nStickerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/sticker/viewmodel/StickerViewModel$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,405:1\n1549#2:406\n1620#2,3:407\n*S KotlinDebug\n*F\n+ 1 StickerViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/sticker/viewmodel/StickerViewModel$1$2\n*L\n126#1:406\n126#1:407,3\n*E\n"})
        /* renamed from: com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0989a extends SuspendLambda implements Function2<List<? extends StickerItem>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ StickerViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0989a(StickerViewModel stickerViewModel, Continuation<? super C0989a> continuation) {
                super(2, continuation);
                this.this$0 = stickerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0989a aVar = new C0989a(this.this$0, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(List<? extends StickerItem> list, Continuation<? super Unit> continuation) {
                return invoke((List<StickerItem>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<StickerItem> list = (List) this.L$0;
                    if (list.size() > 15) {
                        List<StickerItem> takeLast = CollectionsKt.takeLast(list, list.size() - 15);
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(takeLast, 10));
                        for (StickerItem stickerItem : takeLast) {
                            arrayList.add(Boxing.boxInt(stickerItem.getId()));
                        }
                        ual ual = this.this$0.b;
                        ual.getClass();
                        Intrinsics.checkNotNullParameter(arrayList, "idList");
                        ual.f10725a.j(arrayList);
                    } else {
                        this.this$0.c.postValue(list);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(List<StickerItem> list, Continuation<? super Unit> continuation) {
                return ((C0989a) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: StickerViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$1$3", f = "StickerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<v9l, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ StickerViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(StickerViewModel stickerViewModel, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = stickerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.this$0, continuation);
                bVar.L$0 = obj;
                return bVar;
            }

            public final Object invoke(v9l v9l, Continuation<? super Unit> continuation) {
                return ((b) create(v9l, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.e.postValue(CollectionsKt.asReversedMutable(((v9l) this.L$0).b));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(StickerViewModel stickerViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = stickerViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.this$0, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                MutableLiveData<StickerItem> mutableLiveData = this.this$0.g;
                StickerItem stickerItem = new StickerItem();
                stickerItem.setName("sticker-enter-custom");
                stickerItem.setPosition(0);
                stickerItem.setStickerCategoryId("custom");
                stickerItem.setThumbnailPath("ic_sticker_enter_custom");
                stickerItem.setBuildIn(2);
                mutableLiveData.postValue(stickerItem);
                FlowKt.launchIn(FlowKt.onEach(this.this$0.b.f10725a.o(), new C0989a(this.this$0, null)), coroutineScope);
                StickerViewModel stickerViewModel = this.this$0;
                FlowKt.launchIn(FlowKt.onEach(stickerViewModel.b.b.n(stickerViewModel.f15317a), new b(this.this$0, null)), coroutineScope);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: StickerViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel", f = "StickerViewModel.kt", i = {0}, l = {142}, m = "getAllStickerItemsByCategory", n = {"allStickerItem"}, s = {"L$0"})
    /* loaded from: classes10.dex */
    public static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ StickerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(StickerViewModel stickerViewModel, Continuation<? super b> continuation) {
            super(continuation);
            this.this$0 = stickerViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.C(this);
        }
    }

    /* compiled from: StickerViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$getAllStickerItemsByCategory$2", f = "StickerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<List<StickerItem>> $allStickerItem;
        int label;
        final /* synthetic */ StickerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<List<StickerItem>> list, StickerViewModel stickerViewModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$allStickerItem = list;
            this.this$0 = stickerViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$allStickerItem, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$allStickerItem.add(0, this.this$0.b.f10725a.k());
                for (v9l v9l : this.this$0.b.b.m()) {
                    this.$allStickerItem.add(v9l.b);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: StickerViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel", f = "StickerViewModel.kt", i = {}, l = {349}, m = "getStickerNameTupleById", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class d extends ContinuationImpl {
        int I$0;
        int I$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ StickerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(StickerViewModel stickerViewModel, Continuation<? super d> continuation) {
            super(continuation);
            this.this$0 = stickerViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.D(0, null, this);
        }
    }

    /* compiled from: StickerViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$getStickerNameTupleById$deferred$1", f = "StickerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends kal>>, Object> {
        final /* synthetic */ List<String> $idList;
        int label;
        final /* synthetic */ StickerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<String> list, StickerViewModel stickerViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$idList = list;
            this.this$0 = stickerViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$idList, this.this$0, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends kal>> continuation) {
            return invoke(coroutineScope, (Continuation<? super List<kal>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List take = CollectionsKt.take(this.$idList, 10);
                ual ual = this.this$0.b;
                ual.getClass();
                Intrinsics.checkNotNullParameter(take, "idList");
                return ual.f10725a.q(take);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<kal>> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: StickerViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<jkh, LiveData<Map<Integer, List<StickerItem>>>> {
        final /* synthetic */ StickerViewModel this$0;

        /* compiled from: StickerViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<List<StickerItem>, Map<Integer, List<StickerItem>>> {
            final /* synthetic */ StickerViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(StickerViewModel stickerViewModel) {
                super(1);
                this.this$0 = stickerViewModel;
            }

            public final Map<Integer, List<StickerItem>> invoke(List<StickerItem> list) {
                ArrayList arrayList = new ArrayList();
                Intrinsics.checkNotNull(list);
                arrayList.addAll(CollectionsKt.take(list, 15));
                this.this$0.getClass();
                return MapsKt.mapOf(new Pair(0, arrayList));
            }
        }

        /* compiled from: StickerViewModel.kt */
        @SourceDebugExtension({"SMAP\nStickerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/sticker/viewmodel/StickerViewModel$stickerByPosition$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,405:1\n1#2:406\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<List<StickerItem>, Map<Integer, List<StickerItem>>> {
            final /* synthetic */ StickerViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(StickerViewModel stickerViewModel) {
                super(1);
                this.this$0 = stickerViewModel;
            }

            public final Map<Integer, List<StickerItem>> invoke(List<StickerItem> list) {
                ArrayList arrayList = new ArrayList();
                StickerItem value = this.this$0.g.getValue();
                if (value != null) {
                    arrayList.add(value);
                }
                Intrinsics.checkNotNull(list);
                arrayList.addAll(list);
                return MapsKt.mapOf(new Pair(Integer.valueOf(this.this$0.f15317a), arrayList));
            }
        }

        /* compiled from: StickerViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function1<v9l, Map<Integer, List<StickerItem>>> {
            public static final c INSTANCE = new c();

            public c() {
                super(1);
            }

            public final Map<Integer, List<StickerItem>> invoke(v9l v9l) {
                Intrinsics.checkNotNullParameter(v9l, "stickerItems");
                return MapsKt.mapOf(new Pair(Integer.valueOf(v9l.f11158a.d), v9l.b));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(StickerViewModel stickerViewModel) {
            super(1);
            this.this$0 = stickerViewModel;
        }

        /* renamed from: invoke-TY7LwDs  reason: not valid java name */
        public final LiveData<Map<Integer, List<StickerItem>>> invoke(jkh jkh) {
            boolean z;
            this.this$0.getClass();
            boolean z2 = true;
            boolean z3 = false;
            if (jkh != null && jkh.f5934a == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StickerViewModel stickerViewModel = this.this$0;
                return Transformations.map(stickerViewModel.c, new a(stickerViewModel));
            }
            StickerViewModel stickerViewModel2 = this.this$0;
            int i = stickerViewModel2.f15317a;
            if (jkh != null) {
                if (jkh.f5934a != i) {
                    z2 = false;
                }
                z3 = z2;
            }
            if (z3) {
                return Transformations.map(stickerViewModel2.e, new b(stickerViewModel2));
            }
            Intrinsics.checkNotNull(jkh);
            return Transformations.map(FlowLiveDataConversions.asLiveData$default(stickerViewModel2.b.b.n(jkh.f5934a), (CoroutineContext) null, 0, 3, (Object) null), c.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StickerViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        StickerDatabase.Companion companion = StickerDatabase.f15028a;
        this.b = new ual(companion.a(getContext()).d(), companion.a(getContext()).c());
        MutableLiveData<List<StickerItem>> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        MutableLiveData<List<StickerItem>> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        this.f = mutableLiveData2;
        MutableLiveData<jkh> mutableLiveData3 = new MutableLiveData<>();
        this.h = mutableLiveData3;
        SingleLiveEvent<StickerItem> singleLiveEvent = new SingleLiveEvent<>();
        this.i = singleLiveEvent;
        this.j = singleLiveEvent;
        this.k = Transformations.switchMap(mutableLiveData3, new f(this));
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new a(this, null), 2, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object C(kotlin.coroutines.Continuation<? super java.util.List<java.util.List<com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem>>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel.b
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$b r0 = (com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel.b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$b r0 = new com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$b
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r6 = r0.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x004f
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            java.util.ArrayList r7 = com.oplus.aiunit.vision.tu4.a(r7)
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$c r4 = new com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$c
            r5 = 0
            r4.<init>(r7, r6, r5)
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r6 != r1) goto L_0x004e
            return r1
        L_0x004e:
            r6 = r7
        L_0x004f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel.C(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object D(int r11, java.util.List<java.lang.String> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel.d
            if (r0 == 0) goto L_0x0013
            r0 = r13
            com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$d r0 = (com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel.d) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$d r0 = new com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$d
            r0.<init>(r10, r13)
        L_0x0018:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            int r10 = r0.I$1
            int r11 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x005c
        L_0x002d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0035:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlinx.coroutines.CoroutineScope r4 = androidx.lifecycle.ViewModelKt.getViewModelScope(r10)
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getIO()
            r6 = 0
            com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$e r7 = new com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$e
            r13 = 0
            r7.<init>(r12, r10, r13)
            r8 = 2
            r9 = 0
            kotlinx.coroutines.Deferred r10 = kotlinx.coroutines.BuildersKt.async$default(r4, r5, r6, r7, r8, r9)
            int r11 = r11 + r3
            r0.I$0 = r11
            r0.I$1 = r3
            r0.label = r3
            java.lang.Object r13 = r10.await(r0)
            if (r13 != r1) goto L_0x005b
            return r1
        L_0x005b:
            r10 = r3
        L_0x005c:
            if (r10 == 0) goto L_0x005f
            goto L_0x0060
        L_0x005f:
            r3 = 0
        L_0x0060:
            java.util.List r13 = (java.util.List) r13
            kotlin.Lazy r10 = com.oplus.aiunit.vision.cbl.f2714a
            java.lang.String r10 = "stickerInfoList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
            kotlin.Lazy r11 = com.oplus.aiunit.vision.cbl.f2714a
            java.lang.Object r11 = r11.getValue()
            java.util.concurrent.ConcurrentHashMap r11 = (java.util.concurrent.ConcurrentHashMap) r11
            com.oplus.aiunit.vision.x9l r12 = new com.oplus.aiunit.vision.x9l
            r12.<init>(r3, r13)
            r11.put(r10, r12)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel.D(int, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
