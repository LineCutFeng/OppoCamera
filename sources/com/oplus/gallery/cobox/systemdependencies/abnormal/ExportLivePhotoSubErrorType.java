package com.oplus.gallery.cobox.systemdependencies.abnormal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CoBoxError.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/abnormal/ExportLivePhotoSubErrorType;", "", "(Ljava/lang/String;I)V", "EXPORT_LIVE_PHOTO_GET_PATH_FROM_URI_ERROR", "EXPORT_LIVE_PHOTO_UNSUPPORTED_SCHEME_ERROR", "EXPORT_LIVE_PHOTO_SAVE_TO_FILE_ERROR", "EXPORT_LIVE_PHOTO_SAVE_TO_FILE_EXCEPTION_ERROR", "EXPORT_LIVE_PHOTO_WRITE_EXIF_ERROR", "EXPORT_LIVE_PHOTO_WRITE_EXIF_EXCEPTION_ERROR", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExportLivePhotoSubErrorType extends Enum<ExportLivePhotoSubErrorType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportLivePhotoSubErrorType[] $VALUES;
    public static final ExportLivePhotoSubErrorType EXPORT_LIVE_PHOTO_GET_PATH_FROM_URI_ERROR = new ExportLivePhotoSubErrorType("EXPORT_LIVE_PHOTO_GET_PATH_FROM_URI_ERROR", 0);
    public static final ExportLivePhotoSubErrorType EXPORT_LIVE_PHOTO_UNSUPPORTED_SCHEME_ERROR = new ExportLivePhotoSubErrorType("EXPORT_LIVE_PHOTO_UNSUPPORTED_SCHEME_ERROR", 1);
    public static final ExportLivePhotoSubErrorType EXPORT_LIVE_PHOTO_SAVE_TO_FILE_ERROR = new ExportLivePhotoSubErrorType("EXPORT_LIVE_PHOTO_SAVE_TO_FILE_ERROR", 2);
    public static final ExportLivePhotoSubErrorType EXPORT_LIVE_PHOTO_SAVE_TO_FILE_EXCEPTION_ERROR = new ExportLivePhotoSubErrorType("EXPORT_LIVE_PHOTO_SAVE_TO_FILE_EXCEPTION_ERROR", 3);
    public static final ExportLivePhotoSubErrorType EXPORT_LIVE_PHOTO_WRITE_EXIF_ERROR = new ExportLivePhotoSubErrorType("EXPORT_LIVE_PHOTO_WRITE_EXIF_ERROR", 4);
    public static final ExportLivePhotoSubErrorType EXPORT_LIVE_PHOTO_WRITE_EXIF_EXCEPTION_ERROR = new ExportLivePhotoSubErrorType("EXPORT_LIVE_PHOTO_WRITE_EXIF_EXCEPTION_ERROR", 5);

    private static final /* synthetic */ ExportLivePhotoSubErrorType[] $values() {
        return new ExportLivePhotoSubErrorType[]{EXPORT_LIVE_PHOTO_GET_PATH_FROM_URI_ERROR, EXPORT_LIVE_PHOTO_UNSUPPORTED_SCHEME_ERROR, EXPORT_LIVE_PHOTO_SAVE_TO_FILE_ERROR, EXPORT_LIVE_PHOTO_SAVE_TO_FILE_EXCEPTION_ERROR, EXPORT_LIVE_PHOTO_WRITE_EXIF_ERROR, EXPORT_LIVE_PHOTO_WRITE_EXIF_EXCEPTION_ERROR};
    }

    static {
        ExportLivePhotoSubErrorType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExportLivePhotoSubErrorType(String str, int i) {
    }

    public static EnumEntries<ExportLivePhotoSubErrorType> getEntries() {
        return $ENTRIES;
    }

    public static ExportLivePhotoSubErrorType valueOf(String str) {
        return (ExportLivePhotoSubErrorType) Enum.valueOf(ExportLivePhotoSubErrorType.class, str);
    }

    public static ExportLivePhotoSubErrorType[] values() {
        return (ExportLivePhotoSubErrorType[]) $VALUES.clone();
    }
}
