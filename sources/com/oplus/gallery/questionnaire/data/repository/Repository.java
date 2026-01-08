package com.oplus.gallery.questionnaire.data.repository;

import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiDataWithServiceId;
import com.oplus.gallery.questionnaire.data.remote.QuestionnaireResult;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* compiled from: Repository.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/repository/Repository;", "", "getQuestionnaires", "Lkotlinx/coroutines/flow/Flow;", "Lcom/oplus/gallery/questionnaire/data/remote/QuestionnaireResult;", "", "Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireUiDataWithServiceId;", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface Repository {
    Flow<QuestionnaireResult<List<QuestionnaireUiDataWithServiceId>>> getQuestionnaires();
}
