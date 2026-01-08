package com.oplus.gallery.foundation.database.trigger;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DataDiffOperationManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/foundation/database/trigger/DataOperationProcessorType;", "", TriggerEvent.NOTIFICATION_TAG, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "LOCAL_MEDIA_DIFF", "ALBUM_MEDIA_DIFF", "EDIT_MEDIA_DIFF", "OCR_PAGES_DIFF", "SCAN_LABEL_DIFF", "libdbaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class DataOperationProcessorType extends Enum<DataOperationProcessorType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DataOperationProcessorType[] $VALUES;
    private final String tag;
    public static final DataOperationProcessorType LOCAL_MEDIA_DIFF = new DataOperationProcessorType("LOCAL_MEDIA_DIFF", 0, "LocalMediaDiffChangeProcessor");
    public static final DataOperationProcessorType ALBUM_MEDIA_DIFF = new DataOperationProcessorType("ALBUM_MEDIA_DIFF", 1, "AlbumMediaDiffChangeProcessor");
    public static final DataOperationProcessorType EDIT_MEDIA_DIFF = new DataOperationProcessorType("EDIT_MEDIA_DIFF", 2, "EditMediaDiffChangeProcessor");
    public static final DataOperationProcessorType OCR_PAGES_DIFF = new DataOperationProcessorType("OCR_PAGES_DIFF", 3, "OcrPagesDiffChangeProcessor");
    public static final DataOperationProcessorType SCAN_LABEL_DIFF = new DataOperationProcessorType("SCAN_LABEL_DIFF", 4, "ScanLabelDiffChangeProcessor");

    private static final /* synthetic */ DataOperationProcessorType[] $values() {
        return new DataOperationProcessorType[]{LOCAL_MEDIA_DIFF, ALBUM_MEDIA_DIFF, EDIT_MEDIA_DIFF, OCR_PAGES_DIFF, SCAN_LABEL_DIFF};
    }

    static {
        DataOperationProcessorType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DataOperationProcessorType(String str, int i, String str2) {
        this.tag = str2;
    }

    public static EnumEntries<DataOperationProcessorType> getEntries() {
        return $ENTRIES;
    }

    public static DataOperationProcessorType valueOf(String str) {
        return (DataOperationProcessorType) Enum.valueOf(DataOperationProcessorType.class, str);
    }

    public static DataOperationProcessorType[] values() {
        return (DataOperationProcessorType[]) $VALUES.clone();
    }

    public final String getTag() {
        return this.tag;
    }
}
