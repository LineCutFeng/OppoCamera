package com.oplus.gallery.framework.abilities.ocloudsync.metadata;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: BackupPrepareMetaDataErrorInfo.kt */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/metadata/BackupPrepareMetaDataErrorInfo;", "", "expiredCloudRecycleMetaDataCount", "", "expiredTmpDeleteMetaDataCount", "(II)V", "getExpiredCloudRecycleMetaDataCount", "()I", "setExpiredCloudRecycleMetaDataCount", "(I)V", "getExpiredTmpDeleteMetaDataCount", "setExpiredTmpDeleteMetaDataCount", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class BackupPrepareMetaDataErrorInfo {
    private int expiredCloudRecycleMetaDataCount;
    private int expiredTmpDeleteMetaDataCount;

    public BackupPrepareMetaDataErrorInfo() {
        this(0, 0, 3, null);
    }

    public static /* synthetic */ BackupPrepareMetaDataErrorInfo copy$default(BackupPrepareMetaDataErrorInfo backupPrepareMetaDataErrorInfo, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = backupPrepareMetaDataErrorInfo.expiredCloudRecycleMetaDataCount;
        }
        if ((i3 & 2) != 0) {
            i2 = backupPrepareMetaDataErrorInfo.expiredTmpDeleteMetaDataCount;
        }
        return backupPrepareMetaDataErrorInfo.copy(i, i2);
    }

    public final int component1() {
        return this.expiredCloudRecycleMetaDataCount;
    }

    public final int component2() {
        return this.expiredTmpDeleteMetaDataCount;
    }

    public final BackupPrepareMetaDataErrorInfo copy(int i, int i2) {
        return new BackupPrepareMetaDataErrorInfo(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackupPrepareMetaDataErrorInfo)) {
            return false;
        }
        BackupPrepareMetaDataErrorInfo backupPrepareMetaDataErrorInfo = (BackupPrepareMetaDataErrorInfo) obj;
        if (this.expiredCloudRecycleMetaDataCount == backupPrepareMetaDataErrorInfo.expiredCloudRecycleMetaDataCount && this.expiredTmpDeleteMetaDataCount == backupPrepareMetaDataErrorInfo.expiredTmpDeleteMetaDataCount) {
            return true;
        }
        return false;
    }

    public final int getExpiredCloudRecycleMetaDataCount() {
        return this.expiredCloudRecycleMetaDataCount;
    }

    public final int getExpiredTmpDeleteMetaDataCount() {
        return this.expiredTmpDeleteMetaDataCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.expiredTmpDeleteMetaDataCount) + (Integer.hashCode(this.expiredCloudRecycleMetaDataCount) * 31);
    }

    public final void setExpiredCloudRecycleMetaDataCount(int i) {
        this.expiredCloudRecycleMetaDataCount = i;
    }

    public final void setExpiredTmpDeleteMetaDataCount(int i) {
        this.expiredTmpDeleteMetaDataCount = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BackupPrepareMetaDataErrorInfo(expiredCloudRecycleMetaDataCount=");
        sb.append(this.expiredCloudRecycleMetaDataCount);
        sb.append(", expiredTmpDeleteMetaDataCount=");
        return kj1.a(sb, this.expiredTmpDeleteMetaDataCount, ')');
    }

    public BackupPrepareMetaDataErrorInfo(int i, int i2) {
        this.expiredCloudRecycleMetaDataCount = i;
        this.expiredTmpDeleteMetaDataCount = i2;
    }

    public /* synthetic */ BackupPrepareMetaDataErrorInfo(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
