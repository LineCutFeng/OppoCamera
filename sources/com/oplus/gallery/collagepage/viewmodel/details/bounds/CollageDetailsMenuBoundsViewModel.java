package com.oplus.gallery.collagepage.viewmodel.details.bounds;

import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.a84;
import com.oplus.aiunit.vision.ai4;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.xh4;
import com.oplus.aiunit.vision.yh4;
import com.oplus.aiunit.vision.zh4;
import com.oplus.gallery.collagepage.R$string;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollageDetailsMenuBoundsViewModel.kt */
@SourceDebugExtension({"SMAP\nCollageDetailsMenuBoundsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageDetailsMenuBoundsViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/details/bounds/CollageDetailsMenuBoundsViewModel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n13404#2,3:222\n1549#3:225\n1620#3,3:226\n1549#3:229\n1620#3,3:230\n*S KotlinDebug\n*F\n+ 1 CollageDetailsMenuBoundsViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/details/bounds/CollageDetailsMenuBoundsViewModel\n*L\n108#1:222,3\n125#1:225\n125#1:226,3\n152#1:229\n152#1:230,3\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageDetailsMenuBoundsViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f13873a;
    public final List<b> b = CollectionsKt.listOf((Object[]) new b[]{new b(BoundsEditType.MARGIN_CTRL, R$string.collage_outer_frame), new b(BoundsEditType.PADDING_CTRL, R$string.collage_inner_frame), new b(BoundsEditType.CORNER_CTRL, R$string.collage_rounded_corners)});
    public final MutableStateFlow<c> c = StateFlowKt.MutableStateFlow(new c(null, null));
    public final MutableStateFlow<c> d = StateFlowKt.MutableStateFlow(new c(null, null));
    public volatile c e;

    /* compiled from: CollageDetailsMenuBoundsViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/collagepage/viewmodel/details/bounds/CollageDetailsMenuBoundsViewModel$BoundsEditType;", "", "defaultProgressInDetail", "", "defaultProgress", "(Ljava/lang/String;III)V", "getDefaultProgress", "()I", "getDefaultProgressInDetail", "MARGIN_CTRL", "PADDING_CTRL", "CORNER_CTRL", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class BoundsEditType extends Enum<BoundsEditType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BoundsEditType[] $VALUES;
        private final int defaultProgress;
        private final int defaultProgressInDetail;
        public static final BoundsEditType MARGIN_CTRL = new BoundsEditType("MARGIN_CTRL", 0, 30, 0);
        public static final BoundsEditType PADDING_CTRL = new BoundsEditType("PADDING_CTRL", 1, 30, 0);
        public static final BoundsEditType CORNER_CTRL = new BoundsEditType("CORNER_CTRL", 2, 0, 0);

        private static final /* synthetic */ BoundsEditType[] $values() {
            return new BoundsEditType[]{MARGIN_CTRL, PADDING_CTRL, CORNER_CTRL};
        }

        static {
            BoundsEditType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BoundsEditType(String str, int i, int i2, int i3) {
            this.defaultProgressInDetail = i2;
            this.defaultProgress = i3;
        }

        public static EnumEntries<BoundsEditType> getEntries() {
            return $ENTRIES;
        }

        public static BoundsEditType valueOf(String str) {
            return (BoundsEditType) Enum.valueOf(BoundsEditType.class, str);
        }

        public static BoundsEditType[] values() {
            return (BoundsEditType[]) $VALUES.clone();
        }

        public final int getDefaultProgress() {
            return this.defaultProgress;
        }

        public final int getDefaultProgressInDetail() {
            return this.defaultProgressInDetail;
        }
    }

    /* compiled from: CollageDetailsMenuBoundsViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$1", f = "CollageDetailsMenuBoundsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ CollageDetailsMenuBoundsViewModel this$0;

        /* compiled from: CollageDetailsMenuBoundsViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$1$1", f = "CollageDetailsMenuBoundsViewModel.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0751a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CollageDetailsMenuBoundsViewModel this$0;

            /* compiled from: CollageDetailsMenuBoundsViewModel.kt */
            /* renamed from: com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0752a extends Lambda implements Function1<CollageViewModel.FragmentState, Boolean> {
                public static final C0752a INSTANCE = new C0752a();

                public C0752a() {
                    super(1);
                }

                public final Boolean invoke(CollageViewModel.FragmentState fragmentState) {
                    Intrinsics.checkNotNullParameter(fragmentState, "it");
                    return Boolean.valueOf(fragmentState == CollageViewModel.FragmentState.DETAILS_MENU);
                }
            }

            /* compiled from: CollageDetailsMenuBoundsViewModel.kt */
            /* renamed from: com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$a$a$b */
            /* loaded from: classes8.dex */
            public static final class b<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ CollageDetailsMenuBoundsViewModel f13874a;

                public b(CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel) {
                    this.f13874a = collageDetailsMenuBoundsViewModel;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new a(this.f13874a, (CollageViewModel.FragmentState) obj, null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0751a(CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel, Continuation<? super C0751a> continuation) {
                super(2, continuation);
                this.this$0 = collageDetailsMenuBoundsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0751a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow distinctUntilChangedBy = FlowKt.distinctUntilChangedBy(this.this$0.f13873a.v, C0752a.INSTANCE);
                    b bVar = new b(this.this$0);
                    this.label = 1;
                    if (distinctUntilChangedBy.collect(bVar, this) == coroutine_suspended) {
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
                return ((C0751a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CollageDetailsMenuBoundsViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$1$2", f = "CollageDetailsMenuBoundsViewModel.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CollageDetailsMenuBoundsViewModel this$0;

            /* compiled from: CollageDetailsMenuBoundsViewModel.kt */
            @SourceDebugExtension({"SMAP\nCollageDetailsMenuBoundsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageDetailsMenuBoundsViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/details/bounds/CollageDetailsMenuBoundsViewModel$1$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n1855#2,2:222\n*S KotlinDebug\n*F\n+ 1 CollageDetailsMenuBoundsViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/details/bounds/CollageDetailsMenuBoundsViewModel$1$2$1\n*L\n77#1:222,2\n*E\n"})
            /* renamed from: com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0753a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ CollageDetailsMenuBoundsViewModel f13875a;

                /* compiled from: CollageDetailsMenuBoundsViewModel.kt */
                /* renamed from: com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$a$b$a$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public /* synthetic */ class C0754a {

                    /* renamed from: a  reason: collision with root package name */
                    public static final /* synthetic */ int[] f13876a;

                    static {
                        int[] iArr = new int[BoundsEditType.values().length];
                        try {
                            iArr[BoundsEditType.MARGIN_CTRL.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[BoundsEditType.PADDING_CTRL.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[BoundsEditType.CORNER_CTRL.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        f13876a = iArr;
                    }
                }

                public C0753a(CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel) {
                    this.f13875a = collageDetailsMenuBoundsViewModel;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    List<b> list;
                    c cVar = (c) obj;
                    b bVar = cVar.b;
                    CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel = this.f13875a;
                    if (!(bVar == null || (list = bVar.f13879a) == null)) {
                        for (b bVar2 : list) {
                            float f = ((float) bVar2.c) / ((float) 100);
                            int i = C0754a.f13876a[bVar2.f13877a.ordinal()];
                            if (i == 1) {
                                CollageViewModel collageViewModel = collageDetailsMenuBoundsViewModel.f13873a;
                                collageViewModel.getClass();
                                collageViewModel.D.d(new zh4(f));
                            } else if (i == 2) {
                                CollageViewModel collageViewModel2 = collageDetailsMenuBoundsViewModel.f13873a;
                                collageViewModel2.getClass();
                                collageViewModel2.D.d(new ai4(f));
                            } else if (i == 3) {
                                CollageViewModel collageViewModel3 = collageDetailsMenuBoundsViewModel.f13873a;
                                collageViewModel3.getClass();
                                collageViewModel3.D.d(new yh4(f));
                            }
                        }
                    }
                    a84 a84 = cVar.f13878a;
                    if (a84 != null) {
                        CollageViewModel collageViewModel4 = collageDetailsMenuBoundsViewModel.f13873a;
                        collageViewModel4.getClass();
                        collageViewModel4.D.d(new xh4(a84.b));
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = collageDetailsMenuBoundsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel = this.this$0;
                    MutableStateFlow<c> mutableStateFlow = collageDetailsMenuBoundsViewModel.d;
                    C0753a aVar = new C0753a(collageDetailsMenuBoundsViewModel);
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
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = collageDetailsMenuBoundsViewModel;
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
                Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C0751a(this.this$0, null), 3, null);
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new b(this.this$0, null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CollageDetailsMenuBoundsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final BoundsEditType f13877a;
        public final int b;
        public final int c;
        public final int d;

        public /* synthetic */ b(BoundsEditType boundsEditType, int i) {
            this(boundsEditType, i, 0, 100);
        }

        public static b a(b bVar, int i) {
            BoundsEditType boundsEditType = bVar.f13877a;
            int i2 = bVar.b;
            int i3 = bVar.d;
            bVar.getClass();
            Intrinsics.checkNotNullParameter(boundsEditType, "boundsEditType");
            return new b(boundsEditType, i2, i, i3);
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f13877a == (bVar = (b) obj).f13877a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, this.f13877a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BoundsEditItem(boundsEditType=");
            sb.append(this.f13877a);
            sb.append(", titleId=");
            sb.append(this.b);
            sb.append(", progressValue=");
            sb.append(this.c);
            sb.append(", max=");
            return kj1.a(sb, this.d, ')');
        }

        public b(BoundsEditType boundsEditType, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(boundsEditType, "boundsEditType");
            this.f13877a = boundsEditType;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }
    }

    /* compiled from: CollageDetailsMenuBoundsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final a84 f13878a;
        public final b b;

        public c() {
            this(null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f13878a, cVar.f13878a) && Intrinsics.areEqual(this.b, cVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            a84 a84 = this.f13878a;
            if (a84 == null) {
                i = 0;
            } else {
                i = a84.hashCode();
            }
            int i3 = i * 31;
            b bVar = this.b;
            if (bVar != null) {
                i2 = bVar.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "DetailMenuViewState(backgroundColorData=" + this.f13878a + ", boundsEditData=" + this.b + ')';
        }

        public c(a84 a84, b bVar) {
            this.f13878a = a84;
            this.b = bVar;
        }
    }

    public CollageDetailsMenuBoundsViewModel(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "viewModel");
        this.f13873a = collageViewModel;
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageViewModel), null, null, new a(this, null), 3, null);
    }
}
