package com.oplus.aiunit.vision;

import android.app.Activity;
import android.graphics.RectF;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.aiunit.vision.qc4;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageNotificationViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1", f = "CollageNotificationViewBinder.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class gc4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ CollageViewModel $collageViewModel;
    final /* synthetic */ Function1<String, Unit> $finishShelf;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ qc4 $notificationViewModel;
    final /* synthetic */ Function1<Boolean, Unit> $onKeyCodeBackClicked;
    int label;
    final /* synthetic */ pc4 this$0;

    /* compiled from: CollageNotificationViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1", f = "CollageNotificationViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ CollageViewModel $collageViewModel;
        final /* synthetic */ Function1<String, Unit> $finishShelf;
        final /* synthetic */ qc4 $notificationViewModel;
        final /* synthetic */ Function1<Boolean, Unit> $onKeyCodeBackClicked;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ pc4 this$0;

        /* compiled from: CollageNotificationViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1$1", f = "CollageNotificationViewBinder.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.gc4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0206a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ CollageViewModel $collageViewModel;
            final /* synthetic */ Function1<String, Unit> $finishShelf;
            final /* synthetic */ qc4 $notificationViewModel;
            final /* synthetic */ Function1<Boolean, Unit> $onKeyCodeBackClicked;
            int label;
            final /* synthetic */ pc4 this$0;

            /* compiled from: CollageNotificationViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.gc4$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0207a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ pc4 f4518a;
                public final /* synthetic */ Activity b;
                public final /* synthetic */ CollageViewModel c;
                public final /* synthetic */ Function1<String, Unit> d;
                public final /* synthetic */ qc4 e;
                public final /* synthetic */ Function1<Boolean, Unit> f;

                public C0207a(Activity activity, pc4 pc4, CollageViewModel collageViewModel, qc4 qc4, Function1 function1, Function1 function12) {
                    this.f4518a = pc4;
                    this.b = activity;
                    this.c = collageViewModel;
                    this.d = function1;
                    this.e = qc4;
                    this.f = function12;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new fc4(this.f4518a, this.b, this.c, (qc4.a) obj, this.d, this.e, this.f, null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> */
            /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0206a(qc4 qc4, pc4 pc4, Activity activity, CollageViewModel collageViewModel, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function12, Continuation<? super C0206a> continuation) {
                super(2, continuation);
                this.$notificationViewModel = qc4;
                this.this$0 = pc4;
                this.$activity = activity;
                this.$collageViewModel = collageViewModel;
                this.$finishShelf = function1;
                this.$onKeyCodeBackClicked = function12;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0206a(this.$notificationViewModel, this.this$0, this.$activity, this.$collageViewModel, this.$finishShelf, this.$onKeyCodeBackClicked, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    qc4 qc4 = this.$notificationViewModel;
                    MutableStateFlow<qc4.a> mutableStateFlow = qc4.b;
                    C0207a aVar = new C0207a(this.$activity, this.this$0, this.$collageViewModel, qc4, this.$finishShelf, this.$onKeyCodeBackClicked);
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
                return ((C0206a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CollageNotificationViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1$2", f = "CollageNotificationViewBinder.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ CollageViewModel $collageViewModel;
            int label;
            final /* synthetic */ pc4 this$0;

            /* compiled from: CollageNotificationViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.gc4$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0208a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Activity f4519a;
                public final /* synthetic */ pc4 b;

                public C0208a(Activity activity, pc4 pc4) {
                    this.f4519a = activity;
                    this.b = pc4;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    qc4.b bVar = (qc4.b) obj;
                    if (yt4.a(this.f4519a)) {
                        kg8.b("CollageNotificationViewBinder", 3, "quitingSignal, activity is invalid");
                        return Unit.INSTANCE;
                    }
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new hc4(bVar, this.b, null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(CollageViewModel collageViewModel, Activity activity, pc4 pc4, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$collageViewModel = collageViewModel;
                this.$activity = activity;
                this.this$0 = pc4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$collageViewModel, this.$activity, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow<qc4.b> mutableStateFlow = this.$collageViewModel.J().f;
                    C0208a aVar = new C0208a(this.$activity, this.this$0);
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

        /* compiled from: CollageNotificationViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1$3", f = "CollageNotificationViewBinder.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ CollageViewModel $collageViewModel;
            int label;

            /* compiled from: CollageNotificationViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.gc4$a$c$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0209a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Activity f4520a;

                public C0209a(Activity activity) {
                    this.f4520a = activity;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    qc4.d dVar = (qc4.d) obj;
                    Activity activity = this.f4520a;
                    if (yt4.a(activity)) {
                        kg8.b("CollageNotificationViewBinder", 3, "toastData, activity is invalid");
                        return Unit.INSTANCE;
                    }
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new ic4(dVar, activity, null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(CollageViewModel collageViewModel, Activity activity, Continuation<? super c> continuation) {
                super(2, continuation);
                this.$collageViewModel = collageViewModel;
                this.$activity = activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.$collageViewModel, this.$activity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableSharedFlow<qc4.d> mutableSharedFlow = this.$collageViewModel.J().h;
                    C0209a aVar = new C0209a(this.$activity);
                    this.label = 1;
                    if (mutableSharedFlow.collect(aVar, this) == coroutine_suspended) {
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
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CollageNotificationViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1$4", f = "CollageNotificationViewBinder.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ CollageViewModel $collageViewModel;
            int label;
            final /* synthetic */ pc4 this$0;

            /* compiled from: CollageNotificationViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.gc4$a$d$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0210a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ pc4 f4521a;
                public final /* synthetic */ Activity b;

                public C0210a(Activity activity, pc4 pc4) {
                    this.f4521a = pc4;
                    this.b = activity;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new jc4((qc4.c) obj, this.f4521a, this.b, null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(CollageViewModel collageViewModel, pc4 pc4, Activity activity, Continuation<? super d> continuation) {
                super(2, continuation);
                this.$collageViewModel = collageViewModel;
                this.this$0 = pc4;
                this.$activity = activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.$collageViewModel, this.this$0, this.$activity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableSharedFlow<qc4.c> mutableSharedFlow = this.$collageViewModel.J().i;
                    C0210a aVar = new C0210a(this.$activity, this.this$0);
                    this.label = 1;
                    if (mutableSharedFlow.collect(aVar, this) == coroutine_suspended) {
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
                return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CollageNotificationViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1$5", f = "CollageNotificationViewBinder.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ CollageViewModel $collageViewModel;
            final /* synthetic */ Function1<String, Unit> $finishShelf;
            final /* synthetic */ qc4 $notificationViewModel;
            final /* synthetic */ Function1<Boolean, Unit> $onKeyCodeBackClicked;
            int label;
            final /* synthetic */ pc4 this$0;

            /* compiled from: CollageNotificationViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.gc4$a$e$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0211a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ qc4 f4522a;
                public final /* synthetic */ pc4 b;
                public final /* synthetic */ Activity c;
                public final /* synthetic */ CollageViewModel d;
                public final /* synthetic */ Function1<String, Unit> e;
                public final /* synthetic */ Function1<Boolean, Unit> f;

                public C0211a(Activity activity, pc4 pc4, CollageViewModel collageViewModel, qc4 qc4, Function1 function1, Function1 function12) {
                    this.f4522a = qc4;
                    this.b = pc4;
                    this.c = activity;
                    this.d = collageViewModel;
                    this.e = function1;
                    this.f = function12;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new kc4((RectF) obj, this.f4522a, this.b, this.c, this.d, this.e, this.f, null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> */
            /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(qc4 qc4, pc4 pc4, Activity activity, CollageViewModel collageViewModel, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function12, Continuation<? super e> continuation) {
                super(2, continuation);
                this.$notificationViewModel = qc4;
                this.this$0 = pc4;
                this.$activity = activity;
                this.$collageViewModel = collageViewModel;
                this.$finishShelf = function1;
                this.$onKeyCodeBackClicked = function12;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new e(this.$notificationViewModel, this.this$0, this.$activity, this.$collageViewModel, this.$finishShelf, this.$onKeyCodeBackClicked, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    qc4 qc4 = this.$notificationViewModel;
                    MutableStateFlow<RectF> mutableStateFlow = qc4.c;
                    C0211a aVar = new C0211a(this.$activity, this.this$0, this.$collageViewModel, qc4, this.$finishShelf, this.$onKeyCodeBackClicked);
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
                return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CollageNotificationViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1$6", f = "CollageNotificationViewBinder.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ qc4 $notificationViewModel;
            int label;
            final /* synthetic */ pc4 this$0;

            /* compiled from: CollageNotificationViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.gc4$a$f$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0212a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ pc4 f4523a;

                public C0212a(pc4 pc4) {
                    this.f4523a = pc4;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new lc4(this.f4523a, (NotificationAction) obj, null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(qc4 qc4, pc4 pc4, Continuation<? super f> continuation) {
                super(2, continuation);
                this.$notificationViewModel = qc4;
                this.this$0 = pc4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new f(this.$notificationViewModel, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow<NotificationAction> flow = this.$notificationViewModel.e;
                    C0212a aVar = new C0212a(this.this$0);
                    this.label = 1;
                    if (flow.collect(aVar, this) == coroutine_suspended) {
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
                return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> */
        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qc4 qc4, pc4 pc4, Activity activity, CollageViewModel collageViewModel, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$notificationViewModel = qc4;
            this.this$0 = pc4;
            this.$activity = activity;
            this.$collageViewModel = collageViewModel;
            this.$finishShelf = function1;
            this.$onKeyCodeBackClicked = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$notificationViewModel, this.this$0, this.$activity, this.$collageViewModel, this.$finishShelf, this.$onKeyCodeBackClicked, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C0206a(this.$notificationViewModel, this.this$0, this.$activity, this.$collageViewModel, this.$finishShelf, this.$onKeyCodeBackClicked, null), 3, null);
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new b(this.$collageViewModel, this.$activity, this.this$0, null), 3, null);
                Job unused3 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new c(this.$collageViewModel, this.$activity, null), 3, null);
                Job unused4 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new d(this.$collageViewModel, this.this$0, this.$activity, null), 3, null);
                Job unused5 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new e(this.$notificationViewModel, this.this$0, this.$activity, this.$collageViewModel, this.$finishShelf, this.$onKeyCodeBackClicked, null), 3, null);
                Job unused6 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new f(this.$notificationViewModel, this.this$0, null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gc4(LifecycleOwner lifecycleOwner, qc4 qc4, pc4 pc4, Activity activity, CollageViewModel collageViewModel, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function12, Continuation<? super gc4> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$notificationViewModel = qc4;
        this.this$0 = pc4;
        this.$activity = activity;
        this.$collageViewModel = collageViewModel;
        this.$finishShelf = function1;
        this.$onKeyCodeBackClicked = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new gc4(this.$lifecycleOwner, this.$notificationViewModel, this.this$0, this.$activity, this.$collageViewModel, this.$finishShelf, this.$onKeyCodeBackClicked, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            Lifecycle.State state = Lifecycle.State.STARTED;
            a aVar = new a(this.$notificationViewModel, this.this$0, this.$activity, this.$collageViewModel, this.$finishShelf, this.$onKeyCodeBackClicked, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, aVar, this) == coroutine_suspended) {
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
        return ((gc4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
