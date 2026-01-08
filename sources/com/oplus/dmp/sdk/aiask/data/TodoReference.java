package com.oplus.dmp.sdk.aiask.data;

import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.u8b;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TodoReference.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006$"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/TodoReference;", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", SearchProtocol.DOC_ID_FIELD_NAME, "", "localId", "", "content", "contentHighlight", "Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "finishTime", "", "alarmTime", "(ILjava/lang/String;Ljava/lang/String;Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;JJ)V", "getAlarmTime", "()J", "getContent", "()Ljava/lang/String;", "getContentHighlight", "()Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "getDocID", "()I", "getFinishTime", "getLocalId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TodoReference extends Reference {
    private final long alarmTime;
    private final String content;
    private final StringHighlight contentHighlight;
    private final int docID;
    private final long finishTime;
    private final String localId;

    public /* synthetic */ TodoReference(int i, String str, String str2, StringHighlight stringHighlight, long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, str, str2, (i2 & 8) != 0 ? null : stringHighlight, j, j2);
    }

    public static /* synthetic */ TodoReference copy$default(TodoReference todoReference, int i, String str, String str2, StringHighlight stringHighlight, long j, long j2, int i2, Object obj) {
        int i3;
        String str3;
        String str4;
        StringHighlight stringHighlight2;
        long j3;
        long j4;
        if ((i2 & 1) != 0) {
            i3 = todoReference.docID;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            str3 = todoReference.localId;
        } else {
            str3 = str;
        }
        if ((i2 & 4) != 0) {
            str4 = todoReference.content;
        } else {
            str4 = str2;
        }
        if ((i2 & 8) != 0) {
            stringHighlight2 = todoReference.contentHighlight;
        } else {
            stringHighlight2 = stringHighlight;
        }
        if ((i2 & 16) != 0) {
            j3 = todoReference.finishTime;
        } else {
            j3 = j;
        }
        if ((i2 & 32) != 0) {
            j4 = todoReference.alarmTime;
        } else {
            j4 = j2;
        }
        return todoReference.copy(i3, str3, str4, stringHighlight2, j3, j4);
    }

    public final int component1() {
        return this.docID;
    }

    public final String component2() {
        return this.localId;
    }

    public final String component3() {
        return this.content;
    }

    public final StringHighlight component4() {
        return this.contentHighlight;
    }

    public final long component5() {
        return this.finishTime;
    }

    public final long component6() {
        return this.alarmTime;
    }

    public final TodoReference copy(int i, String str, String str2, StringHighlight stringHighlight, long j, long j2) {
        Intrinsics.checkNotNullParameter(str, "localId");
        Intrinsics.checkNotNullParameter(str2, "content");
        return new TodoReference(i, str, str2, stringHighlight, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TodoReference)) {
            return false;
        }
        TodoReference todoReference = (TodoReference) obj;
        if (this.docID == todoReference.docID && Intrinsics.areEqual(this.localId, todoReference.localId) && Intrinsics.areEqual(this.content, todoReference.content) && Intrinsics.areEqual(this.contentHighlight, todoReference.contentHighlight) && this.finishTime == todoReference.finishTime && this.alarmTime == todoReference.alarmTime) {
            return true;
        }
        return false;
    }

    public final long getAlarmTime() {
        return this.alarmTime;
    }

    public final String getContent() {
        return this.content;
    }

    public final StringHighlight getContentHighlight() {
        return this.contentHighlight;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.Reference
    public int getDocID() {
        return this.docID;
    }

    public final long getFinishTime() {
        return this.finishTime;
    }

    public final String getLocalId() {
        return this.localId;
    }

    public int hashCode() {
        int i;
        int b = nl.b(this.content, nl.b(this.localId, Integer.hashCode(this.docID) * 31, 31), 31);
        StringHighlight stringHighlight = this.contentHighlight;
        if (stringHighlight == null) {
            i = 0;
        } else {
            i = stringHighlight.hashCode();
        }
        return Long.hashCode(this.alarmTime) + u8b.a(this.finishTime, (b + i) * 31, 31);
    }

    public String toString() {
        int i = this.docID;
        String str = this.localId;
        String str2 = this.content;
        StringHighlight stringHighlight = this.contentHighlight;
        long j = this.finishTime;
        long j2 = this.alarmTime;
        StringBuilder b = s13.b("TodoReference(docID=", i, ", localId=", str, ", content=");
        b.append(str2);
        b.append(", contentHighlight=");
        b.append(stringHighlight);
        b.append(", finishTime=");
        b.append(j);
        b.append(", alarmTime=");
        b.append(j2);
        b.append(")");
        return b.toString();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TodoReference(int i, String str, String str2, StringHighlight stringHighlight, long j, long j2) {
        super(QueryScope.TODO, i, null, 4, null);
        Intrinsics.checkNotNullParameter(str, "localId");
        Intrinsics.checkNotNullParameter(str2, "content");
        this.docID = i;
        this.localId = str;
        this.content = str2;
        this.contentHighlight = stringHighlight;
        this.finishTime = j;
        this.alarmTime = j2;
    }
}
