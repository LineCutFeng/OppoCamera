package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/BackType;", "", "(Ljava/lang/String;I)V", "LAST_PAGE", "FINISH_PAGE", "TO_PHOTO_PAGE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class BackType extends Enum<BackType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BackType[] $VALUES;
    public static final BackType LAST_PAGE = new BackType("LAST_PAGE", 0);
    public static final BackType FINISH_PAGE = new BackType("FINISH_PAGE", 1);
    public static final BackType TO_PHOTO_PAGE = new BackType("TO_PHOTO_PAGE", 2);

    private static final /* synthetic */ BackType[] $values() {
        return new BackType[]{LAST_PAGE, FINISH_PAGE, TO_PHOTO_PAGE};
    }

    static {
        BackType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private BackType(String str, int i) {
    }

    public static EnumEntries<BackType> getEntries() {
        return $ENTRIES;
    }

    public static BackType valueOf(String str) {
        return (BackType) Enum.valueOf(BackType.class, str);
    }

    public static BackType[] values() {
        return (BackType[]) $VALUES.clone();
    }
}
