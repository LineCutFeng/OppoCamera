package com.oplus.gallery.photoeditor.editingvvm.output;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SaveData.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/output/ContentEditFileProcessType;", "", "(Ljava/lang/String;I)V", "UPDATE", "CLEAR", "NONE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ContentEditFileProcessType extends Enum<ContentEditFileProcessType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ContentEditFileProcessType[] $VALUES;
    public static final ContentEditFileProcessType UPDATE = new ContentEditFileProcessType("UPDATE", 0);
    public static final ContentEditFileProcessType CLEAR = new ContentEditFileProcessType("CLEAR", 1);
    public static final ContentEditFileProcessType NONE = new ContentEditFileProcessType("NONE", 2);

    private static final /* synthetic */ ContentEditFileProcessType[] $values() {
        return new ContentEditFileProcessType[]{UPDATE, CLEAR, NONE};
    }

    static {
        ContentEditFileProcessType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ContentEditFileProcessType(String str, int i) {
    }

    public static EnumEntries<ContentEditFileProcessType> getEntries() {
        return $ENTRIES;
    }

    public static ContentEditFileProcessType valueOf(String str) {
        return (ContentEditFileProcessType) Enum.valueOf(ContentEditFileProcessType.class, str);
    }

    public static ContentEditFileProcessType[] values() {
        return (ContentEditFileProcessType[]) $VALUES.clone();
    }
}
