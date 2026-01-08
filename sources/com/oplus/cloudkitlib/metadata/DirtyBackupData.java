package com.oplus.cloudkitlib.metadata;

import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.z53;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DirtyBackupData.kt */
@SourceDebugExtension({"SMAP\nDirtyBackupData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DirtyBackupData.kt\ncom/oplus/cloudkitlib/metadata/DirtyBackupData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,64:1\n1747#2,3:65\n215#3,2:68\n*S KotlinDebug\n*F\n+ 1 DirtyBackupData.kt\ncom/oplus/cloudkitlib/metadata/DirtyBackupData\n*L\n26#1:65,3\n31#1:68,2\n*E\n"})
/* loaded from: classes7.dex */
public final class DirtyBackupData<T> {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f13281a = new ArrayList();
    public final LinkedHashMap b = new LinkedHashMap();

    /* compiled from: DirtyBackupData.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/cloudkitlib/metadata/DirtyBackupData$BackupDataErrorType;", "", "(Ljava/lang/String;I)V", "UPDATE_NO_SYS_VERSION", "DELETE_NO_SYS_VERSION", "DELETE_NO_SYS_RECORD_ID", "NEED_FETCH", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class BackupDataErrorType extends Enum<BackupDataErrorType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BackupDataErrorType[] $VALUES;
        public static final BackupDataErrorType UPDATE_NO_SYS_VERSION = new BackupDataErrorType("UPDATE_NO_SYS_VERSION", 0);
        public static final BackupDataErrorType DELETE_NO_SYS_VERSION = new BackupDataErrorType("DELETE_NO_SYS_VERSION", 1);
        public static final BackupDataErrorType DELETE_NO_SYS_RECORD_ID = new BackupDataErrorType("DELETE_NO_SYS_RECORD_ID", 2);
        public static final BackupDataErrorType NEED_FETCH = new BackupDataErrorType("NEED_FETCH", 3);

        private static final /* synthetic */ BackupDataErrorType[] $values() {
            return new BackupDataErrorType[]{UPDATE_NO_SYS_VERSION, DELETE_NO_SYS_VERSION, DELETE_NO_SYS_RECORD_ID, NEED_FETCH};
        }

        static {
            BackupDataErrorType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BackupDataErrorType(String str, int i) {
        }

        public static EnumEntries<BackupDataErrorType> getEntries() {
            return $ENTRIES;
        }

        public static BackupDataErrorType valueOf(String str) {
            return (BackupDataErrorType) Enum.valueOf(BackupDataErrorType.class, str);
        }

        public static BackupDataErrorType[] values() {
            return (BackupDataErrorType[]) $VALUES.clone();
        }
    }

    public final String toString() {
        String b = z53.b(this.f13281a, new StringBuilder("DirtyBackup[normal="));
        for (Map.Entry entry : this.b.entrySet()) {
            BackupDataErrorType backupDataErrorType = (BackupDataErrorType) entry.getKey();
            List list = (List) entry.getValue();
            if (!list.isEmpty()) {
                StringBuilder a2 = d61.a(b, FileHighlighter.PARAMS_DIVIDER);
                a2.append(backupDataErrorType.name());
                a2.append('=');
                a2.append(list.size());
                b = a2.toString();
            }
        }
        return b + ']';
    }
}
