package com.oplus.gallery.questionnaire.data.entity;

import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.q15;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireAttributesData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B=\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0002\u0010\tJ\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003JI\u0010\u0015\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireAttributesData;", "", "closeBtnText", "", "", "jumpText", "linkType", "", "linkUrl", "(Ljava/util/Map;Ljava/util/Map;ILjava/lang/String;)V", "getCloseBtnText", "()Ljava/util/Map;", "getJumpText", "getLinkType", "()I", "getLinkUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QuestionnaireAttributesData {
    private final Map<String, String> closeBtnText;
    private final Map<String, String> jumpText;
    private final int linkType;
    private final String linkUrl;

    public QuestionnaireAttributesData(Map<String, String> map, Map<String, String> map2, int i, String str) {
        Intrinsics.checkNotNullParameter(map, "closeBtnText");
        Intrinsics.checkNotNullParameter(map2, "jumpText");
        Intrinsics.checkNotNullParameter(str, "linkUrl");
        this.closeBtnText = map;
        this.jumpText = map2;
        this.linkType = i;
        this.linkUrl = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.questionnaire.data.entity.QuestionnaireAttributesData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionnaireAttributesData copy$default(QuestionnaireAttributesData questionnaireAttributesData, Map map, Map map2, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = questionnaireAttributesData.closeBtnText;
        }
        if ((i2 & 2) != 0) {
            map2 = questionnaireAttributesData.jumpText;
        }
        if ((i2 & 4) != 0) {
            i = questionnaireAttributesData.linkType;
        }
        if ((i2 & 8) != 0) {
            str = questionnaireAttributesData.linkUrl;
        }
        return questionnaireAttributesData.copy(map, map2, i, str);
    }

    public final Map<String, String> component1() {
        return this.closeBtnText;
    }

    public final Map<String, String> component2() {
        return this.jumpText;
    }

    public final int component3() {
        return this.linkType;
    }

    public final String component4() {
        return this.linkUrl;
    }

    public final QuestionnaireAttributesData copy(Map<String, String> map, Map<String, String> map2, int i, String str) {
        Intrinsics.checkNotNullParameter(map, "closeBtnText");
        Intrinsics.checkNotNullParameter(map2, "jumpText");
        Intrinsics.checkNotNullParameter(str, "linkUrl");
        return new QuestionnaireAttributesData(map, map2, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuestionnaireAttributesData)) {
            return false;
        }
        QuestionnaireAttributesData questionnaireAttributesData = (QuestionnaireAttributesData) obj;
        if (Intrinsics.areEqual(this.closeBtnText, questionnaireAttributesData.closeBtnText) && Intrinsics.areEqual(this.jumpText, questionnaireAttributesData.jumpText) && this.linkType == questionnaireAttributesData.linkType && Intrinsics.areEqual(this.linkUrl, questionnaireAttributesData.linkUrl)) {
            return true;
        }
        return false;
    }

    public final Map<String, String> getCloseBtnText() {
        return this.closeBtnText;
    }

    public final Map<String, String> getJumpText() {
        return this.jumpText;
    }

    public final int getLinkType() {
        return this.linkType;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public int hashCode() {
        int hashCode = this.jumpText.hashCode();
        return this.linkUrl.hashCode() + l65.a(this.linkType, (hashCode + (this.closeBtnText.hashCode() * 31)) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QuestionnaireAttributesData(closeBtnText=");
        sb.append(this.closeBtnText);
        sb.append(", jumpText=");
        sb.append(this.jumpText);
        sb.append(", linkType=");
        sb.append(this.linkType);
        sb.append(", linkUrl=");
        return q15.a(sb, this.linkUrl, ')');
    }
}
