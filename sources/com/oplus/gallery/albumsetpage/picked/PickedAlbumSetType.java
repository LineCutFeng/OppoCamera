package com.oplus.gallery.albumsetpage.picked;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PickedAlbumSetViewDataBinding.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/albumsetpage/picked/PickedAlbumSetType;", "", "(Ljava/lang/String;I)V", "TRAVEL", "PERSON_PET", "MEMORIES", "LABEL", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PickedAlbumSetType extends Enum<PickedAlbumSetType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PickedAlbumSetType[] $VALUES;
    public static final PickedAlbumSetType TRAVEL = new PickedAlbumSetType("TRAVEL", 0);
    public static final PickedAlbumSetType PERSON_PET = new PickedAlbumSetType("PERSON_PET", 1);
    public static final PickedAlbumSetType MEMORIES = new PickedAlbumSetType("MEMORIES", 2);
    public static final PickedAlbumSetType LABEL = new PickedAlbumSetType("LABEL", 3);

    private static final /* synthetic */ PickedAlbumSetType[] $values() {
        return new PickedAlbumSetType[]{TRAVEL, PERSON_PET, MEMORIES, LABEL};
    }

    static {
        PickedAlbumSetType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PickedAlbumSetType(String str, int i) {
    }

    public static EnumEntries<PickedAlbumSetType> getEntries() {
        return $ENTRIES;
    }

    public static PickedAlbumSetType valueOf(String str) {
        return (PickedAlbumSetType) Enum.valueOf(PickedAlbumSetType.class, str);
    }

    public static PickedAlbumSetType[] values() {
        return (PickedAlbumSetType[]) $VALUES.clone();
    }
}
