package com.oplus.aiunit.vision;

import androidx.collection.LruCache;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.brf;
import com.oplus.aiunit.vision.jj5;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus;
import com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PhotoDetailsViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/details/PhotoDetailsViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,478:1\n1#2:479\n13309#3,2:480\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/details/PhotoDetailsViewModel\n*L\n326#1:480,2\n*E\n"})
/* loaded from: classes7.dex */
public final class brf extends lyg {
    public final PhotoViewModel c;
    public final Function1<Integer, qlc> e;
    public boolean q;
    public final int d = 256;
    public final MutableStateFlow<PhotoInfo> f = StateFlowKt.MutableStateFlow(null);
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final com.oplus.gallery.photo_page.viewmodel.details.a[] h = new com.oplus.gallery.photo_page.viewmodel.details.a[256];
    public final irf i = new irf(this);
    public final AtomicReference<com.oplus.gallery.photo_page.viewmodel.details.a> j = new AtomicReference<>();
    public final MutableLiveData<Boolean> k = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<Boolean> l = new MutableLiveData<>();
    public final MutableLiveData<Boolean> m = new MutableLiveData<>();
    public final MutableLiveData<DetailsPanelTransitionStatus> n = new MutableLiveData<>();
    public final MutableLiveData<Integer> o = new MutableLiveData<>(0);
    public final MutableLiveData<DetailsTransitionController.DisplayState> p = new MutableLiveData<>();
    public final LruCache<String, xmf> r = new LruCache<>(128);
    public boolean s = true;
    public final MutableLiveData<PanelContractEffectState> t = new MutableLiveData<>();
    public final Lazy u = LazyKt.lazy(new Function0<Flow<? extends jj5>>() { // from class: com.oplus.gallery.photo_page.viewmodel.details.PhotoDetailsViewModel$diffedFocusViewDataWhenRenderedAndIdle$2
        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            MutableStateFlow<jj5> mutableStateFlow = brf.this.c.H().f;
            Flow[] flowArr = {brf.this.c.S().w, brf.this.c.S().D, brf.this.c.S().P};
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.add(mutableStateFlow);
            spreadBuilder.addSpread(flowArr);
            return FlowKt.distinctUntilChanged(FlowKt.flow(new PhotoDetailsViewModel$diffedFocusViewDataWhenRenderedAndIdle$2$invoke$$inlined$activeWhen$1((Flow[]) spreadBuilder.toArray(new Flow[spreadBuilder.size()]), null)));
        }
    });

    /* compiled from: PhotoDetailsViewModel.kt */
    /* loaded from: classes7.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2481a;

        static {
            int[] iArr = new int[DetailsPanelTransitionStatus.values().length];
            try {
                iArr[DetailsPanelTransitionStatus.EnterStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailsPanelTransitionStatus.ExitEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2481a = iArr;
        }
    }

    /* compiled from: PhotoDetailsViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enter;
        final /* synthetic */ boolean $withAnim;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, boolean z2) {
            super(0);
            this.$enter = z;
            this.$withAnim = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[changeDetailsMode] <isInDetailsMode> will update. enter=" + this.$enter + ", withAnim=" + this.$withAnim;
        }
    }

    /* compiled from: PhotoDetailsViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $focusSlotOffset;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2) {
            super(0);
            this.$slot = i;
            this.$focusSlotOffset = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadPhotoDetailsBySlot] can't load photoItemViewData, slot=" + this.$slot + ", focusSlot offset=" + this.$focusSlotOffset;
        }
    }

    /* compiled from: PhotoDetailsViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.details.PhotoDetailsViewModel$onBind$1", f = "PhotoDetailsViewModel.kt", i = {}, l = {EventType.SCENE_MODE_HOLIDAY}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ brf this$0;

        /* compiled from: PhotoDetailsViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ brf f2482a;

            public a(brf brf) {
                this.f2482a = brf;
            }

            /* JADX WARNING: Removed duplicated region for block: B:35:0x009d  */
            /* JADX WARNING: Removed duplicated region for block: B:36:0x00a4  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r19, kotlin.coroutines.Continuation r20) {
                /*
                // Method dump skipped, instructions count: 336
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.brf.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(brf brf, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = brf;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                j H = this.this$0.c.H();
                Intrinsics.checkNotNullParameter(H, "<this>");
                a aVar = new a(this.this$0);
                this.label = 1;
                if (u38.b((Flow) H.r().f.getValue(), aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoDetailsViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.details.PhotoDetailsViewModel$onBind$2", f = "PhotoDetailsViewModel.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ brf this$0;

        /* compiled from: PhotoDetailsViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ brf f2483a;

            public a(brf brf) {
                this.f2483a = brf;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                jj5 jj5 = (jj5) obj;
                brf brf = this.f2483a;
                brf.m(e7j.g(brf.c.H()));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(brf brf, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = brf;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<jj5> mutableStateFlow = this.this$0.c.H().f;
                a aVar = new a(this.this$0);
                this.label = 1;
                if (u38.b(mutableStateFlow, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public brf(PhotoViewModel photoViewModel, d3g d3g) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        this.c = photoViewModel;
        this.e = d3g;
    }

    public static boolean j(brf brf) {
        PanelContractEffectState value = brf.t.getValue();
        if (value == PanelContractEffectState.EXPAND_EFFECT_STARTED || value == PanelContractEffectState.COLLAPSE_EFFECT_STOPPED) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void b() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new d(this, null), 2, null);
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new e(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void d() {
        super.d();
        com.oplus.gallery.photo_page.viewmodel.details.a[] aVarArr = this.h;
        for (com.oplus.gallery.photo_page.viewmodel.details.a aVar : aVarArr) {
            if (aVar != null) {
                aVar.b();
            }
        }
        this.r.evictAll();
    }

    public final void h(boolean z, boolean z2) {
        kg8.c("PhotoDetailsViewModel", 3, new b(z, z2));
        this.s = z2;
        bd2.f(this.l, Boolean.valueOf(z));
    }

    public final boolean i() {
        boolean z;
        PhotoPageManagementViewModel.PageTransitionState value = this.c.S().C.getValue();
        if (value == null || !value.isPresented()) {
            z = false;
        } else {
            z = true;
        }
        if (!z || this.q) {
            return false;
        }
        return true;
    }

    public final xmf m(int i) {
        PhotoItemViewData photoItemViewData;
        PhotoItemViewData photoItemViewData2;
        double[] dArr;
        boolean z;
        PhotoViewModel photoViewModel = this.c;
        v2h i2 = e7j.i(photoViewModel.H());
        double[] dArr2 = null;
        if (i2 == null || (photoItemViewData = i2.a(i)) == null) {
            kg8.H("PhotoDetailsViewModel", 3, new jrf(i, this));
            photoItemViewData = null;
        }
        if (photoItemViewData == null) {
            kg8.H("PhotoDetailsViewModel", 3, new c(i, e7j.g(photoViewModel.H()) - i));
            return null;
        }
        String str = photoItemViewData.c;
        Intrinsics.checkNotNullParameter(str, "mediaPath");
        LruCache<String, xmf> lruCache = this.r;
        xmf xmf = lruCache.get(str);
        if (xmf == null) {
            xmf xmf2 = new xmf(photoViewModel, photoItemViewData, this);
            lruCache.put(str, xmf2);
            return xmf2;
        }
        boolean z2 = true;
        if (Intrinsics.areEqual(str, xmf.b.c) && photoItemViewData.d == (photoItemViewData2 = xmf.b).d) {
            if (Intrinsics.areEqual(photoItemViewData.h, photoItemViewData2.h)) {
                if (Intrinsics.areEqual(photoItemViewData.f, xmf.b.f)) {
                    ExtraMap extraMap = photoItemViewData.k;
                    if (Intrinsics.areEqual(extraMap.get((Object) "fileSize"), xmf.b.k.get((Object) "fileSize")) && Intrinsics.areEqual(extraMap.get((Object) "dateModifiedInSec"), xmf.b.k.get((Object) "dateModifiedInSec"))) {
                        Object obj = extraMap.get((Object) "latLong");
                        if (obj instanceof double[]) {
                            dArr = (double[]) obj;
                        } else {
                            dArr = null;
                        }
                        if (dArr != null) {
                            Object obj2 = xmf.b.k.get((Object) "latLong");
                            if (obj2 instanceof double[]) {
                                dArr2 = (double[]) obj2;
                            }
                            if (!Arrays.equals(dArr, dArr2)) {
                                z = true;
                                if (!z && photoItemViewData.j == xmf.b.j) {
                                    z2 = false;
                                }
                            }
                        }
                        z = false;
                        if (!z) {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (!z2) {
            return xmf;
        }
        xmf.u(photoItemViewData);
        return xmf;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0034, code lost:
        if (r0 != false) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0042, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4.l.getValue(), java.lang.Boolean.TRUE) != false) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0045, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0046, code lost:
        if (r3 == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0048, code lost:
        h(false, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004b, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        return;
     */
    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onStop() {
        /*
            r4 = this;
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r4.c
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r1 = r0.S()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$JumpablePage> r1 = r1.h
            java.lang.Object r1 = r1.getValue()
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$JumpablePage r1 = (com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel.JumpablePage) r1
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x001a
            boolean r1 = r1.isEditorPage()
            if (r1 != r3) goto L_0x001a
            r1 = r3
            goto L_0x001b
        L_0x001a:
            r1 = r2
        L_0x001b:
            if (r1 != 0) goto L_0x0036
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r0 = r0.S()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$JumpablePage> r0 = r0.h
            java.lang.Object r0 = r0.getValue()
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$JumpablePage r0 = (com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel.JumpablePage) r0
            if (r0 == 0) goto L_0x0033
            boolean r0 = r0.isSynthesisGifPage()
            if (r0 != r3) goto L_0x0033
            r0 = r3
            goto L_0x0034
        L_0x0033:
            r0 = r2
        L_0x0034:
            if (r0 == 0) goto L_0x0045
        L_0x0036:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r4.l
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r3 = r2
        L_0x0046:
            if (r3 == 0) goto L_0x004b
            r4.h(r2, r2)
        L_0x004b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.brf.onStop():void");
    }
}
