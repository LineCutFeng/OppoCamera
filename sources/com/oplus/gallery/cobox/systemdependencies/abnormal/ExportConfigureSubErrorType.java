package com.oplus.gallery.cobox.systemdependencies.abnormal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CoBoxError.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/abnormal/ExportConfigureSubErrorType;", "", "(Ljava/lang/String;I)V", "EXPORT_CONFIG_VIDEO_CREATE_TEMP_FILE_ERROR", "EXPORT_CONFIG_VIDEO_CREATE_CACHE_DIR_ERROR", "EXPORT_CONFIG_VIDEO_EXCEPTION_ERROR", "EXPORT_CONFIG_NO_AUDIO_VIDEO_ERROR", "EXPORT_CONFIG_VIDEO_UNSUPPORTED_RESOLUTION", "EXPORT_CONFIG_VIDEO_ENCODER_CONFIG_ERROR", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExportConfigureSubErrorType extends Enum<ExportConfigureSubErrorType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportConfigureSubErrorType[] $VALUES;
    public static final ExportConfigureSubErrorType EXPORT_CONFIG_VIDEO_CREATE_TEMP_FILE_ERROR = new ExportConfigureSubErrorType("EXPORT_CONFIG_VIDEO_CREATE_TEMP_FILE_ERROR", 0);
    public static final ExportConfigureSubErrorType EXPORT_CONFIG_VIDEO_CREATE_CACHE_DIR_ERROR = new ExportConfigureSubErrorType("EXPORT_CONFIG_VIDEO_CREATE_CACHE_DIR_ERROR", 1);
    public static final ExportConfigureSubErrorType EXPORT_CONFIG_VIDEO_EXCEPTION_ERROR = new ExportConfigureSubErrorType("EXPORT_CONFIG_VIDEO_EXCEPTION_ERROR", 2);
    public static final ExportConfigureSubErrorType EXPORT_CONFIG_NO_AUDIO_VIDEO_ERROR = new ExportConfigureSubErrorType("EXPORT_CONFIG_NO_AUDIO_VIDEO_ERROR", 3);
    public static final ExportConfigureSubErrorType EXPORT_CONFIG_VIDEO_UNSUPPORTED_RESOLUTION = new ExportConfigureSubErrorType("EXPORT_CONFIG_VIDEO_UNSUPPORTED_RESOLUTION", 4);
    public static final ExportConfigureSubErrorType EXPORT_CONFIG_VIDEO_ENCODER_CONFIG_ERROR = new ExportConfigureSubErrorType("EXPORT_CONFIG_VIDEO_ENCODER_CONFIG_ERROR", 5);

    private static final /* synthetic */ ExportConfigureSubErrorType[] $values() {
        return new ExportConfigureSubErrorType[]{EXPORT_CONFIG_VIDEO_CREATE_TEMP_FILE_ERROR, EXPORT_CONFIG_VIDEO_CREATE_CACHE_DIR_ERROR, EXPORT_CONFIG_VIDEO_EXCEPTION_ERROR, EXPORT_CONFIG_NO_AUDIO_VIDEO_ERROR, EXPORT_CONFIG_VIDEO_UNSUPPORTED_RESOLUTION, EXPORT_CONFIG_VIDEO_ENCODER_CONFIG_ERROR};
    }

    static {
        ExportConfigureSubErrorType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExportConfigureSubErrorType(String str, int i) {
    }

    public static EnumEntries<ExportConfigureSubErrorType> getEntries() {
        return $ENTRIES;
    }

    public static ExportConfigureSubErrorType valueOf(String str) {
        return (ExportConfigureSubErrorType) Enum.valueOf(ExportConfigureSubErrorType.class, str);
    }

    public static ExportConfigureSubErrorType[] values() {
        return (ExportConfigureSubErrorType[]) $VALUES.clone();
    }
}
