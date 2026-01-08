package com.oplus.gallery.questionnaire.data.entity;

import com.google.gson.Gson;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.ra3;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireContentData.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireContentData;", "", "attributes", "", "desc", "", "operatePositions", "", "Lcom/oplus/gallery/questionnaire/data/entity/OperatePosition;", "picUrl", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V", "getAttributes", "()Ljava/lang/String;", "getDesc", "()Ljava/util/Map;", "getOperatePositions", "()Ljava/util/List;", "getPicUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "mapperToUiData", "Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireUiData;", "toString", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QuestionnaireContentData {
    private final String attributes;
    private final Map<String, String> desc;
    private final List<OperatePosition> operatePositions;
    private final String picUrl;

    public QuestionnaireContentData(String str, Map<String, String> map, List<OperatePosition> list, String str2) {
        Intrinsics.checkNotNullParameter(str, "attributes");
        Intrinsics.checkNotNullParameter(map, "desc");
        Intrinsics.checkNotNullParameter(list, "operatePositions");
        Intrinsics.checkNotNullParameter(str2, "picUrl");
        this.attributes = str;
        this.desc = map;
        this.operatePositions = list;
        this.picUrl = str2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.questionnaire.data.entity.QuestionnaireContentData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionnaireContentData copy$default(QuestionnaireContentData questionnaireContentData, String str, Map map, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = questionnaireContentData.attributes;
        }
        if ((i & 2) != 0) {
            map = questionnaireContentData.desc;
        }
        if ((i & 4) != 0) {
            list = questionnaireContentData.operatePositions;
        }
        if ((i & 8) != 0) {
            str2 = questionnaireContentData.picUrl;
        }
        return questionnaireContentData.copy(str, map, list, str2);
    }

    public final String component1() {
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

    public final QuestionnaireContentData copy(String str, Map<String, String> map, List<OperatePosition> list, String str2) {
        Intrinsics.checkNotNullParameter(str, "attributes");
        Intrinsics.checkNotNullParameter(map, "desc");
        Intrinsics.checkNotNullParameter(list, "operatePositions");
        Intrinsics.checkNotNullParameter(str2, "picUrl");
        return new QuestionnaireContentData(str, map, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuestionnaireContentData)) {
            return false;
        }
        QuestionnaireContentData questionnaireContentData = (QuestionnaireContentData) obj;
        if (Intrinsics.areEqual(this.attributes, questionnaireContentData.attributes) && Intrinsics.areEqual(this.desc, questionnaireContentData.desc) && Intrinsics.areEqual(this.operatePositions, questionnaireContentData.operatePositions) && Intrinsics.areEqual(this.picUrl, questionnaireContentData.picUrl)) {
            return true;
        }
        return false;
    }

    public final String getAttributes() {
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

    public final QuestionnaireUiData mapperToUiData() {
        QuestionnaireAttributesData questionnaireAttributesData = (QuestionnaireAttributesData) new Gson().fromJson(this.attributes, (Class<Object>) QuestionnaireAttributesData.class);
        Map<String, String> map = this.desc;
        List<OperatePosition> list = this.operatePositions;
        String str = this.picUrl;
        Intrinsics.checkNotNull(questionnaireAttributesData);
        return new QuestionnaireUiData(questionnaireAttributesData, map, list, str);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QuestionnaireContentData(attributes=");
        sb.append(this.attributes);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", operatePositions=");
        sb.append(this.operatePositions);
        sb.append(", picUrl=");
        return q15.a(sb, this.picUrl, ')');
    }
}
