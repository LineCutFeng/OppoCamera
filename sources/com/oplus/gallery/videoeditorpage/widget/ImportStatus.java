package com.oplus.gallery.videoeditorpage.widget;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ImportVideoDialog.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/ImportStatus;", "", "(Ljava/lang/String;I)V", "START", "FINISH", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ImportStatus extends Enum<ImportStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ImportStatus[] $VALUES;
    public static final ImportStatus START = new ImportStatus("START", 0);
    public static final ImportStatus FINISH = new ImportStatus("FINISH", 1);

    private static final /* synthetic */ ImportStatus[] $values() {
        return new ImportStatus[]{START, FINISH};
    }

    static {
        ImportStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ImportStatus(String str, int i) {
    }

    public static EnumEntries<ImportStatus> getEntries() {
        return $ENTRIES;
    }

    public static ImportStatus valueOf(String str) {
        return (ImportStatus) Enum.valueOf(ImportStatus.class, str);
    }

    public static ImportStatus[] values() {
        return (ImportStatus[]) $VALUES.clone();
    }
}
