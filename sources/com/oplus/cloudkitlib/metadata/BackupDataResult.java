package com.oplus.cloudkitlib.metadata;

import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupResponseError;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupResponseRecord;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.wn;
import com.oplus.aiunit.vision.xj1;
import com.oplus.aiunit.vision.ydb;
import com.oplus.channel.client.data.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BackupDataResult.kt */
/* loaded from: classes7.dex */
public final class BackupDataResult<T extends wn<?>> {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f13276a;
    public final ArrayList b = new ArrayList();
    public final LinkedHashMap c = new LinkedHashMap();

    /* compiled from: BackupDataResult.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/cloudkitlib/metadata/BackupDataResult$BackupError;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "toString", "", "FILE_UPLOAD_EXPIRED", "FILE_UPLOAD_NOT_MATCH", "SYS_RECORD_ID_NOT_FOUND", "NEED_FETCH", "UNIQUE_ID_EXIST", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class BackupError extends Enum<BackupError> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BackupError[] $VALUES;
        private final int code;
        public static final BackupError FILE_UPLOAD_EXPIRED = new BackupError("FILE_UPLOAD_EXPIRED", 0, 1108);
        public static final BackupError FILE_UPLOAD_NOT_MATCH = new BackupError("FILE_UPLOAD_NOT_MATCH", 1, 1109);
        public static final BackupError SYS_RECORD_ID_NOT_FOUND = new BackupError("SYS_RECORD_ID_NOT_FOUND", 2, 1201);
        public static final BackupError NEED_FETCH = new BackupError("NEED_FETCH", 3, 1202);
        public static final BackupError UNIQUE_ID_EXIST = new BackupError("UNIQUE_ID_EXIST", 4, 1204);

        private static final /* synthetic */ BackupError[] $values() {
            return new BackupError[]{FILE_UPLOAD_EXPIRED, FILE_UPLOAD_NOT_MATCH, SYS_RECORD_ID_NOT_FOUND, NEED_FETCH, UNIQUE_ID_EXIST};
        }

        static {
            BackupError[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BackupError(String str, int i, int i2) {
            this.code = i2;
        }

        public static EnumEntries<BackupError> getEntries() {
            return $ENTRIES;
        }

        public static BackupError valueOf(String str) {
            return (BackupError) Enum.valueOf(BackupError.class, str);
        }

        public static BackupError[] values() {
            return (BackupError[]) $VALUES.clone();
        }

        public final int getCode() {
            return this.code;
        }

        @Override // java.lang.Enum, java.lang.Object
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(name());
            sb.append("(code=");
            return kj1.a(sb, this.code, ')');
        }
    }

    public BackupDataResult(List<? extends T> list, List<? extends CloudBackupResponseRecord> list2, List<? extends CloudBackupResponseError> list3) {
        Intrinsics.checkNotNullParameter(list, "backupList");
        Intrinsics.checkNotNullParameter(list2, "successList");
        Intrinsics.checkNotNullParameter(list3, "errorList");
        this.f13276a = true;
        this.f13276a = list3.isEmpty();
        for (CloudBackupResponseRecord cloudBackupResponseRecord : list2) {
            Iterator<? extends T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    wn wnVar = (wn) it.next();
                    if (Intrinsics.areEqual(wnVar.getSysRecordId(), cloudBackupResponseRecord.getSysRecordId())) {
                        wnVar.setSysVersion(cloudBackupResponseRecord.getSysVersion());
                        if (cloudBackupResponseRecord.getSysCreateTime() != 0) {
                            wnVar.setSysCreateTime(cloudBackupResponseRecord.getSysCreateTime());
                        }
                        if (cloudBackupResponseRecord.getSysUpdateTime() != 0) {
                            wnVar.setSysUpdateTime(cloudBackupResponseRecord.getSysUpdateTime());
                        }
                        Integer valueOf = Integer.valueOf(wnVar.getSysStatus());
                        String operatorType = wnVar.getOperatorType();
                        Intrinsics.checkNotNullExpressionValue(operatorType, "getOperatorType(...)");
                        Integer a2 = a(valueOf, operatorType);
                        if (a2 != null) {
                            wnVar.setSysStatus(a2.intValue());
                        }
                        this.b.add(wnVar);
                    }
                }
            }
        }
        for (CloudBackupResponseError cloudBackupResponseError : list3) {
            Iterator<? extends T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    wn wnVar2 = (wn) it2.next();
                    if (Intrinsics.areEqual(wnVar2.getSysRecordId(), cloudBackupResponseError.getSysRecordId())) {
                        String sysRecordInfo = cloudBackupResponseError.getSysRecordInfo();
                        if (sysRecordInfo != null) {
                            CloudMetaDataRecord cloudMetaDataRecord = (CloudMetaDataRecord) ydb.c(sysRecordInfo, CloudMetaDataRecord.class);
                            wnVar2.setSysVersion(cloudMetaDataRecord.getSysVersion());
                            if (cloudMetaDataRecord.getSysCreateTime() != 0) {
                                wnVar2.setSysCreateTime(cloudMetaDataRecord.getSysCreateTime());
                            }
                            if (cloudMetaDataRecord.getSysUpdateTime() != 0) {
                                wnVar2.setSysUpdateTime(cloudMetaDataRecord.getSysUpdateTime());
                            }
                            if (cloudMetaDataRecord.getSysRecordId() != null) {
                                wnVar2.setSysRecordId(cloudMetaDataRecord.getSysRecordId());
                            }
                            Integer valueOf2 = Integer.valueOf(wnVar2.getSysStatus());
                            String operatorType2 = wnVar2.getOperatorType();
                            Intrinsics.checkNotNullExpressionValue(operatorType2, "getOperatorType(...)");
                            Integer a3 = a(valueOf2, operatorType2);
                            if (a3 != null) {
                                wnVar2.setSysStatus(a3.intValue());
                            }
                        }
                        ((List) this.c.computeIfAbsent(Integer.valueOf(cloudBackupResponseError.getCloudKitError().getSubServerErrorCode()), new Function(xj1.INSTANCE) { // from class: com.oplus.aiunit.vision.wj1

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ Function1 f11712a;

                            {
                                this.f11712a = r1;
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                Function1 function1 = this.f11712a;
                                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                                return (List) function1.invoke(obj);
                            }
                        })).add(wnVar2);
                    }
                }
            }
        }
    }

    public static Integer a(Integer num, String str) {
        switch (str.hashCode()) {
            case -1708141616:
                if (!str.equals("recycleAndReplace")) {
                    return num;
                }
                return 2;
            case -1352294148:
                if (!str.equals(Action.LIFE_CIRCLE_VALUE_CREATE)) {
                    return num;
                }
                return 0;
            case -372993320:
                if (!str.equals("createAndRecycle")) {
                    return num;
                }
                return 2;
            case 587196648:
                if (!str.equals("deleteAndReplace")) {
                    return num;
                }
                return 1;
            case 1094496948:
                str.equals("replace");
                return num;
            case 1482649834:
                if (!str.equals("resumeAndReplace")) {
                    return num;
                }
                return 0;
            default:
                return num;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackupDataResult(isAllSuccess=");
        sb.append(this.f13276a);
        sb.append(", successList=");
        u4c.b(this.b, sb, ", errors=");
        sb.append(this.c.keySet());
        sb.append(')');
        return sb.toString();
    }
}
