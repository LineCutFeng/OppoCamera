package com.oplus.gallery.basebiz.task;

import com.oplus.aiunit.vision.coa;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IThumbTask.kt */
/* loaded from: classes8.dex */
public interface IThumbTask extends coa {

    /* compiled from: IThumbTask.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/basebiz/task/IThumbTask$TaskType;", "", "(Ljava/lang/String;I)V", "CLOUD", "LOCAL", "LOCAL_RETRY", "BLOCK", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class TaskType extends Enum<TaskType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TaskType[] $VALUES;
        public static final TaskType CLOUD = new TaskType("CLOUD", 0);
        public static final TaskType LOCAL = new TaskType("LOCAL", 1);
        public static final TaskType LOCAL_RETRY = new TaskType("LOCAL_RETRY", 2);
        public static final TaskType BLOCK = new TaskType("BLOCK", 3);

        private static final /* synthetic */ TaskType[] $values() {
            return new TaskType[]{CLOUD, LOCAL, LOCAL_RETRY, BLOCK};
        }

        static {
            TaskType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TaskType(String str, int i) {
        }

        public static EnumEntries<TaskType> getEntries() {
            return $ENTRIES;
        }

        public static TaskType valueOf(String str) {
            return (TaskType) Enum.valueOf(TaskType.class, str);
        }

        public static TaskType[] values() {
            return (TaskType[]) $VALUES.clone();
        }
    }

    TaskType b();
}
