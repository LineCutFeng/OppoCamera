package com.oplus.gallery.cobox.systemdependencies.abnormal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CoBoxError.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/abnormal/ExportVideoSubErrorType;", "", "(Ljava/lang/String;I)V", "EXPORT_VIDEO_ENCODER_CREATE_ERROR", "EXPORT_VIDEO_ENCODER_START_ERROR", "EXPORT_VIDEO_ENCODER_GET_INPUT_SURFACE_ERROR", "EXPORT_VIDEO_MUXER_CREATE_ERROR", "EXPORT_VIDEO_DECODER_LOAD_ERROR", "EXPORT_VIDEO_DECODER_RUNTIME_ERROR", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExportVideoSubErrorType extends Enum<ExportVideoSubErrorType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportVideoSubErrorType[] $VALUES;
    public static final ExportVideoSubErrorType EXPORT_VIDEO_ENCODER_CREATE_ERROR = new ExportVideoSubErrorType("EXPORT_VIDEO_ENCODER_CREATE_ERROR", 0);
    public static final ExportVideoSubErrorType EXPORT_VIDEO_ENCODER_START_ERROR = new ExportVideoSubErrorType("EXPORT_VIDEO_ENCODER_START_ERROR", 1);
    public static final ExportVideoSubErrorType EXPORT_VIDEO_ENCODER_GET_INPUT_SURFACE_ERROR = new ExportVideoSubErrorType("EXPORT_VIDEO_ENCODER_GET_INPUT_SURFACE_ERROR", 2);
    public static final ExportVideoSubErrorType EXPORT_VIDEO_MUXER_CREATE_ERROR = new ExportVideoSubErrorType("EXPORT_VIDEO_MUXER_CREATE_ERROR", 3);
    public static final ExportVideoSubErrorType EXPORT_VIDEO_DECODER_LOAD_ERROR = new ExportVideoSubErrorType("EXPORT_VIDEO_DECODER_LOAD_ERROR", 4);
    public static final ExportVideoSubErrorType EXPORT_VIDEO_DECODER_RUNTIME_ERROR = new ExportVideoSubErrorType("EXPORT_VIDEO_DECODER_RUNTIME_ERROR", 5);

    private static final /* synthetic */ ExportVideoSubErrorType[] $values() {
        return new ExportVideoSubErrorType[]{EXPORT_VIDEO_ENCODER_CREATE_ERROR, EXPORT_VIDEO_ENCODER_START_ERROR, EXPORT_VIDEO_ENCODER_GET_INPUT_SURFACE_ERROR, EXPORT_VIDEO_MUXER_CREATE_ERROR, EXPORT_VIDEO_DECODER_LOAD_ERROR, EXPORT_VIDEO_DECODER_RUNTIME_ERROR};
    }

    static {
        ExportVideoSubErrorType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExportVideoSubErrorType(String str, int i) {
    }

    public static EnumEntries<ExportVideoSubErrorType> getEntries() {
        return $ENTRIES;
    }

    public static ExportVideoSubErrorType valueOf(String str) {
        return (ExportVideoSubErrorType) Enum.valueOf(ExportVideoSubErrorType.class, str);
    }

    public static ExportVideoSubErrorType[] values() {
        return (ExportVideoSubErrorType[]) $VALUES.clone();
    }
}
