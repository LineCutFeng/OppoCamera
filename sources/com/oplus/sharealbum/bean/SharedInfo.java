package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedInfo.kt */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u0003XD¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/oplus/sharealbum/bean/SharedInfo;", "", "ioData", "", "spaceData", "(Ljava/lang/String;Ljava/lang/String;)V", "getIoData", "()Ljava/lang/String;", "getSpaceData", "version", "getVersion", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "IOData", "SpaceData", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SharedInfo {
    private final String ioData;
    private final String spaceData;
    private final String version = "CK1";

    /* compiled from: SharedInfo.kt */
    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/oplus/sharealbum/bean/SharedInfo$IOData;", "", "groupId", "", "sysRecordId", "ownerUserId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "getOwnerUserId", "getSysRecordId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class IOData {
        private final String groupId;
        private final String ownerUserId;
        private final String sysRecordId;

        public IOData(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "groupId");
            Intrinsics.checkNotNullParameter(str3, "ownerUserId");
            this.groupId = str;
            this.sysRecordId = str2;
            this.ownerUserId = str3;
        }

        public static /* synthetic */ IOData copy$default(IOData iOData, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = iOData.groupId;
            }
            if ((i & 2) != 0) {
                str2 = iOData.sysRecordId;
            }
            if ((i & 4) != 0) {
                str3 = iOData.ownerUserId;
            }
            return iOData.copy(str, str2, str3);
        }

        public final String component1() {
            return this.groupId;
        }

        public final String component2() {
            return this.sysRecordId;
        }

        public final String component3() {
            return this.ownerUserId;
        }

        public final IOData copy(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "groupId");
            Intrinsics.checkNotNullParameter(str3, "ownerUserId");
            return new IOData(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IOData)) {
                return false;
            }
            IOData iOData = (IOData) obj;
            if (Intrinsics.areEqual(this.groupId, iOData.groupId) && Intrinsics.areEqual(this.sysRecordId, iOData.sysRecordId) && Intrinsics.areEqual(this.ownerUserId, iOData.ownerUserId)) {
                return true;
            }
            return false;
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final String getOwnerUserId() {
            return this.ownerUserId;
        }

        public final String getSysRecordId() {
            return this.sysRecordId;
        }

        public int hashCode() {
            int i;
            int hashCode = this.groupId.hashCode() * 31;
            String str = this.sysRecordId;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return this.ownerUserId.hashCode() + ((hashCode + i) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("IOData(groupId=");
            sb.append(this.groupId);
            sb.append(", sysRecordId=");
            sb.append(this.sysRecordId);
            sb.append(", ownerUserId=");
            return q15.a(sb, this.ownerUserId, ')');
        }
    }

    /* compiled from: SharedInfo.kt */
    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/oplus/sharealbum/bean/SharedInfo$SpaceData;", "", "groupUserId", "", "groupId", "(Ljava/lang/String;Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "getGroupUserId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class SpaceData {
        private final String groupId;
        private final String groupUserId;

        public SpaceData(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "groupUserId");
            Intrinsics.checkNotNullParameter(str2, "groupId");
            this.groupUserId = str;
            this.groupId = str2;
        }

        public static /* synthetic */ SpaceData copy$default(SpaceData spaceData, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = spaceData.groupUserId;
            }
            if ((i & 2) != 0) {
                str2 = spaceData.groupId;
            }
            return spaceData.copy(str, str2);
        }

        public final String component1() {
            return this.groupUserId;
        }

        public final String component2() {
            return this.groupId;
        }

        public final SpaceData copy(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "groupUserId");
            Intrinsics.checkNotNullParameter(str2, "groupId");
            return new SpaceData(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpaceData)) {
                return false;
            }
            SpaceData spaceData = (SpaceData) obj;
            if (Intrinsics.areEqual(this.groupUserId, spaceData.groupUserId) && Intrinsics.areEqual(this.groupId, spaceData.groupId)) {
                return true;
            }
            return false;
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final String getGroupUserId() {
            return this.groupUserId;
        }

        public int hashCode() {
            return this.groupId.hashCode() + (this.groupUserId.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SpaceData(groupUserId=");
            sb.append(this.groupUserId);
            sb.append(", groupId=");
            return q15.a(sb, this.groupId, ')');
        }
    }

    public SharedInfo(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "ioData");
        Intrinsics.checkNotNullParameter(str2, "spaceData");
        this.ioData = str;
        this.spaceData = str2;
    }

    public static /* synthetic */ SharedInfo copy$default(SharedInfo sharedInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sharedInfo.ioData;
        }
        if ((i & 2) != 0) {
            str2 = sharedInfo.spaceData;
        }
        return sharedInfo.copy(str, str2);
    }

    public final String component1() {
        return this.ioData;
    }

    public final String component2() {
        return this.spaceData;
    }

    public final SharedInfo copy(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "ioData");
        Intrinsics.checkNotNullParameter(str2, "spaceData");
        return new SharedInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedInfo)) {
            return false;
        }
        SharedInfo sharedInfo = (SharedInfo) obj;
        if (Intrinsics.areEqual(this.ioData, sharedInfo.ioData) && Intrinsics.areEqual(this.spaceData, sharedInfo.spaceData)) {
            return true;
        }
        return false;
    }

    public final String getIoData() {
        return this.ioData;
    }

    public final String getSpaceData() {
        return this.spaceData;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.spaceData.hashCode() + (this.ioData.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SharedInfo(ioData=");
        sb.append(this.ioData);
        sb.append(", spaceData=");
        return q15.a(sb, this.spaceData, ')');
    }
}
