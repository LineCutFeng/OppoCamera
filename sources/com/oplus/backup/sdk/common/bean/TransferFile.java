package com.oplus.backup.sdk.common.bean;

import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferFile.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/oplus/backup/sdk/common/bean/TransferFile;", "", "srcPath", "", "destPath", "type", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getDestPath", "()Ljava/lang/String;", "setDestPath", "(Ljava/lang/String;)V", "getSrcPath", "setSrcPath", "getType", "()I", "setType", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "backup-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TransferFile {
    private String destPath;
    private String srcPath;
    private int type;

    public TransferFile() {
        this(null, null, 0, 7, null);
    }

    public static /* synthetic */ TransferFile copy$default(TransferFile transferFile, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = transferFile.srcPath;
        }
        if ((i2 & 2) != 0) {
            str2 = transferFile.destPath;
        }
        if ((i2 & 4) != 0) {
            i = transferFile.type;
        }
        return transferFile.copy(str, str2, i);
    }

    public final String component1() {
        return this.srcPath;
    }

    public final String component2() {
        return this.destPath;
    }

    public final int component3() {
        return this.type;
    }

    public final TransferFile copy(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "srcPath");
        Intrinsics.checkNotNullParameter(str2, "destPath");
        return new TransferFile(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransferFile)) {
            return false;
        }
        TransferFile transferFile = (TransferFile) obj;
        if (Intrinsics.areEqual(this.srcPath, transferFile.srcPath) && Intrinsics.areEqual(this.destPath, transferFile.destPath) && this.type == transferFile.type) {
            return true;
        }
        return false;
    }

    public final String getDestPath() {
        return this.destPath;
    }

    public final String getSrcPath() {
        return this.srcPath;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.type) + nl.b(this.destPath, this.srcPath.hashCode() * 31, 31);
    }

    public final void setDestPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.destPath = str;
    }

    public final void setSrcPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.srcPath = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TransferFile(srcPath=");
        sb.append(this.srcPath);
        sb.append(", destPath=");
        sb.append(this.destPath);
        sb.append(", type=");
        return kj1.a(sb, this.type, ')');
    }

    public TransferFile(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "srcPath");
        Intrinsics.checkNotNullParameter(str2, "destPath");
        this.srcPath = str;
        this.destPath = str2;
        this.type = i;
    }

    public /* synthetic */ TransferFile(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 8 : i);
    }
}
