package com.oplus.gallery.questionnaire.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.oplus.gallery.questionnaire.data.entity.Questionnaire;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* compiled from: QuestionnaireDao.kt */
@Dao
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tH'J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH'J\u0014\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t0\rH'J\u0016\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH'¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/local/QuestionnaireDao;", "", "deleteAllQuestionnaire", "", "deleteQuestionnaireByServiceId", "serviceId", "", "deleteQuestionnaireNotInServiceIdList", "servicesIdList", "", "getQuestionnaireNeedToShow", "Lcom/oplus/gallery/questionnaire/data/entity/Questionnaire;", "getQuestionnaireNeedToShowFlow", "Lkotlinx/coroutines/flow/Flow;", "insertQuestionnaireList", "", "questionnaireList", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface QuestionnaireDao {
    @Query("DELETE FROM questionnaires")
    void deleteAllQuestionnaire();

    @Query("DELETE FROM questionnaires WHERE serviceId = :serviceId")
    void deleteQuestionnaireByServiceId(int i);

    @Query("DELETE FROM questionnaires WHERE serviceId NOT IN (:servicesIdList)")
    void deleteQuestionnaireNotInServiceIdList(List<Integer> list);

    @Query("SELECT * FROM questionnaires WHERE sort = (SELECT MIN(sort) FROM questionnaires) ORDER BY timestamp DESC")
    List<Questionnaire> getQuestionnaireNeedToShow();

    @Query("SELECT * FROM questionnaires WHERE sort = (SELECT MIN(sort) FROM questionnaires) ORDER BY timestamp DESC")
    Flow<List<Questionnaire>> getQuestionnaireNeedToShowFlow();

    @Insert(onConflict = 1)
    long[] insertQuestionnaireList(List<Questionnaire> list);
}
