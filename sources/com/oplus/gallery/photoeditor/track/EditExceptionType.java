package com.oplus.gallery.photoeditor.track;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditorErrorTrackHelper.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/track/EditExceptionType;", "", "(Ljava/lang/String;I)V", "PHOTO_EXCEPTION", "AIUNIT_EXCEPTION", "CLOUD_EXCEPTION", "CAMERA_EXCEPTION", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EditExceptionType extends Enum<EditExceptionType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditExceptionType[] $VALUES;
    public static final EditExceptionType PHOTO_EXCEPTION = new EditExceptionType("PHOTO_EXCEPTION", 0);
    public static final EditExceptionType AIUNIT_EXCEPTION = new EditExceptionType("AIUNIT_EXCEPTION", 1);
    public static final EditExceptionType CLOUD_EXCEPTION = new EditExceptionType("CLOUD_EXCEPTION", 2);
    public static final EditExceptionType CAMERA_EXCEPTION = new EditExceptionType("CAMERA_EXCEPTION", 3);

    private static final /* synthetic */ EditExceptionType[] $values() {
        return new EditExceptionType[]{PHOTO_EXCEPTION, AIUNIT_EXCEPTION, CLOUD_EXCEPTION, CAMERA_EXCEPTION};
    }

    static {
        EditExceptionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EditExceptionType(String str, int i) {
    }

    public static EnumEntries<EditExceptionType> getEntries() {
        return $ENTRIES;
    }

    public static EditExceptionType valueOf(String str) {
        return (EditExceptionType) Enum.valueOf(EditExceptionType.class, str);
    }

    public static EditExceptionType[] values() {
        return (EditExceptionType[]) $VALUES.clone();
    }
}
