package com.oplus.gallery.cobox.systemdependencies.abnormal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CoBoxError.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/abnormal/ExportImageSubErrorType;", "", "(Ljava/lang/String;I)V", "EXPORT_IMAGE_CREATE_FRAME_BUFFER_ERROR", "EXPORT_IMAGE_DESTINATION_EMPTY_ERROR", "EXPORT_IMAGE_HWB_CREATE_BITMAP_EXCEPTION_ERROR", "EXPORT_IMAGE_HWB_CREATE_BITMAP_NULL_ERROR", "EXPORT_IMAGE_CREATE_BITMAP_NULL_ERROR", "EXPORT_IMAGE_SAVE_TO_FILE_ERROR", "EXPORT_IMAGE_SAVE_TO_FILE_EXCEPTION_ERROR", "EXPORT_IMAGE_WRITE_EXIF_ERROR", "EXPORT_IMAGE_WRITE_EXIF_EXCEPTION_ERROR", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExportImageSubErrorType extends Enum<ExportImageSubErrorType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportImageSubErrorType[] $VALUES;
    public static final ExportImageSubErrorType EXPORT_IMAGE_CREATE_FRAME_BUFFER_ERROR = new ExportImageSubErrorType("EXPORT_IMAGE_CREATE_FRAME_BUFFER_ERROR", 0);
    public static final ExportImageSubErrorType EXPORT_IMAGE_DESTINATION_EMPTY_ERROR = new ExportImageSubErrorType("EXPORT_IMAGE_DESTINATION_EMPTY_ERROR", 1);
    public static final ExportImageSubErrorType EXPORT_IMAGE_HWB_CREATE_BITMAP_EXCEPTION_ERROR = new ExportImageSubErrorType("EXPORT_IMAGE_HWB_CREATE_BITMAP_EXCEPTION_ERROR", 2);
    public static final ExportImageSubErrorType EXPORT_IMAGE_HWB_CREATE_BITMAP_NULL_ERROR = new ExportImageSubErrorType("EXPORT_IMAGE_HWB_CREATE_BITMAP_NULL_ERROR", 3);
    public static final ExportImageSubErrorType EXPORT_IMAGE_CREATE_BITMAP_NULL_ERROR = new ExportImageSubErrorType("EXPORT_IMAGE_CREATE_BITMAP_NULL_ERROR", 4);
    public static final ExportImageSubErrorType EXPORT_IMAGE_SAVE_TO_FILE_ERROR = new ExportImageSubErrorType("EXPORT_IMAGE_SAVE_TO_FILE_ERROR", 5);
    public static final ExportImageSubErrorType EXPORT_IMAGE_SAVE_TO_FILE_EXCEPTION_ERROR = new ExportImageSubErrorType("EXPORT_IMAGE_SAVE_TO_FILE_EXCEPTION_ERROR", 6);
    public static final ExportImageSubErrorType EXPORT_IMAGE_WRITE_EXIF_ERROR = new ExportImageSubErrorType("EXPORT_IMAGE_WRITE_EXIF_ERROR", 7);
    public static final ExportImageSubErrorType EXPORT_IMAGE_WRITE_EXIF_EXCEPTION_ERROR = new ExportImageSubErrorType("EXPORT_IMAGE_WRITE_EXIF_EXCEPTION_ERROR", 8);

    private static final /* synthetic */ ExportImageSubErrorType[] $values() {
        return new ExportImageSubErrorType[]{EXPORT_IMAGE_CREATE_FRAME_BUFFER_ERROR, EXPORT_IMAGE_DESTINATION_EMPTY_ERROR, EXPORT_IMAGE_HWB_CREATE_BITMAP_EXCEPTION_ERROR, EXPORT_IMAGE_HWB_CREATE_BITMAP_NULL_ERROR, EXPORT_IMAGE_CREATE_BITMAP_NULL_ERROR, EXPORT_IMAGE_SAVE_TO_FILE_ERROR, EXPORT_IMAGE_SAVE_TO_FILE_EXCEPTION_ERROR, EXPORT_IMAGE_WRITE_EXIF_ERROR, EXPORT_IMAGE_WRITE_EXIF_EXCEPTION_ERROR};
    }

    static {
        ExportImageSubErrorType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExportImageSubErrorType(String str, int i) {
    }

    public static EnumEntries<ExportImageSubErrorType> getEntries() {
        return $ENTRIES;
    }

    public static ExportImageSubErrorType valueOf(String str) {
        return (ExportImageSubErrorType) Enum.valueOf(ExportImageSubErrorType.class, str);
    }

    public static ExportImageSubErrorType[] values() {
        return (ExportImageSubErrorType[]) $VALUES.clone();
    }
}
