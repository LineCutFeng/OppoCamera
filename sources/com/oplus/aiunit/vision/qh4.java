package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ae4;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$collectData$2", f = "CollageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class qh4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CollageViewModel this$0;

    /* compiled from: CollageViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$collectData$2$1", f = "CollageViewModel.kt", i = {}, l = {818}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CollageViewModel this$0;

        /* compiled from: CollageViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.qh4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0413a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CollageViewModel f8990a;

            public C0413a(CollageViewModel collageViewModel) {
                this.f8990a = collageViewModel;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                NotificationAction notificationAction = (NotificationAction) obj;
                qc4 J = this.f8990a.J();
                J.getClass();
                Intrinsics.checkNotNullParameter(notificationAction, TrackHelper.KEY_ACTION_NAME);
                J.d.mo1583trySendJP2dKIU(notificationAction);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageViewModel collageViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = collageViewModel;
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
                Flow receiveAsFlow = FlowKt.receiveAsFlow(this.this$0.K().s);
                C0413a aVar = new C0413a(this.this$0);
                this.label = 1;
                if (receiveAsFlow.collect(aVar, this) == coroutine_suspended) {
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CollageViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$collectData$2$2", f = "CollageViewModel.kt", i = {}, l = {823}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CollageViewModel this$0;

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CollageViewModel f8991a;

            public a(CollageViewModel collageViewModel) {
                this.f8991a = collageViewModel;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new rh4((ae4.a) obj, this.f8991a, null), continuation);
                if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return withContext;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CollageViewModel collageViewModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = collageViewModel;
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
                MutableStateFlow<ae4.a> mutableStateFlow = this.this$0.K().u;
                a aVar = new a(this.this$0);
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
    public qh4(CollageViewModel collageViewModel, Continuation<? super qh4> continuation) {
        super(2, continuation);
        this.this$0 = collageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        qh4 qh4 = new qh4(this.this$0, continuation);
        qh4.L$0 = obj;
        return qh4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new a(this.this$0, null), 3, null);
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new b(this.this$0, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((qh4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
