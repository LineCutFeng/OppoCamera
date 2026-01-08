package com.oplus.interconnect.share.sdk.data;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedRecord.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/SharedRecord;", "", "type", "Lcom/oplus/interconnect/share/sdk/data/MimeType;", "content", "", "uri", "extraData", "", "(Lcom/oplus/interconnect/share/sdk/data/MimeType;Ljava/lang/String;Ljava/lang/String;[B)V", "getContent", "()Ljava/lang/String;", "getExtraData", "()[B", "getType", "()Lcom/oplus/interconnect/share/sdk/data/MimeType;", "getUri", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SharedRecord {
    private final String content;
    private final byte[] extraData;
    private final MimeType type;
    private final String uri;

    public SharedRecord(MimeType mimeType, String str, String str2, byte[] bArr) {
        this.type = mimeType;
        this.content = str;
        this.uri = str2;
        this.extraData = bArr;
    }

    public static /* synthetic */ SharedRecord copy$default(SharedRecord sharedRecord, MimeType mimeType, String str, String str2, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            mimeType = sharedRecord.type;
        }
        if ((i & 2) != 0) {
            str = sharedRecord.content;
        }
        if ((i & 4) != 0) {
            str2 = sharedRecord.uri;
        }
        if ((i & 8) != 0) {
            bArr = sharedRecord.extraData;
        }
        return sharedRecord.copy(mimeType, str, str2, bArr);
    }

    public final MimeType component1() {
        return this.type;
    }

    public final String component2() {
        return this.content;
    }

    public final String component3() {
        return this.uri;
    }

    public final byte[] component4() {
        return this.extraData;
    }

    public final SharedRecord copy(MimeType mimeType, String str, String str2, byte[] bArr) {
        return new SharedRecord(mimeType, str, str2, bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedRecord)) {
            return false;
        }
        SharedRecord sharedRecord = (SharedRecord) obj;
        if (this.type == sharedRecord.type && Intrinsics.areEqual(this.content, sharedRecord.content) && Intrinsics.areEqual(this.uri, sharedRecord.uri) && Intrinsics.areEqual(this.extraData, sharedRecord.extraData)) {
            return true;
        }
        return false;
    }

    public final String getContent() {
        return this.content;
    }

    public final byte[] getExtraData() {
        return this.extraData;
    }

    public final MimeType getType() {
        return this.type;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int i;
        int i2;
        int hashCode = this.type.hashCode() * 31;
        String str = this.content;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = (hashCode + i) * 31;
        String str2 = this.uri;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        byte[] bArr = this.extraData;
        if (bArr != null) {
            i3 = Arrays.hashCode(bArr);
        }
        return i5 + i3;
    }

    public String toString() {
        return "SharedRecord(type=" + this.type + ", content=" + this.content + ", uri=" + this.uri + ", extraData=" + Arrays.toString(this.extraData) + ')';
    }

    public /* synthetic */ SharedRecord(MimeType mimeType, String str, String str2, byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mimeType, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? new byte[0] : bArr);
    }
}
