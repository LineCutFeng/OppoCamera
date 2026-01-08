package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.cobox.components.PlaybackOrder;
import com.oplus.gallery.collagepage.R$string;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollageLivePhotoToolViewModel.kt */
@SourceDebugExtension({"SMAP\nCollageLivePhotoToolViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageLivePhotoToolViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/menu/CollageLivePhotoToolViewModel\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n215#2:198\n216#2:200\n1#3:199\n*S KotlinDebug\n*F\n+ 1 CollageLivePhotoToolViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/menu/CollageLivePhotoToolViewModel\n*L\n131#1:198\n131#1:200\n*E\n"})
/* loaded from: classes8.dex */
public final class pb4 {
    public static final Lazy<Integer> i = LazyKt.lazy(b.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f8410a;
    public final MutableStateFlow<PlaybackOrder> b;
    public final MutableStateFlow<Integer> c;
    public boolean d;
    public final LinkedHashMap e = new LinkedHashMap();
    public final StateFlow<Boolean> f;
    public final MutableStateFlow g;
    public final Map<Integer, Integer> h;

    /* compiled from: CollageLivePhotoToolViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.menu.CollageLivePhotoToolViewModel$1", f = "CollageLivePhotoToolViewModel.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ pb4 this$0;

        /* compiled from: CollageLivePhotoToolViewModel.kt */
        @SourceDebugExtension({"SMAP\nCollageLivePhotoToolViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageLivePhotoToolViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/menu/CollageLivePhotoToolViewModel$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n13309#2,2:198\n1#3:200\n*S KotlinDebug\n*F\n+ 1 CollageLivePhotoToolViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/menu/CollageLivePhotoToolViewModel$1$1\n*L\n70#1:198,2\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.pb4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0386a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ pb4 f8411a;

            public C0386a(pb4 pb4) {
                this.f8411a = pb4;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                pb4 pb4;
                int i;
                long j;
                List list = (List) obj;
                if (!list.isEmpty()) {
                    PlaybackOrder[] values = PlaybackOrder.values();
                    int length = values.length;
                    boolean z = false;
                    int i2 = 0;
                    while (true) {
                        pb4 = this.f8411a;
                        if (i2 >= length) {
                            break;
                        }
                        PlaybackOrder playbackOrder = values[i2];
                        LinkedHashMap linkedHashMap = pb4.e;
                        Integer boxInt = Boxing.boxInt(playbackOrder.ordinal());
                        if (d.f8412a[playbackOrder.ordinal()] == 1) {
                            j = CollectionsKt.sumOfLong(list);
                        } else {
                            j = ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) list)).longValue();
                        }
                        linkedHashMap.put(boxInt, Boxing.boxLong(j));
                        i2++;
                    }
                    LinkedHashMap linkedHashMap2 = pb4.e;
                    MutableStateFlow<PlaybackOrder> mutableStateFlow = pb4.b;
                    Long l = (Long) linkedHashMap2.get(Boxing.boxInt(mutableStateFlow.getValue().ordinal()));
                    if (l != null) {
                        if (l.longValue() > ((long) pb4.i.getValue().intValue())) {
                            z = true;
                        }
                        if (!z) {
                            l = null;
                        }
                        if (l != null) {
                            l.longValue();
                            mutableStateFlow.setValue(PlaybackOrder.Once);
                            Integer num = pb4.h.get(Boxing.boxInt(mutableStateFlow.getValue().ordinal()));
                            MutableStateFlow<Integer> mutableStateFlow2 = pb4.c;
                            if (num != null) {
                                i = num.intValue();
                            } else {
                                i = mutableStateFlow2.getValue().intValue();
                            }
                            mutableStateFlow2.setValue(Boxing.boxInt(i));
                            PlaybackOrder value = mutableStateFlow.getValue();
                            CollageViewModel collageViewModel = pb4.f8410a;
                            collageViewModel.getClass();
                            Intrinsics.checkNotNullParameter(value, "playbackOrder");
                            collageViewModel.D.d(new mi4(value));
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(pb4 pb4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = pb4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<List<Long>> mutableStateFlow = this.this$0.f8410a.I().d;
                C0386a aVar = new C0386a(this.this$0);
                this.label = 1;
                if (mutableStateFlow.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CollageLivePhotoToolViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.f("collage_support_edit_max_olive_duration", 0));
        }
    }

    /* compiled from: CollageLivePhotoToolViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c {
    }

    /* compiled from: CollageLivePhotoToolViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8412a;

        static {
            int[] iArr = new int[PlaybackOrder.values().length];
            try {
                iArr[PlaybackOrder.Sequence.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f8412a = iArr;
        }
    }

    /* compiled from: CollageLivePhotoToolViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.menu.CollageLivePhotoToolViewModel$isLivePhotoToolEnable$1", f = "CollageLivePhotoToolViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function3<CollageInputArgumentViewModel.CollageType, List<? extends fue>, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public e(Continuation<? super e> continuation) {
            super(3, continuation);
        }

        public final Object invoke(CollageInputArgumentViewModel.CollageType collageType, List<fue> list, Continuation<? super Boolean> continuation) {
            e eVar = new e(continuation);
            eVar.L$0 = collageType;
            eVar.L$1 = list;
            return eVar.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            boolean z2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CollageInputArgumentViewModel.CollageType collageType = (CollageInputArgumentViewModel.CollageType) this.L$0;
                List list = (List) this.L$1;
                boolean z3 = false;
                if (collageType == CollageInputArgumentViewModel.CollageType.LivePhoto) {
                    Intrinsics.checkNotNullParameter(list, "userAssetPaths");
                    List<fue> list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        for (fue fue : list2) {
                            qlc h = fwb.h(fue);
                            if (!(h instanceof qlc)) {
                                h = null;
                            }
                            if (h != null) {
                                z2 = vlc.r(h);
                                continue;
                            } else {
                                z2 = false;
                                continue;
                            }
                            if (z2) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    if (z) {
                        z3 = true;
                    }
                }
                return Boxing.boxBoolean(z3);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CollageInputArgumentViewModel.CollageType collageType, List<? extends fue> list, Continuation<? super Boolean> continuation) {
            return invoke(collageType, (List<fue>) list, continuation);
        }
    }

    static {
        new c();
    }

    public pb4(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f8410a = collageViewModel;
        PlaybackOrder playbackOrder = PlaybackOrder.Once;
        this.b = StateFlowKt.MutableStateFlow(playbackOrder);
        int i2 = R$string.collage_playback_single;
        this.c = StateFlowKt.MutableStateFlow(Integer.valueOf(i2));
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageViewModel), Dispatchers.getMain().getImmediate(), null, new a(this, null), 2, null);
        this.f = FlowKt.stateIn(FlowKt.combine(collageViewModel.I().b, collageViewModel.I().c, new e(null)), ViewModelKt.getViewModelScope(collageViewModel), SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        this.g = collageViewModel.J().g;
        this.h = MapsKt.mapOf(TuplesKt.to(Integer.valueOf(playbackOrder.ordinal()), Integer.valueOf(i2)), TuplesKt.to(Integer.valueOf(PlaybackOrder.Loop.ordinal()), Integer.valueOf(R$string.collage_playback_loop)), TuplesKt.to(Integer.valueOf(PlaybackOrder.Sequence.ordinal()), Integer.valueOf(R$string.collage_playback_sequence)));
    }
}
