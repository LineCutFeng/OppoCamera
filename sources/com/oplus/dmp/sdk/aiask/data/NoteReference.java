package com.oplus.dmp.sdk.aiask.data;

import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.u8b;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NoteReference.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005¢\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0016J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00060"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/NoteReference;", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", SearchProtocol.DOC_ID_FIELD_NAME, "", "localId", "", "chunkIdList", "", "title", "titleHighlight", "Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "text", "textHighlight", "updateTime", "", "thumbnailUri", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;Ljava/lang/String;Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;JLjava/lang/String;)V", "getChunkIdList", "()Ljava/util/List;", "getDocID", "()I", "getLocalId", "()Ljava/lang/String;", "getText", "getTextHighlight", "()Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "getThumbnailUri", "getTitle", "getTitleHighlight", "getUpdateTime", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "getHighlights", "hashCode", "toString", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NoteReference extends Reference {
    private final List<Integer> chunkIdList;
    private final int docID;
    private final String localId;
    private final String text;
    private final StringHighlight textHighlight;
    private final String thumbnailUri;
    private final String title;
    private final StringHighlight titleHighlight;
    private final long updateTime;

    public /* synthetic */ NoteReference(int i, String str, List list, String str2, StringHighlight stringHighlight, String str3, StringHighlight stringHighlight2, long j, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, str, list, str2, (i2 & 16) != 0 ? null : stringHighlight, str3, (i2 & 64) != 0 ? null : stringHighlight2, j, (i2 & 256) != 0 ? "" : str4);
    }

    public static /* synthetic */ NoteReference copy$default(NoteReference noteReference, int i, String str, List list, String str2, StringHighlight stringHighlight, String str3, StringHighlight stringHighlight2, long j, String str4, int i2, Object obj) {
        int i3;
        String str5;
        List list2;
        String str6;
        StringHighlight stringHighlight3;
        String str7;
        StringHighlight stringHighlight4;
        long j2;
        String str8;
        if ((i2 & 1) != 0) {
            i3 = noteReference.docID;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            str5 = noteReference.localId;
        } else {
            str5 = str;
        }
        if ((i2 & 4) != 0) {
            list2 = noteReference.chunkIdList;
        } else {
            list2 = list;
        }
        if ((i2 & 8) != 0) {
            str6 = noteReference.title;
        } else {
            str6 = str2;
        }
        if ((i2 & 16) != 0) {
            stringHighlight3 = noteReference.titleHighlight;
        } else {
            stringHighlight3 = stringHighlight;
        }
        if ((i2 & 32) != 0) {
            str7 = noteReference.text;
        } else {
            str7 = str3;
        }
        if ((i2 & 64) != 0) {
            stringHighlight4 = noteReference.textHighlight;
        } else {
            stringHighlight4 = stringHighlight2;
        }
        if ((i2 & 128) != 0) {
            j2 = noteReference.updateTime;
        } else {
            j2 = j;
        }
        if ((i2 & 256) != 0) {
            str8 = noteReference.thumbnailUri;
        } else {
            str8 = str4;
        }
        return noteReference.copy(i3, str5, list2, str6, stringHighlight3, str7, stringHighlight4, j2, str8);
    }

    public final int component1() {
        return this.docID;
    }

    public final String component2() {
        return this.localId;
    }

    public final List<Integer> component3() {
        return this.chunkIdList;
    }

    public final String component4() {
        return this.title;
    }

    public final StringHighlight component5() {
        return this.titleHighlight;
    }

    public final String component6() {
        return this.text;
    }

    public final StringHighlight component7() {
        return this.textHighlight;
    }

    public final long component8() {
        return this.updateTime;
    }

    public final String component9() {
        return this.thumbnailUri;
    }

    public final NoteReference copy(int i, String str, List<Integer> list, String str2, StringHighlight stringHighlight, String str3, StringHighlight stringHighlight2, long j, String str4) {
        Intrinsics.checkNotNullParameter(str, "localId");
        Intrinsics.checkNotNullParameter(list, "chunkIdList");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "text");
        Intrinsics.checkNotNullParameter(str4, "thumbnailUri");
        return new NoteReference(i, str, list, str2, stringHighlight, str3, stringHighlight2, j, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoteReference)) {
            return false;
        }
        NoteReference noteReference = (NoteReference) obj;
        if (this.docID == noteReference.docID && Intrinsics.areEqual(this.localId, noteReference.localId) && Intrinsics.areEqual(this.chunkIdList, noteReference.chunkIdList) && Intrinsics.areEqual(this.title, noteReference.title) && Intrinsics.areEqual(this.titleHighlight, noteReference.titleHighlight) && Intrinsics.areEqual(this.text, noteReference.text) && Intrinsics.areEqual(this.textHighlight, noteReference.textHighlight) && this.updateTime == noteReference.updateTime && Intrinsics.areEqual(this.thumbnailUri, noteReference.thumbnailUri)) {
            return true;
        }
        return false;
    }

    public final List<Integer> getChunkIdList() {
        return this.chunkIdList;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.Reference
    public int getDocID() {
        return this.docID;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.AbsHighlight
    public List<StringHighlight> getHighlights() {
        ArrayList arrayList = new ArrayList();
        StringHighlight stringHighlight = this.textHighlight;
        if (stringHighlight != null) {
            arrayList.add(stringHighlight);
        }
        StringHighlight stringHighlight2 = this.titleHighlight;
        if (stringHighlight2 != null) {
            arrayList.add(stringHighlight2);
        }
        return arrayList;
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final String getText() {
        return this.text;
    }

    public final StringHighlight getTextHighlight() {
        return this.textHighlight;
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
        int b = nl.b(this.title, ra3.a(this.chunkIdList, nl.b(this.localId, Integer.hashCode(this.docID) * 31, 31), 31), 31);
        StringHighlight stringHighlight = this.titleHighlight;
        int i2 = 0;
        if (stringHighlight == null) {
            i = 0;
        } else {
            i = stringHighlight.hashCode();
        }
        int b2 = nl.b(this.text, (b + i) * 31, 31);
        StringHighlight stringHighlight2 = this.textHighlight;
        if (stringHighlight2 != null) {
            i2 = stringHighlight2.hashCode();
        }
        return this.thumbnailUri.hashCode() + u8b.a(this.updateTime, (b2 + i2) * 31, 31);
    }

    public String toString() {
        int i = this.docID;
        String str = this.localId;
        List<Integer> list = this.chunkIdList;
        String str2 = this.title;
        StringHighlight stringHighlight = this.titleHighlight;
        String str3 = this.text;
        StringHighlight stringHighlight2 = this.textHighlight;
        long j = this.updateTime;
        String str4 = this.thumbnailUri;
        StringBuilder b = s13.b("NoteReference(docID=", i, ", localId=", str, ", chunkIdList=");
        b.append(list);
        b.append(", title=");
        b.append(str2);
        b.append(", titleHighlight=");
        b.append(stringHighlight);
        b.append(", text=");
        b.append(str3);
        b.append(", textHighlight=");
        b.append(stringHighlight2);
        b.append(", updateTime=");
        b.append(j);
        return o58.a(b, ", thumbnailUri=", str4, ")");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public NoteReference(int i, String str, List<Integer> list, String str2, StringHighlight stringHighlight, String str3, StringHighlight stringHighlight2, long j, String str4) {
        super(QueryScope.NOTE, i, null, 4, null);
        Intrinsics.checkNotNullParameter(str, "localId");
        Intrinsics.checkNotNullParameter(list, "chunkIdList");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "text");
        Intrinsics.checkNotNullParameter(str4, "thumbnailUri");
        this.docID = i;
        this.localId = str;
        this.chunkIdList = list;
        this.title = str2;
        this.titleHighlight = stringHighlight;
        this.text = str3;
        this.textHighlight = stringHighlight2;
        this.updateTime = j;
        this.thumbnailUri = str4;
    }
}
