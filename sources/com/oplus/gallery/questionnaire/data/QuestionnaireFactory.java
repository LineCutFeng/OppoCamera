package com.oplus.gallery.questionnaire.data;

import android.content.Context;
import com.oplus.gallery.questionnaire.data.local.AppDatabase;
import com.oplus.gallery.questionnaire.data.mapper.Mapper2QuestionnaireUiData;
import com.oplus.gallery.questionnaire.data.remote.QuestionnaireService;
import com.oplus.gallery.questionnaire.data.repository.QuestionnaireRepositoryImpl;
import com.oplus.gallery.questionnaire.data.repository.Repository;
import com.oplus.stdmpp.pixelatesdk.cmm.BaseRequestParam;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireFactory.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/QuestionnaireFactory;", "", "()V", "makeQuestionnaireRepository", "Lcom/oplus/gallery/questionnaire/data/repository/Repository;", "context", "Landroid/content/Context;", BaseRequestParam.ACTION_GET_API_VERSION, "Lcom/oplus/gallery/questionnaire/data/remote/QuestionnaireService;", "db", "Lcom/oplus/gallery/questionnaire/data/local/AppDatabase;", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QuestionnaireFactory {
    public static final QuestionnaireFactory INSTANCE = new QuestionnaireFactory();

    private QuestionnaireFactory() {
    }

    public final Repository makeQuestionnaireRepository(Context context, QuestionnaireService questionnaireService, AppDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(questionnaireService, BaseRequestParam.ACTION_GET_API_VERSION);
        Intrinsics.checkNotNullParameter(appDatabase, "db");
        return new QuestionnaireRepositoryImpl(context, questionnaireService, appDatabase, new Mapper2QuestionnaireUiData());
    }
}
