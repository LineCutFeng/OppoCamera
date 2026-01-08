package com.oplus.backup.sdk.common.bean;

import com.oplus.aiunit.vision.mu7;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FileWrapper.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J)\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0011\u0010\f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006!"}, d2 = {"Lcom/oplus/backup/sdk/common/bean/FileWrapper;", "", "type", "", "path", "", SearchProtocol.QUERY_LENGTH, "", "(ILjava/lang/String;J)V", "isFile", "", "()Z", "isFolder", "getLength", "()J", "setLength", "(J)V", "getPath", "()Ljava/lang/String;", "setPath", "(Ljava/lang/String;)V", "getType", "()I", "setType", "(I)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "backup-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FileWrapper {
    private long length;
    private String path;
    private int type;

    public FileWrapper() {
        this(0, null, 0, 7, null);
    }

    public static /* synthetic */ FileWrapper copy$default(FileWrapper fileWrapper, int i, String str, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = fileWrapper.type;
        }
        if ((i2 & 2) != 0) {
            str = fileWrapper.path;
        }
        if ((i2 & 4) != 0) {
            j = fileWrapper.length;
        }
        return fileWrapper.copy(i, str, j);
    }

    public final int component1() {
        return this.type;
    }

    public final String component2() {
        return this.path;
    }

    public final long component3() {
        return this.length;
    }

    public final FileWrapper copy(int i, String str, long j) {
        return new FileWrapper(i, str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileWrapper)) {
            return false;
        }
        FileWrapper fileWrapper = (FileWrapper) obj;
        if (this.type == fileWrapper.type && Intrinsics.areEqual(this.path, fileWrapper.path) && this.length == fileWrapper.length) {
            return true;
        }
        return false;
    }

    public final long getLength() {
        return this.length;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.type) * 31;
        String str = this.path;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Long.hashCode(this.length) + ((hashCode + i) * 31);
    }

    public final boolean isFile() {
        if (this.type == 8) {
            return true;
        }
        return false;
    }

    public final boolean isFolder() {
        if (this.type == 4) {
            return true;
        }
        return false;
    }

    public final void setLength(long j) {
        this.length = j;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FileWrapper(type=");
        sb.append(this.type);
        sb.append(", path=");
        sb.append((Object) this.path);
        sb.append(", length=");
        return mu7.a(sb, this.length, ')');
    }

    public FileWrapper(int i, String str, long j) {
        this.type = i;
        this.path = str;
        this.length = j;
    }

    public /* synthetic */ FileWrapper(int i, String str, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? 0 : j);
    }
}
