package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.View;
import android.view.ViewStub;
import androidx.annotation.IdRes;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.gallery.business_lib.api.IQuestionnaireDM;
import com.oplus.gallery.questionnaire.R$layout;
import com.oplus.gallery.questionnaire.data.QuestionnaireFactory;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiDataWithServiceId;
import com.oplus.gallery.questionnaire.data.local.AppDatabase;
import com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult;
import com.oplus.gallery.questionnaire.data.remote.QuestionnaireService;
import com.oplus.gallery.questionnaire.data.repository.Repository;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: QuestionnaireApi.kt */
/* loaded from: classes10.dex */
public final class xbi {

    /* compiled from: QuestionnaireApi.kt */
    @DebugMetadata(c = "com.oplus.gallery.questionnaire.QuestionnaireApi$injectQuestionnaire$1", f = "QuestionnaireApi.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WeakReference<Activity> $activityWeakRef;
        final /* synthetic */ IQuestionnaireDM.a $idsBean;
        final /* synthetic */ boolean $isPermitted;
        final /* synthetic */ LifecycleOwner $lifecycleOwner;
        final /* synthetic */ WeakReference<LifecycleOwner> $ownerWeakRef;
        final /* synthetic */ int $targetView;
        int label;

        /* compiled from: QuestionnaireApi.kt */
        @DebugMetadata(c = "com.oplus.gallery.questionnaire.QuestionnaireApi$injectQuestionnaire$1$1", f = "QuestionnaireApi.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.xbi$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0547a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ IQuestionnaireDM.a $idsBean;
            final /* synthetic */ boolean $isPermitted;
            final /* synthetic */ LifecycleOwner $lifecycleOwner;
            final /* synthetic */ LifecycleOwner $owner;
            final /* synthetic */ ybi $questionnaireCardHelper;
            final /* synthetic */ Repository $questionnaireRepository;
            final /* synthetic */ int $targetView;
            int label;

            /* compiled from: QuestionnaireApi.kt */
            @DebugMetadata(c = "com.oplus.gallery.questionnaire.QuestionnaireApi$injectQuestionnaire$1$1$1", f = "QuestionnaireApi.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.xbi$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0548a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Activity $activity;
                final /* synthetic */ IQuestionnaireDM.a $idsBean;
                final /* synthetic */ LifecycleOwner $lifecycleOwner;
                final /* synthetic */ LifecycleOwner $owner;
                final /* synthetic */ ybi $questionnaireCardHelper;
                final /* synthetic */ Repository $questionnaireRepository;
                final /* synthetic */ int $targetView;
                int label;

                /* compiled from: QuestionnaireApi.kt */
                @SourceDebugExtension({"SMAP\nQuestionnaireApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionnaireApi.kt\ncom/oplus/gallery/questionnaire/QuestionnaireApi$injectQuestionnaire$1$1$1$1\n+ 2 QuestionnaireResult.kt\ncom/oplus/gallery/questionnaire/data/remote/QuestionnaireResultKt\n*L\n1#1,119:1\n22#2,4:120\n28#2,4:124\n*S KotlinDebug\n*F\n+ 1 QuestionnaireApi.kt\ncom/oplus/gallery/questionnaire/QuestionnaireApi$injectQuestionnaire$1$1$1$1\n*L\n72#1:120,4\n102#1:124,4\n*E\n"})
                /* renamed from: com.oplus.aiunit.vision.xbi$a$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0549a<T> implements FlowCollector {

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Activity f12043a;
                    public final /* synthetic */ ybi b;
                    public final /* synthetic */ LifecycleOwner c;
                    public final /* synthetic */ LifecycleOwner d;
                    public final /* synthetic */ int e;
                    public final /* synthetic */ IQuestionnaireDM.a f;

                    /* compiled from: QuestionnaireApi.kt */
                    @DebugMetadata(c = "com.oplus.gallery.questionnaire.QuestionnaireApi$injectQuestionnaire$1$1$1$1$1$1", f = "QuestionnaireApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.oplus.aiunit.vision.xbi$a$a$a$a$a  reason: collision with other inner class name */
                    /* loaded from: classes10.dex */
                    public static final class C0550a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ Activity $activity;
                        final /* synthetic */ IQuestionnaireDM.a $idsBean;
                        final /* synthetic */ LifecycleOwner $lifecycleOwner;
                        final /* synthetic */ LifecycleOwner $owner;
                        final /* synthetic */ ybi $questionnaireCardHelper;
                        final /* synthetic */ int $targetView;
                        final /* synthetic */ List<QuestionnaireUiDataWithServiceId> $value;
                        int label;

                        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                        public C0550a(List<QuestionnaireUiDataWithServiceId> list, Activity activity, ybi ybi, LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, int i, IQuestionnaireDM.a aVar, Continuation<? super C0550a> continuation) {
                            super(2, continuation);
                            this.$value = list;
                            this.$activity = activity;
                            this.$questionnaireCardHelper = ybi;
                            this.$lifecycleOwner = lifecycleOwner;
                            this.$owner = lifecycleOwner2;
                            this.$targetView = i;
                            this.$idsBean = aVar;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C0550a(this.$value, this.$activity, this.$questionnaireCardHelper, this.$lifecycleOwner, this.$owner, this.$targetView, this.$idsBean, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            boolean z;
                            bci bci;
                            bci bci2;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label == 0) {
                                ResultKt.throwOnFailure(obj);
                                boolean z2 = true;
                                if (!this.$value.isEmpty()) {
                                    int i = lzb.f6985a;
                                    lzb.d("QuestionnaireApi", "injectQuestionnaire -> getQuestionnaire " + this.$value.get(0));
                                    QuestionnaireUiDataWithServiceId questionnaireUiDataWithServiceId = this.$value.get(0);
                                    Activity activity = this.$activity;
                                    Intrinsics.checkNotNullParameter(activity, "context");
                                    if (Math.abs(System.currentTimeMillis() - pmh.b(activity, "ignoreTimestamp")) < 604800000) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (!z || (bci2 = this.$questionnaireCardHelper.b) == null) {
                                        bci bci3 = this.$questionnaireCardHelper.b;
                                        if (bci3 == null || !bci3.e.isInitialized()) {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            bci bci4 = this.$questionnaireCardHelper.b;
                                            if (bci4 != null) {
                                                bci4.d(this.$activity, this.$lifecycleOwner, questionnaireUiDataWithServiceId);
                                            }
                                        } else {
                                            ybi ybi = this.$questionnaireCardHelper;
                                            Activity activity2 = this.$activity;
                                            LifecycleOwner lifecycleOwner = this.$owner;
                                            int i2 = this.$targetView;
                                            IQuestionnaireDM.a aVar = this.$idsBean;
                                            ybi.getClass();
                                            Intrinsics.checkNotNullParameter(activity2, "activity");
                                            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                                            Intrinsics.checkNotNullParameter(questionnaireUiDataWithServiceId, "questionnaireUiData");
                                            lzb.d("QuestionnaireCardHelper", "setUpQuestionnaireCard");
                                            View findViewById = activity2.findViewById(i2);
                                            ybi.f12486a = findViewById;
                                            if (findViewById instanceof ViewStub) {
                                                Intrinsics.checkNotNull(findViewById, "null cannot be cast to non-null type android.view.ViewStub");
                                                ViewStub viewStub = (ViewStub) findViewById;
                                                if (aVar != null) {
                                                    bci = new eci(viewStub, aVar.f13550a, aVar.b);
                                                } else {
                                                    bci = new bci(viewStub, R$layout.questionnaire_card_layout);
                                                }
                                                ybi.b = bci;
                                                bci.b();
                                                bci bci5 = ybi.b;
                                                if (bci5 != null) {
                                                    bci5.d(activity2, lifecycleOwner, questionnaireUiDataWithServiceId);
                                                }
                                            }
                                        }
                                    } else {
                                        bci2.a();
                                    }
                                } else {
                                    bci bci6 = this.$questionnaireCardHelper.b;
                                    if (bci6 != null) {
                                        bci6.a();
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((C0550a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    /* compiled from: QuestionnaireApi.kt */
                    @DebugMetadata(c = "com.oplus.gallery.questionnaire.QuestionnaireApi$injectQuestionnaire$1$1$1$1", f = "QuestionnaireApi.kt", i = {0}, l = {74}, m = "emit", n = {"result"}, s = {"L$0"})
                    /* renamed from: com.oplus.aiunit.vision.xbi$a$a$a$a$b */
                    /* loaded from: classes10.dex */
                    public static final class b extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;
                        final /* synthetic */ C0549a<T> this$0;

                        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.xbi$a$a$a$a<? super T> */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                        public b(C0549a<? super T> aVar, Continuation<? super b> continuation) {
                            super(continuation);
                            this.this$0 = aVar;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.emit(null, this);
                        }
                    }

                    public C0549a(Activity activity, ybi ybi, LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, int i, IQuestionnaireDM.a aVar) {
                        this.f12043a = activity;
                        this.b = ybi;
                        this.c = lifecycleOwner;
                        this.d = lifecycleOwner2;
                        this.e = i;
                        this.f = aVar;
                    }

                    /* JADX WARNING: Removed duplicated region for block: B:10:0x002b  */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
                    /* JADX WARNING: Removed duplicated region for block: B:22:0x008d  */
                    /* renamed from: a */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final java.lang.Object emit(com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult<? extends java.util.List<com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiDataWithServiceId>> r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
                        /*
                            r17 = this;
                            r0 = r17
                            r1 = r18
                            r2 = r19
                            boolean r3 = r2 instanceof com.oplus.aiunit.vision.xbi.a.C0547a.C0548a.C0549a.b
                            if (r3 == 0) goto L_0x0019
                            r3 = r2
                            com.oplus.aiunit.vision.xbi$a$a$a$a$b r3 = (com.oplus.aiunit.vision.xbi.a.C0547a.C0548a.C0549a.b) r3
                            int r4 = r3.label
                            r5 = -2147483648(0xffffffff80000000, float:-0.0)
                            r6 = r4 & r5
                            if (r6 == 0) goto L_0x0019
                            int r4 = r4 - r5
                            r3.label = r4
                            goto L_0x001e
                        L_0x0019:
                            com.oplus.aiunit.vision.xbi$a$a$a$a$b r3 = new com.oplus.aiunit.vision.xbi$a$a$a$a$b
                            r3.<init>(r0, r2)
                        L_0x001e:
                            java.lang.Object r2 = r3.result
                            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r5 = r3.label
                            java.lang.String r6 = "QuestionnaireApi"
                            r7 = 1
                            if (r5 == 0) goto L_0x003d
                            if (r5 != r7) goto L_0x0035
                            java.lang.Object r0 = r3.L$0
                            com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult r0 = (com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult) r0
                            kotlin.ResultKt.throwOnFailure(r2)
                            goto L_0x0089
                        L_0x0035:
                            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                            r0.<init>(r1)
                            throw r0
                        L_0x003d:
                            kotlin.ResultKt.throwOnFailure(r2)
                            android.app.Activity r10 = r0.f12043a
                            com.oplus.aiunit.vision.ybi r11 = r0.b
                            androidx.lifecycle.LifecycleOwner r12 = r0.c
                            androidx.lifecycle.LifecycleOwner r13 = r0.d
                            int r14 = r0.e
                            com.oplus.gallery.business_lib.api.IQuestionnaireDM$a r15 = r0.f
                            boolean r0 = r1 instanceof com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult.Success
                            if (r0 == 0) goto L_0x0088
                            r0 = r1
                            com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult$Success r0 = (com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult.Success) r0
                            java.lang.Object r0 = r0.getValue()
                            r9 = r0
                            java.util.List r9 = (java.util.List) r9
                            int r0 = com.oplus.aiunit.vision.lzb.f6985a
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            java.lang.String r2 = "injectQuestionnaire -> getQuestionnaire doSuccess "
                            r0.<init>(r2)
                            int r2 = r9.size()
                            r0.append(r2)
                            java.lang.String r0 = r0.toString()
                            com.oplus.aiunit.vision.lzb.d(r6, r0)
                            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
                            com.oplus.aiunit.vision.xbi$a$a$a$a$a r2 = new com.oplus.aiunit.vision.xbi$a$a$a$a$a
                            r16 = 0
                            r8 = r2
                            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
                            r3.L$0 = r1
                            r3.label = r7
                            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r2, r3)
                            if (r0 != r4) goto L_0x0088
                            return r4
                        L_0x0088:
                            r0 = r1
                        L_0x0089:
                            boolean r1 = r0 instanceof com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult.Failure
                            if (r1 == 0) goto L_0x0097
                            com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult$Failure r0 = (com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult.Failure) r0
                            r0.getThrowable()
                            java.lang.String r0 = "injectQuestionnaire -> getQuestionnaire doFailure"
                            com.oplus.aiunit.vision.lzb.d(r6, r0)
                        L_0x0097:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xbi.a.C0547a.C0548a.C0549a.emit(com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0548a(Repository repository, Activity activity, ybi ybi, LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, int i, IQuestionnaireDM.a aVar, Continuation<? super C0548a> continuation) {
                    super(2, continuation);
                    this.$questionnaireRepository = repository;
                    this.$activity = activity;
                    this.$questionnaireCardHelper = ybi;
                    this.$lifecycleOwner = lifecycleOwner;
                    this.$owner = lifecycleOwner2;
                    this.$targetView = i;
                    this.$idsBean = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0548a(this.$questionnaireRepository, this.$activity, this.$questionnaireCardHelper, this.$lifecycleOwner, this.$owner, this.$targetView, this.$idsBean, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow<QuestionnaireResult<List<QuestionnaireUiDataWithServiceId>>> questionnaires = this.$questionnaireRepository.getQuestionnaires();
                        C0549a aVar = new C0549a(this.$activity, this.$questionnaireCardHelper, this.$lifecycleOwner, this.$owner, this.$targetView, this.$idsBean);
                        this.label = 1;
                        if (questionnaires.collect(aVar, this) == coroutine_suspended) {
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
                    return ((C0548a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0547a(Activity activity, boolean z, ybi ybi, Repository repository, LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, int i, IQuestionnaireDM.a aVar, Continuation<? super C0547a> continuation) {
                super(2, continuation);
                this.$activity = activity;
                this.$isPermitted = z;
                this.$questionnaireCardHelper = ybi;
                this.$questionnaireRepository = repository;
                this.$lifecycleOwner = lifecycleOwner;
                this.$owner = lifecycleOwner2;
                this.$targetView = i;
                this.$idsBean = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0547a(this.$activity, this.$isPermitted, this.$questionnaireCardHelper, this.$questionnaireRepository, this.$lifecycleOwner, this.$owner, this.$targetView, this.$idsBean, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Activity activity = this.$activity;
                    Intrinsics.checkNotNullParameter(activity, "context");
                    if (Math.abs(System.currentTimeMillis() - pmh.b(activity, "ignoreTimestamp")) < 604800000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z || !this.$isPermitted) {
                        bci bci = this.$questionnaireCardHelper.b;
                        if (bci != null) {
                            bci.a();
                        }
                    } else {
                        CoroutineDispatcher io2 = Dispatchers.getIO();
                        C0548a aVar = new C0548a(this.$questionnaireRepository, this.$activity, this.$questionnaireCardHelper, this.$lifecycleOwner, this.$owner, this.$targetView, this.$idsBean, null);
                        this.label = 1;
                        if (BuildersKt.withContext(io2, aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0547a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(WeakReference<Activity> weakReference, WeakReference<LifecycleOwner> weakReference2, boolean z, LifecycleOwner lifecycleOwner, int i, IQuestionnaireDM.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$activityWeakRef = weakReference;
            this.$ownerWeakRef = weakReference2;
            this.$isPermitted = z;
            this.$lifecycleOwner = lifecycleOwner;
            this.$targetView = i;
            this.$idsBean = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$activityWeakRef, this.$ownerWeakRef, this.$isPermitted, this.$lifecycleOwner, this.$targetView, this.$idsBean, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.A("QuestionnaireApi", "injectQuestionnaire -> launch");
                Activity activity = this.$activityWeakRef.get();
                if (activity == null) {
                    return Unit.INSTANCE;
                }
                LifecycleOwner lifecycleOwner = this.$ownerWeakRef.get();
                if (lifecycleOwner == null) {
                    return Unit.INSTANCE;
                }
                ybi ybi = new ybi();
                Repository makeQuestionnaireRepository = QuestionnaireFactory.INSTANCE.makeQuestionnaireRepository(activity, QuestionnaireService.Companion.create(), AppDatabase.Companion.getInstance(activity));
                Lifecycle.State state = Lifecycle.State.STARTED;
                C0547a aVar = new C0547a(activity, this.$isPermitted, ybi, makeQuestionnaireRepository, this.$lifecycleOwner, lifecycleOwner, this.$targetView, this.$idsBean, null);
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @JvmStatic
    public static final void injectQuestionnaire(Activity activity, LifecycleOwner lifecycleOwner, @IdRes int i, IQuestionnaireDM.a aVar, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "passedInActivity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        kg8.e("QuestionnaireApi", "injectQuestionnaire", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new a(new WeakReference(activity), new WeakReference(lifecycleOwner), z, lifecycleOwner, i, aVar, null), 3, null);
    }
}
