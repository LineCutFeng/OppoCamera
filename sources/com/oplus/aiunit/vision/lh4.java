package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.gallery.cobox.solutions.SolutionType;
import com.oplus.gallery.collagepage.R$dimen;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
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

/* compiled from: CollageSolutionViewModel.kt */
@SourceDebugExtension({"SMAP\nCollageSolutionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageSolutionViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/solution/CollageSolutionViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n1#2:229\n*E\n"})
/* loaded from: classes8.dex */
public final class lh4 {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f6764a;
    public final MutableStateFlow<szk> b;
    public final MutableStateFlow<szk> c;
    public final MutableStateFlow<szk> d;
    public final l24 e;
    public final Flow<List<qg4>> f;
    public final LinkedHashMap g = new LinkedHashMap();

    /* compiled from: CollageSolutionViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionViewModel$1", f = "CollageSolutionViewModel.kt", i = {}, l = {AIProtocol.PROTOCOL_VERSION_AIGC_SUMMARY_LOCAL}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ lh4 this$0;

        /* compiled from: CollageSolutionViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.lh4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0311a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ lh4 f6765a;

            public C0311a(lh4 lh4) {
                this.f6765a = lh4;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new kh4(this.f6765a, (SolutionType) obj, null), continuation);
                if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return withContext;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(lh4 lh4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = lh4;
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
                MutableStateFlow<SolutionType> mutableStateFlow = this.this$0.f6764a.M().b;
                C0311a aVar = new C0311a(this.this$0);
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

    /* compiled from: CollageSolutionViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6766a;

        static {
            int[] iArr = new int[SolutionType.values().length];
            try {
                iArr[SolutionType.Template.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SolutionType.Poster.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SolutionType.Join.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6766a = iArr;
        }
    }

    /* compiled from: CollageSolutionViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;
        final /* synthetic */ szk $solution;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(szk szk, String str) {
            super(0);
            this.$solution = szk;
            this.$from = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSolutionSelected] " + this.$solution + ", from:" + this.$from;
        }
    }

    /* compiled from: CollageSolutionViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionViewModel$solutionState$1", f = "CollageSolutionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCollageSolutionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageSolutionViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/solution/CollageSolutionViewModel$solutionState$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n766#2:229\n857#2,2:230\n1549#2:232\n1620#2,3:233\n*S KotlinDebug\n*F\n+ 1 CollageSolutionViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/solution/CollageSolutionViewModel$solutionState$1\n*L\n83#1:229\n83#1:230,2\n115#1:232\n115#1:233,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function6<SolutionType, cg4, szk, szk, szk, Continuation<? super List<? extends qg4>>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;
        final /* synthetic */ lh4 this$0;

        /* compiled from: CollageSolutionViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ SolutionType $solutionType;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(SolutionType solutionType) {
                super(0);
                this.$solutionType = solutionType;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateSolutionItems] " + this.$solutionType + " is null, need to check configuration";
            }
        }

        /* compiled from: CollageSolutionViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f6767a;

            static {
                int[] iArr = new int[SolutionType.values().length];
                try {
                    iArr[SolutionType.Template.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SolutionType.Poster.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f6767a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(lh4 lh4, Continuation<? super d> continuation) {
            super(6, continuation);
            this.this$0 = lh4;
        }

        public final Object invoke(SolutionType solutionType, cg4 cg4, szk szk, szk szk2, szk szk3, Continuation<? super List<qg4>> continuation) {
            d dVar = new d(this.this$0, continuation);
            dVar.L$0 = solutionType;
            dVar.L$1 = cg4;
            return dVar.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            pg4 pg4;
            pg4 pg42;
            pg4 pg43;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SolutionType solutionType = (SolutionType) this.L$0;
                cg4 cg4 = (cg4) this.L$1;
                List list = (List) this.this$0.g.get(solutionType);
                if (list == null) {
                    list = CollectionsKt.emptyList();
                } else if (solutionType == SolutionType.Template) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (((szk) obj2).c().contains(cg4.c)) {
                            arrayList.add(obj2);
                        }
                    }
                    list = arrayList;
                }
                if (list.isEmpty()) {
                    kg8.u("SolutionViewModel", null, new a(solutionType), 2);
                }
                SolutionType solutionType2 = SolutionType.Poster;
                if (solutionType == solutionType2) {
                    pg4 = new pg4(R$dimen.collage_solution_item_poster_width, R$dimen.collage_solution_item_poster_height);
                } else {
                    pg4 = new pg4(R$dimen.collage_solution_item_width, R$dimen.collage_solution_item_height);
                }
                if (solutionType == solutionType2) {
                    pg42 = new pg4(R$dimen.collage_solution_item_selected_bg_poster_width, R$dimen.collage_solution_item_selected_bg_poster_height);
                } else {
                    pg42 = new pg4(R$dimen.collage_solution_item_selected_bg_width, R$dimen.collage_solution_item_selected_bg_height);
                }
                int i = b.f6767a[solutionType.ordinal()];
                if (i == 1) {
                    pg43 = cg4.d;
                } else if (i != 2) {
                    pg43 = pg4.c;
                } else {
                    pg43 = pg4;
                }
                szk b2 = this.this$0.b(solutionType);
                List<szk> list2 = list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (szk szk : list2) {
                    arrayList2.add(new qg4(Intrinsics.areEqual(szk, b2), szk, pg4, pg42, pg43));
                }
                return CollectionsKt.toList(arrayList2);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function6
        public /* bridge */ /* synthetic */ Object invoke(SolutionType solutionType, cg4 cg4, szk szk, szk szk2, szk szk3, Continuation<? super List<? extends qg4>> continuation) {
            return invoke(solutionType, cg4, szk, szk2, szk3, (Continuation<? super List<qg4>>) continuation);
        }
    }

    /* compiled from: CollageSolutionViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryUpdateSolutions] userAssets isEmpty";
        }
    }

    /* compiled from: CollageSolutionViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryUpdateSolutions] solutions count <=0, Need to check the template configuration";
        }
    }

    public lh4(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f6764a = collageViewModel;
        MutableStateFlow<szk> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.b = MutableStateFlow;
        MutableStateFlow<szk> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.c = MutableStateFlow2;
        MutableStateFlow<szk> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.d = MutableStateFlow3;
        Context applicationContext = collageViewModel.getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.e = new l24(applicationContext, ViewModelKt.getViewModelScope(collageViewModel));
        this.f = FlowKt.combine(collageViewModel.M().b, ((CollageSolutionRatiosViewModel) collageViewModel.f13864a.getValue()).d, MutableStateFlow, MutableStateFlow2, MutableStateFlow3, new d(this, null));
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageViewModel), null, null, new a(this, null), 3, null);
    }

    public static List a(d0l d0l, int i, SolutionType solutionType) {
        int i2 = b.f6766a[solutionType.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return d0l.b(i).a(solutionType).g();
        }
        if (i2 == 3) {
            return d0l.a(solutionType).g();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final szk b(SolutionType solutionType) {
        szk szk;
        int i = b.f6766a[solutionType.ordinal()];
        if (i == 1) {
            szk = this.b.getValue();
        } else if (i == 2) {
            szk = this.d.getValue();
        } else if (i == 3) {
            szk = this.c.getValue();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (szk != null) {
            return szk;
        }
        List list = (List) this.g.get(this.f6764a.M().b.getValue());
        if (list != null) {
            return (szk) CollectionsKt.firstOrNull((List<? extends Object>) list);
        }
        return null;
    }

    public final void c(szk szk, String str) {
        Intrinsics.checkNotNullParameter(str, TypedValues.TransitionType.S_FROM);
        kg8.z("SolutionViewModel", null, new c(szk, str));
        e(szk);
        if (szk != null) {
            CollageViewModel collageViewModel = this.f6764a;
            collageViewModel.getClass();
            Intrinsics.checkNotNullParameter(szk, "solution");
            cx3 cx3 = collageViewModel.D;
            cx3.getClass();
            Intrinsics.checkNotNullParameter(szk, "solution");
            cj.a("CoBox", new ww3(szk));
            cx3.c.d.f12755a.b.invoke(szk);
            kg8.c("CollageViewModel", 3, new ii4(szk, collageViewModel));
        }
    }

    public final boolean d(d0l d0l, int i) {
        Intrinsics.checkNotNullParameter(d0l, "solutions");
        if (i <= 0) {
            kg8.u("SolutionViewModel", null, e.INSTANCE, 2);
            return false;
        } else if (d0l.getCount() <= 0) {
            kg8.u("SolutionViewModel", null, f.INSTANCE, 2);
            return false;
        } else {
            LinkedHashMap linkedHashMap = this.g;
            SolutionType solutionType = SolutionType.Template;
            linkedHashMap.put(solutionType, a(d0l, i, solutionType));
            SolutionType solutionType2 = SolutionType.Join;
            linkedHashMap.put(solutionType2, a(d0l, i, solutionType2));
            SolutionType solutionType3 = SolutionType.Poster;
            linkedHashMap.put(solutionType3, a(d0l, i, solutionType3));
            return true;
        }
    }

    public final void e(szk szk) {
        MutableStateFlow<szk> mutableStateFlow;
        int i = b.f6766a[this.f6764a.M().b.getValue().ordinal()];
        if (i == 1) {
            mutableStateFlow = this.b;
        } else if (i == 2) {
            mutableStateFlow = this.d;
        } else if (i == 3) {
            mutableStateFlow = this.c;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        mutableStateFlow.setValue(szk);
    }
}
