package com.oplus.gallery.photoeditor.editingvvm.aigraffiti;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AIGraffitiStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiStatus;", "", "(Ljava/lang/String;I)V", "STATUS_START", "STATUS_SUCCESS", "STATUS_DOING", "STATUS_FAIL", "STATUS_IDLE", "STATUS_END", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AIGraffitiStatus extends Enum<AIGraffitiStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AIGraffitiStatus[] $VALUES;
    public static final AIGraffitiStatus STATUS_START = new AIGraffitiStatus("STATUS_START", 0);
    public static final AIGraffitiStatus STATUS_SUCCESS = new AIGraffitiStatus("STATUS_SUCCESS", 1);
    public static final AIGraffitiStatus STATUS_DOING = new AIGraffitiStatus("STATUS_DOING", 2);
    public static final AIGraffitiStatus STATUS_FAIL = new AIGraffitiStatus("STATUS_FAIL", 3);
    public static final AIGraffitiStatus STATUS_IDLE = new AIGraffitiStatus("STATUS_IDLE", 4);
    public static final AIGraffitiStatus STATUS_END = new AIGraffitiStatus("STATUS_END", 5);

    private static final /* synthetic */ AIGraffitiStatus[] $values() {
        return new AIGraffitiStatus[]{STATUS_START, STATUS_SUCCESS, STATUS_DOING, STATUS_FAIL, STATUS_IDLE, STATUS_END};
    }

    static {
        AIGraffitiStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AIGraffitiStatus(String str, int i) {
    }

    public static EnumEntries<AIGraffitiStatus> getEntries() {
        return $ENTRIES;
    }

    public static AIGraffitiStatus valueOf(String str) {
        return (AIGraffitiStatus) Enum.valueOf(AIGraffitiStatus.class, str);
    }

    public static AIGraffitiStatus[] values() {
        return (AIGraffitiStatus[]) $VALUES.clone();
    }
}
