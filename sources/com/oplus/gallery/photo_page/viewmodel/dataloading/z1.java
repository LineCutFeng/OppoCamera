package com.oplus.gallery.photo_page.viewmodel.dataloading;

import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.u38;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class z1 extends Lambda implements Function0<Job> {
    final /* synthetic */ j this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[registerObservers] failed to register taskManagerAbility , cause taskManagerAbility is null";
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDataLoadingViewModel$registerObservers$1$2", f = "PhotoDataLoadingViewModel.kt", i = {}, l = {573}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ j this$0;

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ j f14596a;

            public a(j jVar) {
                this.f14596a = jVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                jj5 jj5 = (jj5) obj;
                j.p(this.f14596a);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(j jVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = jVar;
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
                Flow c = e7j.c(this.this$0);
                a aVar = new a(this.this$0);
                this.label = 1;
                if (u38.b(c, aVar, this) == coroutine_suspended) {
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
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z1(j jVar) {
        super(0);
        this.this$0 = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Job invoke() {
        Unit unit;
        eoa m = j.m(this.this$0);
        if (m != null) {
            m.S4(j.j(this.this$0));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.x("PhotoDataLoadingViewModel", 3, a.INSTANCE);
        }
        this.this$0.c.J().f.observeForever(this.this$0.s);
        this.this$0.c.S().T.observeForever(this.this$0.t);
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.this$0.c), null, null, new b(this.this$0, null), 3, null);
    }
}
