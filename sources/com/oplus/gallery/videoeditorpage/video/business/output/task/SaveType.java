package com.oplus.gallery.videoeditorpage.video.business.output.task;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OutputData.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/output/task/SaveType;", "", "(Ljava/lang/String;I)V", "OLIVE", "VIDEO", "NORMAL", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SaveType extends Enum<SaveType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SaveType[] $VALUES;
    public static final SaveType OLIVE = new SaveType("OLIVE", 0);
    public static final SaveType VIDEO = new SaveType("VIDEO", 1);
    public static final SaveType NORMAL = new SaveType("NORMAL", 2);

    private static final /* synthetic */ SaveType[] $values() {
        return new SaveType[]{OLIVE, VIDEO, NORMAL};
    }

    static {
        SaveType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SaveType(String str, int i) {
    }

    public static EnumEntries<SaveType> getEntries() {
        return $ENTRIES;
    }

    public static SaveType valueOf(String str) {
        return (SaveType) Enum.valueOf(SaveType.class, str);
    }

    public static SaveType[] values() {
        return (SaveType[]) $VALUES.clone();
    }
}
