package com.oplus.gallery.questionnaire.data.entity;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;
import com.oplus.gallery.questionnaire.data.entity.ServiceContentsInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireDto.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireDto;", "", "code", "", "data", "Lcom/oplus/gallery/questionnaire/data/entity/Data;", "message", "", "(ILcom/oplus/gallery/questionnaire/data/entity/Data;Ljava/lang/String;)V", "getCode", "()I", "setCode", "(I)V", "getData", "()Lcom/oplus/gallery/questionnaire/data/entity/Data;", "setData", "(Lcom/oplus/gallery/questionnaire/data/entity/Data;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "getSortFromContent", "contentInfo", "Lcom/oplus/gallery/questionnaire/data/entity/ServiceContentsInfo;", "hashCode", "mapperToQuestionnaireEntity", "", "Lcom/oplus/gallery/questionnaire/data/entity/Questionnaire;", "toString", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QuestionnaireDto {
    @SerializedName("code")
    private int code;
    @SerializedName("data")
    private Data data;
    @SerializedName("message")
    private String message;

    public QuestionnaireDto(int i, Data data, String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.code = i;
        this.data = data;
        this.message = str;
    }

    public static /* synthetic */ QuestionnaireDto copy$default(QuestionnaireDto questionnaireDto, int i, Data data, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = questionnaireDto.code;
        }
        if ((i2 & 2) != 0) {
            data = questionnaireDto.data;
        }
        if ((i2 & 4) != 0) {
            str = questionnaireDto.message;
        }
        return questionnaireDto.copy(i, data, str);
    }

    private final int getSortFromContent(ServiceContentsInfo serviceContentsInfo) {
        boolean z;
        ServiceContentsInfo.Content mapperContent = serviceContentsInfo.mapperContent();
        if (mapperContent == null) {
            return -1;
        }
        List<OperatePosition> operatePositions = mapperContent.getOperatePositions();
        List<OperatePosition> list = operatePositions;
        if (list == null || list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return operatePositions.get(0).getSort();
        }
        return -1;
    }

    public final int component1() {
        return this.code;
    }

    public final Data component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final QuestionnaireDto copy(int i, Data data, String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        return new QuestionnaireDto(i, data, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuestionnaireDto)) {
            return false;
        }
        QuestionnaireDto questionnaireDto = (QuestionnaireDto) obj;
        if (this.code == questionnaireDto.code && Intrinsics.areEqual(this.data, questionnaireDto.data) && Intrinsics.areEqual(this.message, questionnaireDto.message)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    public final Data getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.code) * 31;
        Data data = this.data;
        if (data == null) {
            i = 0;
        } else {
            i = data.hashCode();
        }
        return this.message.hashCode() + ((hashCode + i) * 31);
    }

    public final List<Questionnaire> mapperToQuestionnaireEntity() {
        ArrayList arrayList = new ArrayList();
        Data data = this.data;
        if (data != null) {
            int size = data.getServiceContentsInfos().size();
            for (int i = 0; i < size; i++) {
                arrayList.add(new Questionnaire(data.getServiceContentsInfos().get(i).getServiceId(), data.getModuleId(), data.getTimestamp(), data.getServiceContentsInfos().get(i).getVersion(), getSortFromContent(data.getServiceContentsInfos().get(i)), data.getServiceContentsInfos().get(i).getContent()));
            }
        }
        return arrayList;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(Data data) {
        this.data = data;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QuestionnaireDto(code=");
        sb.append(this.code);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", message=");
        return q15.a(sb, this.message, ')');
    }
}
