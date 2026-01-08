package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.questionnaire.data.entity.IgnoredRecord;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiDataWithServiceId;
import com.oplus.gallery.questionnaire.data.local.AppDatabase;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: QuestionnaireCardLazyLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.questionnaire.ui.QuestionnaireCardLazyLoader$updateQuestionnaireCardIgnoreBtnClick$1$1", f = "QuestionnaireCardLazyLoader.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class dci extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ QuestionnaireUiDataWithServiceId $questionnaireUiData;
    int label;
    final /* synthetic */ bci this$0;

    /* compiled from: QuestionnaireCardLazyLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.questionnaire.ui.QuestionnaireCardLazyLoader$updateQuestionnaireCardIgnoreBtnClick$1$1$1", f = "QuestionnaireCardLazyLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ bci this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bci bci, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = bci;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.a();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dci(Activity activity, QuestionnaireUiDataWithServiceId questionnaireUiDataWithServiceId, bci bci, Continuation<? super dci> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$questionnaireUiData = questionnaireUiDataWithServiceId;
        this.this$0 = bci;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new dci(this.$activity, this.$questionnaireUiData, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long currentTimeMillis = System.currentTimeMillis();
            pmh.d(this.$activity, "ignoreTimestamp", Boxing.boxLong(currentTimeMillis));
            AppDatabase.Companion companion = AppDatabase.Companion;
            companion.getInstance(this.$activity).ignoredServiceDao().insertIgnoredService(new IgnoredRecord(this.$questionnaireUiData.getServiceId(), currentTimeMillis));
            companion.getInstance(this.$activity).questionnaireDao().deleteQuestionnaireByServiceId(this.$questionnaireUiData.getServiceId());
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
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
        return ((dci) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
