package com.oplus.gallery.questionnaire.data.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Questionnaire.kt */
@Entity(tableName = "questionnaires")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003JG\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014¨\u0006'"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/Questionnaire;", "", "serviceId", "", "moduleId", "", AddressInfo.COLUMN_TIMESTAMP, "version", "sort", "content", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getModuleId", "setModuleId", "getServiceId", "()I", "setServiceId", "(I)V", "getSort", "setSort", "getTimestamp", "setTimestamp", "getVersion", "setVersion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Questionnaire {
    @ColumnInfo(name = "content")
    private String content;
    @ColumnInfo(name = "moduleId")
    private String moduleId;
    @PrimaryKey
    @ColumnInfo(name = "serviceId")
    private int serviceId;
    @ColumnInfo(name = "sort")
    private int sort;
    @ColumnInfo(name = AddressInfo.COLUMN_TIMESTAMP)
    private String timestamp;
    @ColumnInfo(name = "version")
    private int version;

    public Questionnaire(int i, String str, String str2, int i2, int i3, String str3) {
        Intrinsics.checkNotNullParameter(str, "moduleId");
        Intrinsics.checkNotNullParameter(str3, "content");
        this.serviceId = i;
        this.moduleId = str;
        this.timestamp = str2;
        this.version = i2;
        this.sort = i3;
        this.content = str3;
    }

    public static /* synthetic */ Questionnaire copy$default(Questionnaire questionnaire, int i, String str, String str2, int i2, int i3, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = questionnaire.serviceId;
        }
        if ((i4 & 2) != 0) {
            str = questionnaire.moduleId;
        }
        if ((i4 & 4) != 0) {
            str2 = questionnaire.timestamp;
        }
        if ((i4 & 8) != 0) {
            i2 = questionnaire.version;
        }
        if ((i4 & 16) != 0) {
            i3 = questionnaire.sort;
        }
        if ((i4 & 32) != 0) {
            str3 = questionnaire.content;
        }
        return questionnaire.copy(i, str, str2, i2, i3, str3);
    }

    public final int component1() {
        return this.serviceId;
    }

    public final String component2() {
        return this.moduleId;
    }

    public final String component3() {
        return this.timestamp;
    }

    public final int component4() {
        return this.version;
    }

    public final int component5() {
        return this.sort;
    }

    public final String component6() {
        return this.content;
    }

    public final Questionnaire copy(int i, String str, String str2, int i2, int i3, String str3) {
        Intrinsics.checkNotNullParameter(str, "moduleId");
        Intrinsics.checkNotNullParameter(str3, "content");
        return new Questionnaire(i, str, str2, i2, i3, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Questionnaire)) {
            return false;
        }
        Questionnaire questionnaire = (Questionnaire) obj;
        if (this.serviceId == questionnaire.serviceId && Intrinsics.areEqual(this.moduleId, questionnaire.moduleId) && Intrinsics.areEqual(this.timestamp, questionnaire.timestamp) && this.version == questionnaire.version && this.sort == questionnaire.sort && Intrinsics.areEqual(this.content, questionnaire.content)) {
            return true;
        }
        return false;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final int getServiceId() {
        return this.serviceId;
    }

    public final int getSort() {
        return this.sort;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i;
        int b = nl.b(this.moduleId, Integer.hashCode(this.serviceId) * 31, 31);
        String str = this.timestamp;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return this.content.hashCode() + l65.a(this.sort, l65.a(this.version, (b + i) * 31, 31), 31);
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setModuleId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleId = str;
    }

    public final void setServiceId(int i) {
        this.serviceId = i;
    }

    public final void setSort(int i) {
        this.sort = i;
    }

    public final void setTimestamp(String str) {
        this.timestamp = str;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Questionnaire(serviceId=");
        sb.append(this.serviceId);
        sb.append(", moduleId=");
        sb.append(this.moduleId);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", sort=");
        sb.append(this.sort);
        sb.append(", content=");
        return q15.a(sb, this.content, ')');
    }
}
