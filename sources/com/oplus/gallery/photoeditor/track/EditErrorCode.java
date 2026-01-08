package com.oplus.gallery.photoeditor.track;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditorErrorTrackHelper.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/track/EditErrorCode;", "", "(Ljava/lang/String;I)V", "DECODING_EXCEPTION", "CODING_EXCEPTION", "CAMERA_CONTEXT_EXCEPTION", "CAMERA_RESOURCE_EXCEPTION", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EditErrorCode extends Enum<EditErrorCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditErrorCode[] $VALUES;
    public static final EditErrorCode DECODING_EXCEPTION = new EditErrorCode("DECODING_EXCEPTION", 0);
    public static final EditErrorCode CODING_EXCEPTION = new EditErrorCode("CODING_EXCEPTION", 1);
    public static final EditErrorCode CAMERA_CONTEXT_EXCEPTION = new EditErrorCode("CAMERA_CONTEXT_EXCEPTION", 2);
    public static final EditErrorCode CAMERA_RESOURCE_EXCEPTION = new EditErrorCode("CAMERA_RESOURCE_EXCEPTION", 3);

    private static final /* synthetic */ EditErrorCode[] $values() {
        return new EditErrorCode[]{DECODING_EXCEPTION, CODING_EXCEPTION, CAMERA_CONTEXT_EXCEPTION, CAMERA_RESOURCE_EXCEPTION};
    }

    static {
        EditErrorCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EditErrorCode(String str, int i) {
    }

    public static EnumEntries<EditErrorCode> getEntries() {
        return $ENTRIES;
    }

    public static EditErrorCode valueOf(String str) {
        return (EditErrorCode) Enum.valueOf(EditErrorCode.class, str);
    }

    public static EditErrorCode[] values() {
        return (EditErrorCode[]) $VALUES.clone();
    }
}
