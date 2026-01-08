package com.oplus.gallery.photoeditor.editingvvm.aihd;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AihdStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aihd/AihdStatus;", "", "(Ljava/lang/String;I)V", "STATUS_START", "STATUS_SUCCESS", "STATUS_DOING", "STATUS_FAIL", "STATUS_IDLE", "STATUS_UPDATE_PROCESS", "STATUS_CANCEL", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AihdStatus extends Enum<AihdStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AihdStatus[] $VALUES;
    public static final AihdStatus STATUS_START = new AihdStatus("STATUS_START", 0);
    public static final AihdStatus STATUS_SUCCESS = new AihdStatus("STATUS_SUCCESS", 1);
    public static final AihdStatus STATUS_DOING = new AihdStatus("STATUS_DOING", 2);
    public static final AihdStatus STATUS_FAIL = new AihdStatus("STATUS_FAIL", 3);
    public static final AihdStatus STATUS_IDLE = new AihdStatus("STATUS_IDLE", 4);
    public static final AihdStatus STATUS_UPDATE_PROCESS = new AihdStatus("STATUS_UPDATE_PROCESS", 5);
    public static final AihdStatus STATUS_CANCEL = new AihdStatus("STATUS_CANCEL", 6);

    private static final /* synthetic */ AihdStatus[] $values() {
        return new AihdStatus[]{STATUS_START, STATUS_SUCCESS, STATUS_DOING, STATUS_FAIL, STATUS_IDLE, STATUS_UPDATE_PROCESS, STATUS_CANCEL};
    }

    static {
        AihdStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AihdStatus(String str, int i) {
    }

    public static EnumEntries<AihdStatus> getEntries() {
        return $ENTRIES;
    }

    public static AihdStatus valueOf(String str) {
        return (AihdStatus) Enum.valueOf(AihdStatus.class, str);
    }

    public static AihdStatus[] values() {
        return (AihdStatus[]) $VALUES.clone();
    }
}
