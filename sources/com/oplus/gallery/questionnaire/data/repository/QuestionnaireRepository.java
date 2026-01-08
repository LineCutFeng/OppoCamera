package com.oplus.gallery.questionnaire.data.repository;

import com.oplus.gallery.questionnaire.data.entity.Questionnaire;
import com.oplus.gallery.questionnaire.data.local.QuestionnaireDao;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: QuestionnaireRepository.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\n\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\fJ\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\f0\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/repository/QuestionnaireRepository;", "", "questionnaireDao", "Lcom/oplus/gallery/questionnaire/data/local/QuestionnaireDao;", "(Lcom/oplus/gallery/questionnaire/data/local/QuestionnaireDao;)V", "deleteAllQuestionnaire", "", "deleteQuestionnaireByServiceId", "serviceId", "", "deleteQuestionnaireNotInServiceIdList", "servicesIdList", "", "getQuestionnaireNeedToShow", "Lcom/oplus/gallery/questionnaire/data/entity/Questionnaire;", "getQuestionnaireNeedToShowFlow", "Lkotlinx/coroutines/flow/Flow;", "insertQuestionnaireList", "", "questionnaireList", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QuestionnaireRepository {
    private final QuestionnaireDao questionnaireDao;

    public QuestionnaireRepository(QuestionnaireDao questionnaireDao) {
        Intrinsics.checkNotNullParameter(questionnaireDao, "questionnaireDao");
        this.questionnaireDao = questionnaireDao;
    }

    public final void deleteAllQuestionnaire() {
        this.questionnaireDao.deleteAllQuestionnaire();
    }

    public final void deleteQuestionnaireByServiceId(int i) {
        this.questionnaireDao.deleteQuestionnaireByServiceId(i);
    }

    public final void deleteQuestionnaireNotInServiceIdList(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "servicesIdList");
        this.questionnaireDao.deleteQuestionnaireNotInServiceIdList(list);
    }

    public final List<Questionnaire> getQuestionnaireNeedToShow() {
        return this.questionnaireDao.getQuestionnaireNeedToShow();
    }

    public final Flow<List<Questionnaire>> getQuestionnaireNeedToShowFlow() {
        return this.questionnaireDao.getQuestionnaireNeedToShowFlow();
    }

    public final long[] insertQuestionnaireList(List<Questionnaire> list) {
        Intrinsics.checkNotNullParameter(list, "questionnaireList");
        return this.questionnaireDao.insertQuestionnaireList(list);
    }
}
