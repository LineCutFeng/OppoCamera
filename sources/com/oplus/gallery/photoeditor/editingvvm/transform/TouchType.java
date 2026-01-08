package com.oplus.gallery.photoeditor.editingvvm.transform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransformParams.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transform/TouchType;", "", "(Ljava/lang/String;I)V", "BEGIN", "DOING", "END", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TouchType extends Enum<TouchType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TouchType[] $VALUES;
    public static final TouchType BEGIN = new TouchType("BEGIN", 0);
    public static final TouchType DOING = new TouchType("DOING", 1);
    public static final TouchType END = new TouchType("END", 2);

    private static final /* synthetic */ TouchType[] $values() {
        return new TouchType[]{BEGIN, DOING, END};
    }

    static {
        TouchType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TouchType(String str, int i) {
    }

    public static EnumEntries<TouchType> getEntries() {
        return $ENTRIES;
    }

    public static TouchType valueOf(String str) {
        return (TouchType) Enum.valueOf(TouchType.class, str);
    }

    public static TouchType[] values() {
        return (TouchType[]) $VALUES.clone();
    }
}
