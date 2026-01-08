package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseTimeNodeFragment.kt */
/* loaded from: classes8.dex */
public final class ex1 implements TimelineViewModel.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseTimeNodeFragment f3878a;

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isChanged;
        final /* synthetic */ jt1<?> $presentation;
        final /* synthetic */ int $totalCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, jt1<?> jt1, boolean z) {
            super(0);
            this.$totalCount = i;
            this.$presentation = jt1;
            this.$isChanged = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onUpdateTimeNodes, totalCount=" + this.$totalCount + ", presentation=" + this.$presentation + ", changed=" + this.$isChanged;
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment$initReLoadListener$1$onUpdateTimeNodes$2", f = "BaseTimeNodeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isChanged;
        final /* synthetic */ int $totalCount;
        final /* synthetic */ String $type;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* compiled from: BaseTimeNodeFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isChanged;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$isChanged = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onUpdateTimeNodes, launch onTotalCountChanged, isTotalCountChanged=" + this.$isChanged;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseTimeNodeFragment baseTimeNodeFragment, boolean z, String str, int i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = baseTimeNodeFragment;
            this.$isChanged = z;
            this.$type = str;
            this.$totalCount = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.this$0, this.$isChanged, this.$type, this.$totalCount, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (this.this$0.getContext() == null) {
                    BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
                    String str = baseTimeNodeFragment.e0;
                    kg8.o(str, "onUpdateTimeNodes. error state. added=" + baseTimeNodeFragment.isAdded() + ", detached=" + baseTimeNodeFragment.isDetached(), null);
                    return Unit.INSTANCE;
                }
                kg8.c(this.this$0.e0, 3, new a(this.$isChanged));
                if (this.$isChanged) {
                    this.this$0.r4(this.$totalCount, this.$type);
                }
                if (this.this$0.P3().w()) {
                    this.this$0.onSelectItemChange(-1, false);
                }
                BaseTimeNodeFragment baseTimeNodeFragment2 = this.this$0;
                String str2 = this.$type;
                baseTimeNodeFragment2.getClass();
                Intrinsics.checkNotNullParameter(str2, "type");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ex1(BaseTimeNodeFragment baseTimeNodeFragment) {
        this.f3878a = baseTimeNodeFragment;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel.d
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        this.f3878a.getClass();
        Intrinsics.checkNotNullParameter(str, "type");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel.d
    public final void b(String str, int i, List<gam> list, mi5 mi5) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(list, "timeNodes");
        BaseTimeNodeFragment baseTimeNodeFragment = this.f3878a;
        jt1<?> s = baseTimeNodeFragment.P3().s(str);
        if (s != null) {
            baseTimeNodeFragment.P3().getClass();
            Intrinsics.checkNotNullParameter(s, "presentation");
            kg8.e("TIMELINE.TimelineView", "updateTotalCount, totalCount=" + i + ", presentation.totalCount=" + s.j + ", presentation=" + s, null);
            if (s.j != i) {
                z = true;
            } else {
                z = false;
            }
            s.j = i;
            kg8.c(baseTimeNodeFragment.e0, 3, new a(i, s, z));
            TimelineView P3 = baseTimeNodeFragment.P3();
            P3.getClass();
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(list, "timeNodes");
            kg8.e("TIMELINE.TimelineView", "updateTimeNodes. type: " + str + ", nodes.size: " + list.size() + ", diffResult: " + mi5, null);
            jt1<?> f = P3.n.f(str);
            if (f != null) {
                f.O(list, mi5);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseTimeNodeFragment), tfj.i(Dispatchers.INSTANCE), null, new b(this.f3878a, z, str, i, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel.d
    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        this.f3878a.j4(str);
    }
}
