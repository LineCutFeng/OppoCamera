package com.oplus.gallery.questionnaire.data.entity;

import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.ra3;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireUiData.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003JC\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireUiData;", "", "attributes", "Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireAttributesData;", "desc", "", "", "operatePositions", "", "Lcom/oplus/gallery/questionnaire/data/entity/OperatePosition;", "picUrl", "(Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireAttributesData;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V", "getAttributes", "()Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireAttributesData;", "getDesc", "()Ljava/util/Map;", "getOperatePositions", "()Ljava/util/List;", "getPicUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QuestionnaireUiData {
    private final QuestionnaireAttributesData attributes;
    private final Map<String, String> desc;
    private final List<OperatePosition> operatePositions;
    private final String picUrl;

    public QuestionnaireUiData(QuestionnaireAttributesData questionnaireAttributesData, Map<String, String> map, List<OperatePosition> list, String str) {
        Intrinsics.checkNotNullParameter(questionnaireAttributesData, "attributes");
        Intrinsics.checkNotNullParameter(map, "desc");
        Intrinsics.checkNotNullParameter(list, "operatePositions");
        Intrinsics.checkNotNullParameter(str, "picUrl");
        this.attributes = questionnaireAttributesData;
        this.desc = map;
        this.operatePositions = list;
        this.picUrl = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionnaireUiData copy$default(QuestionnaireUiData questionnaireUiData, QuestionnaireAttributesData questionnaireAttributesData, Map map, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            questionnaireAttributesData = questionnaireUiData.attributes;
        }
        if ((i & 2) != 0) {
            map = questionnaireUiData.desc;
        }
        if ((i & 4) != 0) {
            list = questionnaireUiData.operatePositions;
        }
        if ((i & 8) != 0) {
            str = questionnaireUiData.picUrl;
        }
        return questionnaireUiData.copy(questionnaireAttributesData, map, list, str);
    }

    public final QuestionnaireAttributesData component1() {
        return this.attributes;
    }

    public final Map<String, String> component2() {
        return this.desc;
    }

    public final List<OperatePosition> component3() {
        return this.operatePositions;
    }

    public final String component4() {
        return this.picUrl;
    }

    public final QuestionnaireUiData copy(QuestionnaireAttributesData questionnaireAttributesData, Map<String, String> map, List<OperatePosition> list, String str) {
        Intrinsics.checkNotNullParameter(questionnaireAttributesData, "attributes");
        Intrinsics.checkNotNullParameter(map, "desc");
        Intrinsics.checkNotNullParameter(list, "operatePositions");
        Intrinsics.checkNotNullParameter(str, "picUrl");
        return new QuestionnaireUiData(questionnaireAttributesData, map, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuestionnaireUiData)) {
            return false;
        }
        QuestionnaireUiData questionnaireUiData = (QuestionnaireUiData) obj;
        if (Intrinsics.areEqual(this.attributes, questionnaireUiData.attributes) && Intrinsics.areEqual(this.desc, questionnaireUiData.desc) && Intrinsics.areEqual(this.operatePositions, questionnaireUiData.operatePositions) && Intrinsics.areEqual(this.picUrl, questionnaireUiData.picUrl)) {
            return true;
        }
        return false;
    }

    public final QuestionnaireAttributesData getAttributes() {
        return this.attributes;
    }

    public final Map<String, String> getDesc() {
        return this.desc;
    }

    public final List<OperatePosition> getOperatePositions() {
        return this.operatePositions;
    }

    public final String getPicUrl() {
        return this.picUrl;
    }

    public int hashCode() {
        int hashCode = this.desc.hashCode();
        return this.picUrl.hashCode() + ra3.a(this.operatePositions, (hashCode + (this.attributes.hashCode() * 31)) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QuestionnaireUiData(attributes=");
        sb.append(this.attributes);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", operatePositions=");
        sb.append(this.operatePositions);
        sb.append(", picUrl=");
        return q15.a(sb, this.picUrl, ')');
    }
}
