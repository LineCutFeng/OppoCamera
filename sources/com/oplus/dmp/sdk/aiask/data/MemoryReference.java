package com.oplus.dmp.sdk.aiask.data;

import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.u8b;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemoryReference.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B]\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003Ji\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0,H\u0016J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006/"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/MemoryReference;", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", SearchProtocol.DOC_ID_FIELD_NAME, "", GalleryOpenProvider.MEMORY_ID, "", "title", "titleHighlight", "Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "summary", "summaryHighlight", "appName", "updateTime", "", "thumbnailUri", "(ILjava/lang/String;Ljava/lang/String;Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;Ljava/lang/String;Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;Ljava/lang/String;JLjava/lang/String;)V", "getAppName", "()Ljava/lang/String;", "getDocID", "()I", "getMemoryId", "getSummary", "getSummaryHighlight", "()Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "getThumbnailUri", "getTitle", "getTitleHighlight", "getUpdateTime", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "getHighlights", "", "hashCode", "toString", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MemoryReference extends Reference {
    private final String appName;
    private final int docID;
    private final String memoryId;
    private final String summary;
    private final StringHighlight summaryHighlight;
    private final String thumbnailUri;
    private final String title;
    private final StringHighlight titleHighlight;
    private final long updateTime;

    public /* synthetic */ MemoryReference(int i, String str, String str2, StringHighlight stringHighlight, String str3, StringHighlight stringHighlight2, String str4, long j, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, str, str2, (i2 & 8) != 0 ? null : stringHighlight, str3, (i2 & 32) != 0 ? null : stringHighlight2, (i2 & 64) != 0 ? null : str4, j, (i2 & 256) != 0 ? "" : str5);
    }

    public static /* synthetic */ MemoryReference copy$default(MemoryReference memoryReference, int i, String str, String str2, StringHighlight stringHighlight, String str3, StringHighlight stringHighlight2, String str4, long j, String str5, int i2, Object obj) {
        int i3;
        String str6;
        String str7;
        StringHighlight stringHighlight3;
        String str8;
        StringHighlight stringHighlight4;
        String str9;
        long j2;
        String str10;
        if ((i2 & 1) != 0) {
            i3 = memoryReference.docID;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            str6 = memoryReference.memoryId;
        } else {
            str6 = str;
        }
        if ((i2 & 4) != 0) {
            str7 = memoryReference.title;
        } else {
            str7 = str2;
        }
        if ((i2 & 8) != 0) {
            stringHighlight3 = memoryReference.titleHighlight;
        } else {
            stringHighlight3 = stringHighlight;
        }
        if ((i2 & 16) != 0) {
            str8 = memoryReference.summary;
        } else {
            str8 = str3;
        }
        if ((i2 & 32) != 0) {
            stringHighlight4 = memoryReference.summaryHighlight;
        } else {
            stringHighlight4 = stringHighlight2;
        }
        if ((i2 & 64) != 0) {
            str9 = memoryReference.appName;
        } else {
            str9 = str4;
        }
        if ((i2 & 128) != 0) {
            j2 = memoryReference.updateTime;
        } else {
            j2 = j;
        }
        if ((i2 & 256) != 0) {
            str10 = memoryReference.thumbnailUri;
        } else {
            str10 = str5;
        }
        return memoryReference.copy(i3, str6, str7, stringHighlight3, str8, stringHighlight4, str9, j2, str10);
    }

    public final int component1() {
        return this.docID;
    }

    public final String component2() {
        return this.memoryId;
    }

    public final String component3() {
        return this.title;
    }

    public final StringHighlight component4() {
        return this.titleHighlight;
    }

    public final String component5() {
        return this.summary;
    }

    public final StringHighlight component6() {
        return this.summaryHighlight;
    }

    public final String component7() {
        return this.appName;
    }

    public final long component8() {
        return this.updateTime;
    }

    public final String component9() {
        return this.thumbnailUri;
    }

    public final MemoryReference copy(int i, String str, String str2, StringHighlight stringHighlight, String str3, StringHighlight stringHighlight2, String str4, long j, String str5) {
        Intrinsics.checkNotNullParameter(str, GalleryOpenProvider.MEMORY_ID);
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "summary");
        Intrinsics.checkNotNullParameter(str5, "thumbnailUri");
        return new MemoryReference(i, str, str2, stringHighlight, str3, stringHighlight2, str4, j, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemoryReference)) {
            return false;
        }
        MemoryReference memoryReference = (MemoryReference) obj;
        if (this.docID == memoryReference.docID && Intrinsics.areEqual(this.memoryId, memoryReference.memoryId) && Intrinsics.areEqual(this.title, memoryReference.title) && Intrinsics.areEqual(this.titleHighlight, memoryReference.titleHighlight) && Intrinsics.areEqual(this.summary, memoryReference.summary) && Intrinsics.areEqual(this.summaryHighlight, memoryReference.summaryHighlight) && Intrinsics.areEqual(this.appName, memoryReference.appName) && this.updateTime == memoryReference.updateTime && Intrinsics.areEqual(this.thumbnailUri, memoryReference.thumbnailUri)) {
            return true;
        }
        return false;
    }

    public final String getAppName() {
        return this.appName;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.Reference
    public int getDocID() {
        return this.docID;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.AbsHighlight
    public List<StringHighlight> getHighlights() {
        ArrayList arrayList = new ArrayList();
        StringHighlight stringHighlight = this.titleHighlight;
        if (stringHighlight != null) {
            arrayList.add(stringHighlight);
        }
        StringHighlight stringHighlight2 = this.summaryHighlight;
        if (stringHighlight2 != null) {
            arrayList.add(stringHighlight2);
        }
        return arrayList;
    }

    public final String getMemoryId() {
        return this.memoryId;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final StringHighlight getSummaryHighlight() {
        return this.summaryHighlight;
    }

    public final String getThumbnailUri() {
        return this.thumbnailUri;
    }

    public final String getTitle() {
        return this.title;
    }

    public final StringHighlight getTitleHighlight() {
        return this.titleHighlight;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        int i;
        int i2;
        int b = nl.b(this.title, nl.b(this.memoryId, Integer.hashCode(this.docID) * 31, 31), 31);
        StringHighlight stringHighlight = this.titleHighlight;
        int i3 = 0;
        if (stringHighlight == null) {
            i = 0;
        } else {
            i = stringHighlight.hashCode();
        }
        int b2 = nl.b(this.summary, (b + i) * 31, 31);
        StringHighlight stringHighlight2 = this.summaryHighlight;
        if (stringHighlight2 == null) {
            i2 = 0;
        } else {
            i2 = stringHighlight2.hashCode();
        }
        int i4 = (b2 + i2) * 31;
        String str = this.appName;
        if (str != null) {
            i3 = str.hashCode();
        }
        return this.thumbnailUri.hashCode() + u8b.a(this.updateTime, (i4 + i3) * 31, 31);
    }

    public String toString() {
        int i = this.docID;
        String str = this.memoryId;
        String str2 = this.title;
        StringHighlight stringHighlight = this.titleHighlight;
        String str3 = this.summary;
        StringHighlight stringHighlight2 = this.summaryHighlight;
        String str4 = this.appName;
        long j = this.updateTime;
        String str5 = this.thumbnailUri;
        StringBuilder b = s13.b("MemoryReference(docID=", i, ", memoryId=", str, ", title=");
        b.append(str2);
        b.append(", titleHighlight=");
        b.append(stringHighlight);
        b.append(", summary=");
        b.append(str3);
        b.append(", summaryHighlight=");
        b.append(stringHighlight2);
        b.append(", appName=");
        b.append(str4);
        b.append(", updateTime=");
        b.append(j);
        return o58.a(b, ", thumbnailUri=", str5, ")");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryReference(int i, String str, String str2, StringHighlight stringHighlight, String str3, StringHighlight stringHighlight2, String str4, long j, String str5) {
        super(QueryScope.MEMORY, i, null, 4, null);
        Intrinsics.checkNotNullParameter(str, GalleryOpenProvider.MEMORY_ID);
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "summary");
        Intrinsics.checkNotNullParameter(str5, "thumbnailUri");
        this.docID = i;
        this.memoryId = str;
        this.title = str2;
        this.titleHighlight = stringHighlight;
        this.summary = str3;
        this.summaryHighlight = stringHighlight2;
        this.appName = str4;
        this.updateTime = j;
        this.thumbnailUri = str5;
    }
}
