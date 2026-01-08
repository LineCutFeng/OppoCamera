package com.oplus.gallery.framework.abilities.ocloudsync.metadata;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: BackupEndErrorDataInfo.kt */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/metadata/BackupEndErrorDataInfo;", "", "deleteMetaDataCount", "", "cloudDataNoSysVersionCount", "cloudDataNoGlobalIdMetaCount", "(III)V", "getCloudDataNoGlobalIdMetaCount", "()I", "setCloudDataNoGlobalIdMetaCount", "(I)V", "getCloudDataNoSysVersionCount", "setCloudDataNoSysVersionCount", "getDeleteMetaDataCount", "setDeleteMetaDataCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class BackupEndErrorDataInfo {
    private int cloudDataNoGlobalIdMetaCount;
    private int cloudDataNoSysVersionCount;
    private int deleteMetaDataCount;

    public BackupEndErrorDataInfo() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ BackupEndErrorDataInfo copy$default(BackupEndErrorDataInfo backupEndErrorDataInfo, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = backupEndErrorDataInfo.deleteMetaDataCount;
        }
        if ((i4 & 2) != 0) {
            i2 = backupEndErrorDataInfo.cloudDataNoSysVersionCount;
        }
        if ((i4 & 4) != 0) {
            i3 = backupEndErrorDataInfo.cloudDataNoGlobalIdMetaCount;
        }
        return backupEndErrorDataInfo.copy(i, i2, i3);
    }

    public final int component1() {
        return this.deleteMetaDataCount;
    }

    public final int component2() {
        return this.cloudDataNoSysVersionCount;
    }

    public final int component3() {
        return this.cloudDataNoGlobalIdMetaCount;
    }

    public final BackupEndErrorDataInfo copy(int i, int i2, int i3) {
        return new BackupEndErrorDataInfo(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackupEndErrorDataInfo)) {
            return false;
        }
        BackupEndErrorDataInfo backupEndErrorDataInfo = (BackupEndErrorDataInfo) obj;
        if (this.deleteMetaDataCount == backupEndErrorDataInfo.deleteMetaDataCount && this.cloudDataNoSysVersionCount == backupEndErrorDataInfo.cloudDataNoSysVersionCount && this.cloudDataNoGlobalIdMetaCount == backupEndErrorDataInfo.cloudDataNoGlobalIdMetaCount) {
            return true;
        }
        return false;
    }

    public final int getCloudDataNoGlobalIdMetaCount() {
        return this.cloudDataNoGlobalIdMetaCount;
    }

    public final int getCloudDataNoSysVersionCount() {
        return this.cloudDataNoSysVersionCount;
    }

    public final int getDeleteMetaDataCount() {
        return this.deleteMetaDataCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.cloudDataNoGlobalIdMetaCount) + l65.a(this.cloudDataNoSysVersionCount, Integer.hashCode(this.deleteMetaDataCount) * 31, 31);
    }

    public final void setCloudDataNoGlobalIdMetaCount(int i) {
        this.cloudDataNoGlobalIdMetaCount = i;
    }

    public final void setCloudDataNoSysVersionCount(int i) {
        this.cloudDataNoSysVersionCount = i;
    }

    public final void setDeleteMetaDataCount(int i) {
        this.deleteMetaDataCount = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BackupEndErrorDataInfo(deleteMetaDataCount=");
        sb.append(this.deleteMetaDataCount);
        sb.append(", cloudDataNoSysVersionCount=");
        sb.append(this.cloudDataNoSysVersionCount);
        sb.append(", cloudDataNoGlobalIdMetaCount=");
        return kj1.a(sb, this.cloudDataNoGlobalIdMetaCount, ')');
    }

    public BackupEndErrorDataInfo(int i, int i2, int i3) {
        this.deleteMetaDataCount = i;
        this.cloudDataNoSysVersionCount = i2;
        this.cloudDataNoGlobalIdMetaCount = i3;
    }

    public /* synthetic */ BackupEndErrorDataInfo(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }
}
