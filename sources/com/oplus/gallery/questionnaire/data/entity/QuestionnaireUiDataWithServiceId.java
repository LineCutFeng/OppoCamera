package com.oplus.gallery.questionnaire.data.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireUiDataWithServiceId.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireUiDataWithServiceId;", "", "serviceId", "", "questionnaireUiData", "Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireUiData;", "(ILcom/oplus/gallery/questionnaire/data/entity/QuestionnaireUiData;)V", "getQuestionnaireUiData", "()Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireUiData;", "getServiceId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QuestionnaireUiDataWithServiceId {
    private final QuestionnaireUiData questionnaireUiData;
    private final int serviceId;

    public QuestionnaireUiDataWithServiceId(int i, QuestionnaireUiData questionnaireUiData) {
        Intrinsics.checkNotNullParameter(questionnaireUiData, "questionnaireUiData");
        this.serviceId = i;
        this.questionnaireUiData = questionnaireUiData;
    }

    public static /* synthetic */ QuestionnaireUiDataWithServiceId copy$default(QuestionnaireUiDataWithServiceId questionnaireUiDataWithServiceId, int i, QuestionnaireUiData questionnaireUiData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = questionnaireUiDataWithServiceId.serviceId;
        }
        if ((i2 & 2) != 0) {
            questionnaireUiData = questionnaireUiDataWithServiceId.questionnaireUiData;
        }
        return questionnaireUiDataWithServiceId.copy(i, questionnaireUiData);
    }

    public final int component1() {
        return this.serviceId;
    }

    public final QuestionnaireUiData component2() {
        return this.questionnaireUiData;
    }

    public final QuestionnaireUiDataWithServiceId copy(int i, QuestionnaireUiData questionnaireUiData) {
        Intrinsics.checkNotNullParameter(questionnaireUiData, "questionnaireUiData");
        return new QuestionnaireUiDataWithServiceId(i, questionnaireUiData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuestionnaireUiDataWithServiceId)) {
            return false;
        }
        QuestionnaireUiDataWithServiceId questionnaireUiDataWithServiceId = (QuestionnaireUiDataWithServiceId) obj;
        if (this.serviceId == questionnaireUiDataWithServiceId.serviceId && Intrinsics.areEqual(this.questionnaireUiData, questionnaireUiDataWithServiceId.questionnaireUiData)) {
            return true;
        }
        return false;
    }

    public final QuestionnaireUiData getQuestionnaireUiData() {
        return this.questionnaireUiData;
    }

    public final int getServiceId() {
        return this.serviceId;
    }

    public int hashCode() {
        return this.questionnaireUiData.hashCode() + (Integer.hashCode(this.serviceId) * 31);
    }

    public String toString() {
        return "QuestionnaireUiDataWithServiceId(serviceId=" + this.serviceId + ", questionnaireUiData=" + this.questionnaireUiData + ')';
    }
}
