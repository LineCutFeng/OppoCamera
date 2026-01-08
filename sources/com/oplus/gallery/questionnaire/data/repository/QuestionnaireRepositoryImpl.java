package com.oplus.gallery.questionnaire.data.repository;

import android.content.Context;
import com.oplus.aiunit.vision.pmh;
import com.oplus.gallery.questionnaire.data.entity.Questionnaire;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiDataWithServiceId;
import com.oplus.gallery.questionnaire.data.local.AppDatabase;
import com.oplus.gallery.questionnaire.data.mapper.Mapper;
import com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult;
import com.oplus.gallery.questionnaire.data.remote.QuestionnaireService;
import com.oplus.stdmpp.pixelatesdk.cmm.BaseRequestParam;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: QuestionnaireRepositoryImpl.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u001e\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\n0\t¢\u0006\u0002\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001a\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\n0\u00160\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J,\u0010\u0019\u001a\u00020\u001a*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\n0\u00160\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH@¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R&\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\n0\tX\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/oplus/gallery/questionnaire/data/repository/QuestionnaireRepositoryImpl;", "Lcom/oplus/gallery/questionnaire/data/repository/Repository;", "context", "Landroid/content/Context;", BaseRequestParam.ACTION_GET_API_VERSION, "Lcom/oplus/gallery/questionnaire/data/remote/QuestionnaireService;", "db", "Lcom/oplus/gallery/questionnaire/data/local/AppDatabase;", "mapper2QuestionnaireUiData", "Lcom/oplus/gallery/questionnaire/data/mapper/Mapper;", "", "Lcom/oplus/gallery/questionnaire/data/entity/Questionnaire;", "Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireUiDataWithServiceId;", "(Landroid/content/Context;Lcom/oplus/gallery/questionnaire/data/remote/QuestionnaireService;Lcom/oplus/gallery/questionnaire/data/local/AppDatabase;Lcom/oplus/gallery/questionnaire/data/mapper/Mapper;)V", "getContext", "()Landroid/content/Context;", "getDb", "()Lcom/oplus/gallery/questionnaire/data/local/AppDatabase;", "getLastSyncTimestamp", "", "getQuestionnaires", "Lkotlinx/coroutines/flow/Flow;", "Lcom/oplus/gallery/questionnaire/data/remote/QuestionnaireResult;", "isNeedSyncManual", "", "getQuestionnaireFromServerIfNeed", "", "Lkotlinx/coroutines/flow/FlowCollector;", "questionnaireDao", "Lcom/oplus/gallery/questionnaire/data/local/QuestionnaireDao;", "(Lkotlinx/coroutines/flow/FlowCollector;Lcom/oplus/gallery/questionnaire/data/local/QuestionnaireDao;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QuestionnaireRepositoryImpl implements Repository {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "QuestionnaireRepositoryImpl";
    private final QuestionnaireService api;
    private final Context context;
    private final AppDatabase db;
    private final Mapper<List<Questionnaire>, List<QuestionnaireUiDataWithServiceId>> mapper2QuestionnaireUiData;

    /* compiled from: QuestionnaireRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/repository/QuestionnaireRepositoryImpl$Companion;", "", "()V", "TAG", "", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public QuestionnaireRepositoryImpl(Context context, QuestionnaireService questionnaireService, AppDatabase appDatabase, Mapper<List<Questionnaire>, List<QuestionnaireUiDataWithServiceId>> mapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(questionnaireService, BaseRequestParam.ACTION_GET_API_VERSION);
        Intrinsics.checkNotNullParameter(appDatabase, "db");
        Intrinsics.checkNotNullParameter(mapper, "mapper2QuestionnaireUiData");
        this.context = context;
        this.api = questionnaireService;
        this.db = appDatabase;
        this.mapper2QuestionnaireUiData = mapper;
    }

    private final long getLastSyncTimestamp(Context context) {
        return pmh.b(context, "lastSyncTimestamp");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008c A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getQuestionnaireFromServerIfNeed(kotlinx.coroutines.flow.FlowCollector<? super com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult<? extends java.util.List<com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiDataWithServiceId>>> r7, com.oplus.gallery.questionnaire.data.local.QuestionnaireDao r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl$getQuestionnaireFromServerIfNeed$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl$getQuestionnaireFromServerIfNeed$1 r0 = (com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl$getQuestionnaireFromServerIfNeed$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl$getQuestionnaireFromServerIfNeed$1 r0 = new com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl$getQuestionnaireFromServerIfNeed$1
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0046
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x008d
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            java.lang.Object r6 = r0.L$2
            r8 = r6
            com.oplus.gallery.questionnaire.data.local.QuestionnaireDao r8 = (com.oplus.gallery.questionnaire.data.local.QuestionnaireDao) r8
            java.lang.Object r6 = r0.L$1
            r7 = r6
            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            java.lang.Object r6 = r0.L$0
            com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl r6 = (com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x006c
        L_0x0046:
            kotlin.ResultKt.throwOnFailure(r9)
            android.content.Context r9 = r6.context
            boolean r9 = r6.isNeedSyncManual(r9)
            if (r9 == 0) goto L_0x0090
            boolean r9 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.c()
            if (r9 == 0) goto L_0x0090
            com.oplus.aiunit.vision.bq5 r9 = com.oplus.aiunit.vision.bq5.f2467a
            android.content.Context r2 = r6.context
            com.oplus.gallery.questionnaire.data.remote.QuestionnaireService r5 = r6.api
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r9 = r9.a(r2, r5, r0)
            if (r9 != r1) goto L_0x006c
            return r1
        L_0x006c:
            java.util.List r8 = r8.getQuestionnaireNeedToShow()
            com.oplus.gallery.questionnaire.data.mapper.Mapper<java.util.List<com.oplus.gallery.questionnaire.data.entity.Questionnaire>, java.util.List<com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiDataWithServiceId>> r6 = r6.mapper2QuestionnaireUiData
            java.lang.Object r6 = r6.map(r8)
            java.util.List r6 = (java.util.List) r6
            com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult$Success r8 = new com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult$Success
            r8.<init>(r6)
            r6 = 0
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r6 = r7.emit(r8, r0)
            if (r6 != r1) goto L_0x008d
            return r1
        L_0x008d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0090:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl.getQuestionnaireFromServerIfNeed(kotlinx.coroutines.flow.FlowCollector, com.oplus.gallery.questionnaire.data.local.QuestionnaireDao, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean isNeedSyncManual(Context context) {
        if (Math.abs(System.currentTimeMillis() - getLastSyncTimestamp(context)) > 1800000) {
            return true;
        }
        return false;
    }

    public final Context getContext() {
        return this.context;
    }

    public final AppDatabase getDb() {
        return this.db;
    }

    @Override // com.oplus.gallery.questionnaire.data.repository.Repository
    public Flow<QuestionnaireResult<List<QuestionnaireUiDataWithServiceId>>> getQuestionnaires() {
        return FlowKt.flow(new QuestionnaireRepositoryImpl$getQuestionnaires$1(this, null));
    }
}
