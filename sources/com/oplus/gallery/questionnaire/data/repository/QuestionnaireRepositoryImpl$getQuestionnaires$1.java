package com.oplus.gallery.questionnaire.data.repository;

import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiDataWithServiceId;
import com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: QuestionnaireRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H@"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/oplus/gallery/questionnaire/data/remote/QuestionnaireResult;", "", "Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireUiDataWithServiceId;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl$getQuestionnaires$1", f = "QuestionnaireRepositoryImpl.kt", i = {0, 0, 1}, l = {49, 50, 53}, m = "invokeSuspend", n = {"$this$flow", "questionnaireDao", "$this$flow"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes10.dex */
public final class QuestionnaireRepositoryImpl$getQuestionnaires$1 extends SuspendLambda implements Function2<FlowCollector<? super QuestionnaireResult<? extends List<? extends QuestionnaireUiDataWithServiceId>>>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ QuestionnaireRepositoryImpl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionnaireRepositoryImpl$getQuestionnaires$1(QuestionnaireRepositoryImpl questionnaireRepositoryImpl, Continuation<? super QuestionnaireRepositoryImpl$getQuestionnaires$1> continuation) {
        super(2, continuation);
        this.this$0 = questionnaireRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        QuestionnaireRepositoryImpl$getQuestionnaires$1 questionnaireRepositoryImpl$getQuestionnaires$1 = new QuestionnaireRepositoryImpl$getQuestionnaires$1(this.this$0, continuation);
        questionnaireRepositoryImpl$getQuestionnaires$1.L$0 = obj;
        return questionnaireRepositoryImpl$getQuestionnaires$1;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super QuestionnaireResult<? extends List<? extends QuestionnaireUiDataWithServiceId>>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke((FlowCollector<? super QuestionnaireResult<? extends List<QuestionnaireUiDataWithServiceId>>>) flowCollector, continuation);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x0038
            if (r1 == r4) goto L_0x0028
            if (r1 == r3) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x00ac
        L_0x0017:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x001f:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: Exception -> 0x007b
            goto L_0x00ac
        L_0x0028:
            java.lang.Object r1 = r8.L$1
            com.oplus.gallery.questionnaire.data.local.QuestionnaireDao r1 = (com.oplus.gallery.questionnaire.data.local.QuestionnaireDao) r1
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: Exception -> 0x0036
            r9 = r1
            r1 = r4
            goto L_0x006c
        L_0x0036:
            r9 = move-exception
            goto L_0x007d
        L_0x0038:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            r1 = r9
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl r9 = r8.this$0     // Catch: Exception -> 0x007b
            com.oplus.gallery.questionnaire.data.local.AppDatabase r9 = r9.getDb()     // Catch: Exception -> 0x007b
            com.oplus.gallery.questionnaire.data.local.QuestionnaireDao r9 = r9.questionnaireDao()     // Catch: Exception -> 0x007b
            java.util.List r6 = r9.getQuestionnaireNeedToShow()     // Catch: Exception -> 0x007b
            com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl r7 = r8.this$0     // Catch: Exception -> 0x007b
            com.oplus.gallery.questionnaire.data.mapper.Mapper r7 = com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl.access$getMapper2QuestionnaireUiData$p(r7)     // Catch: Exception -> 0x007b
            java.lang.Object r6 = r7.map(r6)     // Catch: Exception -> 0x007b
            java.util.List r6 = (java.util.List) r6     // Catch: Exception -> 0x007b
            com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult$Success r7 = new com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult$Success     // Catch: Exception -> 0x007b
            r7.<init>(r6)     // Catch: Exception -> 0x007b
            r8.L$0 = r1     // Catch: Exception -> 0x007b
            r8.L$1 = r9     // Catch: Exception -> 0x007b
            r8.label = r4     // Catch: Exception -> 0x007b
            java.lang.Object r4 = r1.emit(r7, r8)     // Catch: Exception -> 0x007b
            if (r4 != r0) goto L_0x006c
            return r0
        L_0x006c:
            com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl r4 = r8.this$0     // Catch: Exception -> 0x007b
            r8.L$0 = r1     // Catch: Exception -> 0x007b
            r8.L$1 = r5     // Catch: Exception -> 0x007b
            r8.label = r3     // Catch: Exception -> 0x007b
            java.lang.Object r8 = com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl.access$getQuestionnaireFromServerIfNeed(r4, r1, r9, r8)     // Catch: Exception -> 0x007b
            if (r8 != r0) goto L_0x00ac
            return r0
        L_0x007b:
            r9 = move-exception
            r4 = r1
        L_0x007d:
            int r1 = com.oplus.aiunit.vision.lzb.f6985a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "getQuestionnaires Exception "
            r1.<init>(r3)
            java.lang.String r3 = r9.getMessage()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "QuestionnaireRepositoryImpl"
            com.oplus.aiunit.vision.lzb.b(r3, r1)
            com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult$Failure r1 = new com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult$Failure
            java.lang.Throwable r9 = r9.getCause()
            r1.<init>(r9)
            r8.L$0 = r5
            r8.L$1 = r5
            r8.label = r2
            java.lang.Object r8 = r4.emit(r1, r8)
            if (r8 != r0) goto L_0x00ac
            return r0
        L_0x00ac:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl$getQuestionnaires$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(FlowCollector<? super QuestionnaireResult<? extends List<QuestionnaireUiDataWithServiceId>>> flowCollector, Continuation<? super Unit> continuation) {
        return ((QuestionnaireRepositoryImpl$getQuestionnaires$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
