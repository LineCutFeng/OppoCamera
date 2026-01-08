package com.oplus.dmp.sdk.aiask.data;

import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.s13;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThirdFileReference.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003JP\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r¨\u0006$"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/ThirdFileReference;", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", SearchProtocol.DOC_ID_FIELD_NAME, "", "pkg", "", "fileName", "detectTime", "", "sourceName", "appName", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getAppName", "()Ljava/lang/String;", "getDetectTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDocID", "()I", "getFileName", "getPkg", "getSourceName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/dmp/sdk/aiask/data/ThirdFileReference;", "equals", "", "other", "", "hashCode", "toString", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ThirdFileReference extends Reference {
    private final String appName;
    private final Long detectTime;
    private final int docID;
    private final String fileName;
    private final String pkg;
    private final String sourceName;

    public /* synthetic */ ThirdFileReference(int i, String str, String str2, Long l, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, str, str2, (i2 & 8) != 0 ? null : l, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4);
    }

    public static /* synthetic */ ThirdFileReference copy$default(ThirdFileReference thirdFileReference, int i, String str, String str2, Long l, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = thirdFileReference.docID;
        }
        if ((i2 & 2) != 0) {
            str = thirdFileReference.pkg;
        }
        if ((i2 & 4) != 0) {
            str2 = thirdFileReference.fileName;
        }
        if ((i2 & 8) != 0) {
            l = thirdFileReference.detectTime;
        }
        if ((i2 & 16) != 0) {
            str3 = thirdFileReference.sourceName;
        }
        if ((i2 & 32) != 0) {
            str4 = thirdFileReference.appName;
        }
        return thirdFileReference.copy(i, str, str2, l, str3, str4);
    }

    public final int component1() {
        return this.docID;
    }

    public final String component2() {
        return this.pkg;
    }

    public final String component3() {
        return this.fileName;
    }

    public final Long component4() {
        return this.detectTime;
    }

    public final String component5() {
        return this.sourceName;
    }

    public final String component6() {
        return this.appName;
    }

    public final ThirdFileReference copy(int i, String str, String str2, Long l, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "pkg");
        Intrinsics.checkNotNullParameter(str2, "fileName");
        return new ThirdFileReference(i, str, str2, l, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThirdFileReference)) {
            return false;
        }
        ThirdFileReference thirdFileReference = (ThirdFileReference) obj;
        if (this.docID == thirdFileReference.docID && Intrinsics.areEqual(this.pkg, thirdFileReference.pkg) && Intrinsics.areEqual(this.fileName, thirdFileReference.fileName) && Intrinsics.areEqual(this.detectTime, thirdFileReference.detectTime) && Intrinsics.areEqual(this.sourceName, thirdFileReference.sourceName) && Intrinsics.areEqual(this.appName, thirdFileReference.appName)) {
            return true;
        }
        return false;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final Long getDetectTime() {
        return this.detectTime;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.Reference
    public int getDocID() {
        return this.docID;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final String getSourceName() {
        return this.sourceName;
    }

    public int hashCode() {
        int i;
        int i2;
        int b = nl.b(this.fileName, nl.b(this.pkg, Integer.hashCode(this.docID) * 31, 31), 31);
        Long l = this.detectTime;
        int i3 = 0;
        if (l == null) {
            i = 0;
        } else {
            i = l.hashCode();
        }
        int i4 = (b + i) * 31;
        String str = this.sourceName;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        String str2 = this.appName;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return i5 + i3;
    }

    public String toString() {
        int i = this.docID;
        String str = this.pkg;
        String str2 = this.fileName;
        Long l = this.detectTime;
        String str3 = this.sourceName;
        String str4 = this.appName;
        StringBuilder b = s13.b("ThirdFileReference(docID=", i, ", pkg=", str, ", fileName=");
        b.append(str2);
        b.append(", detectTime=");
        b.append(l);
        b.append(", sourceName=");
        return fu.a(b, str3, ", appName=", str4, ")");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdFileReference(int i, String str, String str2, Long l, String str3, String str4) {
        super(QueryScope.THIRD_FILE, i, null, 4, null);
        Intrinsics.checkNotNullParameter(str, "pkg");
        Intrinsics.checkNotNullParameter(str2, "fileName");
        this.docID = i;
        this.pkg = str;
        this.fileName = str2;
        this.detectTime = l;
        this.sourceName = str3;
        this.appName = str4;
    }
}
