package com.oplus.gallery.questionnaire.data.entity;

import com.oplus.aiunit.vision.cx7;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireTitleData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J'\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireTitleData;", "", "isTrans", "", "language", "text", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/String;", "getLanguage", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QuestionnaireTitleData {
    private final String isTrans;
    private final String language;
    private final String text;

    public QuestionnaireTitleData(String str, String str2, String str3) {
        cx7.a(str, "isTrans", str2, "language", str3, "text");
        this.isTrans = str;
        this.language = str2;
        this.text = str3;
    }

    public static /* synthetic */ QuestionnaireTitleData copy$default(QuestionnaireTitleData questionnaireTitleData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = questionnaireTitleData.isTrans;
        }
        if ((i & 2) != 0) {
            str2 = questionnaireTitleData.language;
        }
        if ((i & 4) != 0) {
            str3 = questionnaireTitleData.text;
        }
        return questionnaireTitleData.copy(str, str2, str3);
    }

    public final String component1() {
        return this.isTrans;
    }

    public final String component2() {
        return this.language;
    }

    public final String component3() {
        return this.text;
    }

    public final QuestionnaireTitleData copy(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "isTrans");
        Intrinsics.checkNotNullParameter(str2, "language");
        Intrinsics.checkNotNullParameter(str3, "text");
        return new QuestionnaireTitleData(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuestionnaireTitleData)) {
            return false;
        }
        QuestionnaireTitleData questionnaireTitleData = (QuestionnaireTitleData) obj;
        if (Intrinsics.areEqual(this.isTrans, questionnaireTitleData.isTrans) && Intrinsics.areEqual(this.language, questionnaireTitleData.language) && Intrinsics.areEqual(this.text, questionnaireTitleData.text)) {
            return true;
        }
        return false;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.text.hashCode() + nl.b(this.language, this.isTrans.hashCode() * 31, 31);
    }

    public final String isTrans() {
        return this.isTrans;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QuestionnaireTitleData(isTrans=");
        sb.append(this.isTrans);
        sb.append(", language=");
        sb.append(this.language);
        sb.append(", text=");
        return q15.a(sb, this.text, ')');
    }
}
