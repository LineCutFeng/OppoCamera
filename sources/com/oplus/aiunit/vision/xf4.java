package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.cobox.solutions.SolutionType;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollagePresentationViewModel.kt */
/* loaded from: classes8.dex */
public final class xf4 {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f12085a;
    public final MutableStateFlow<Configs.PresentationView> b = StateFlowKt.MutableStateFlow(Configs.PresentationView.OverallView);
    public final MutableStateFlow<Boolean> c = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    /* compiled from: CollagePresentationViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.presentation.CollagePresentationViewModel$1", f = "CollagePresentationViewModel.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ xf4 this$0;

        /* compiled from: CollagePresentationViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.xf4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0555a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ xf4 f12086a;

            public C0555a(xf4 xf4) {
                this.f12086a = xf4;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean z;
                SolutionType solutionType = (SolutionType) obj;
                MutableStateFlow<Boolean> mutableStateFlow = this.f12086a.c;
                if (solutionType == SolutionType.Join) {
                    z = true;
                } else {
                    z = false;
                }
                mutableStateFlow.setValue(Boxing.boxBoolean(z));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xf4 xf4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = xf4;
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
                MutableStateFlow<SolutionType> mutableStateFlow = this.this$0.f12085a.M().b;
                C0555a aVar = new C0555a(this.this$0);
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

    public xf4(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f12085a = collageViewModel;
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageViewModel), null, null, new a(this, null), 3, null);
    }
}
