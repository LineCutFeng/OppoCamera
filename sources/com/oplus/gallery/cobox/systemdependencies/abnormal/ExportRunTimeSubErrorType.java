package com.oplus.gallery.cobox.systemdependencies.abnormal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CoBoxError.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/abnormal/ExportRunTimeSubErrorType;", "", "(Ljava/lang/String;I)V", "EXPORT_RUNTIME_VIDEO_ENCODER_ERROR", "EXPORT_RUNTIME_WRITE_SAMPLE_DATA_ERROR", "EXPORT_RUNTIME_VIDEO_DECODER_ERROR", "EXPORT_RUNTIME_AUDIO_DECODER_ERROR", "EXPORT_RUNTIME_IMAGE_DECODER_ERROR", "EXPORT_RUNTIME_WATERMARK_DECODER_ERROR", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExportRunTimeSubErrorType extends Enum<ExportRunTimeSubErrorType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportRunTimeSubErrorType[] $VALUES;
    public static final ExportRunTimeSubErrorType EXPORT_RUNTIME_VIDEO_ENCODER_ERROR = new ExportRunTimeSubErrorType("EXPORT_RUNTIME_VIDEO_ENCODER_ERROR", 0);
    public static final ExportRunTimeSubErrorType EXPORT_RUNTIME_WRITE_SAMPLE_DATA_ERROR = new ExportRunTimeSubErrorType("EXPORT_RUNTIME_WRITE_SAMPLE_DATA_ERROR", 1);
    public static final ExportRunTimeSubErrorType EXPORT_RUNTIME_VIDEO_DECODER_ERROR = new ExportRunTimeSubErrorType("EXPORT_RUNTIME_VIDEO_DECODER_ERROR", 2);
    public static final ExportRunTimeSubErrorType EXPORT_RUNTIME_AUDIO_DECODER_ERROR = new ExportRunTimeSubErrorType("EXPORT_RUNTIME_AUDIO_DECODER_ERROR", 3);
    public static final ExportRunTimeSubErrorType EXPORT_RUNTIME_IMAGE_DECODER_ERROR = new ExportRunTimeSubErrorType("EXPORT_RUNTIME_IMAGE_DECODER_ERROR", 4);
    public static final ExportRunTimeSubErrorType EXPORT_RUNTIME_WATERMARK_DECODER_ERROR = new ExportRunTimeSubErrorType("EXPORT_RUNTIME_WATERMARK_DECODER_ERROR", 5);

    private static final /* synthetic */ ExportRunTimeSubErrorType[] $values() {
        return new ExportRunTimeSubErrorType[]{EXPORT_RUNTIME_VIDEO_ENCODER_ERROR, EXPORT_RUNTIME_WRITE_SAMPLE_DATA_ERROR, EXPORT_RUNTIME_VIDEO_DECODER_ERROR, EXPORT_RUNTIME_AUDIO_DECODER_ERROR, EXPORT_RUNTIME_IMAGE_DECODER_ERROR, EXPORT_RUNTIME_WATERMARK_DECODER_ERROR};
    }

    static {
        ExportRunTimeSubErrorType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExportRunTimeSubErrorType(String str, int i) {
    }

    public static EnumEntries<ExportRunTimeSubErrorType> getEntries() {
        return $ENTRIES;
    }

    public static ExportRunTimeSubErrorType valueOf(String str) {
        return (ExportRunTimeSubErrorType) Enum.valueOf(ExportRunTimeSubErrorType.class, str);
    }

    public static ExportRunTimeSubErrorType[] values() {
        return (ExportRunTimeSubErrorType[]) $VALUES.clone();
    }
}
