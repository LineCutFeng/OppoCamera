package com.oplus.gallery.business_lib.model.data.pet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: RelationShipType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0018\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/business_lib/model/data/pet/RelationShipType;", "", "(Ljava/lang/String;I)V", "CUSTOM", "NONE", "SELF", "DAD", "MOM", "MATE", "SON", "DAUGHTER", "GRANDFATHER", "GRANDMOTHER", "MATERNAL_GRANDFATHER", "MATERNAL_GRANDMOTHER", "OLDER_SISTER", "YOUNGER_SISTER", "OLDER_BROTHER", "YOUNGER_BROTHER", "RELATIVES", "FRIEND", "CLASSMATE", "COLLEAGUE", "PET", "OTHER", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class RelationShipType extends Enum<RelationShipType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RelationShipType[] $VALUES;
    public static final RelationShipType CUSTOM = new RelationShipType("CUSTOM", 0);
    public static final RelationShipType NONE = new RelationShipType("NONE", 1);
    public static final RelationShipType SELF = new RelationShipType("SELF", 2);
    public static final RelationShipType DAD = new RelationShipType("DAD", 3);
    public static final RelationShipType MOM = new RelationShipType("MOM", 4);
    public static final RelationShipType MATE = new RelationShipType("MATE", 5);
    public static final RelationShipType SON = new RelationShipType("SON", 6);
    public static final RelationShipType DAUGHTER = new RelationShipType("DAUGHTER", 7);
    public static final RelationShipType GRANDFATHER = new RelationShipType("GRANDFATHER", 8);
    public static final RelationShipType GRANDMOTHER = new RelationShipType("GRANDMOTHER", 9);
    public static final RelationShipType MATERNAL_GRANDFATHER = new RelationShipType("MATERNAL_GRANDFATHER", 10);
    public static final RelationShipType MATERNAL_GRANDMOTHER = new RelationShipType("MATERNAL_GRANDMOTHER", 11);
    public static final RelationShipType OLDER_SISTER = new RelationShipType("OLDER_SISTER", 12);
    public static final RelationShipType YOUNGER_SISTER = new RelationShipType("YOUNGER_SISTER", 13);
    public static final RelationShipType OLDER_BROTHER = new RelationShipType("OLDER_BROTHER", 14);
    public static final RelationShipType YOUNGER_BROTHER = new RelationShipType("YOUNGER_BROTHER", 15);
    public static final RelationShipType RELATIVES = new RelationShipType("RELATIVES", 16);
    public static final RelationShipType FRIEND = new RelationShipType("FRIEND", 17);
    public static final RelationShipType CLASSMATE = new RelationShipType("CLASSMATE", 18);
    public static final RelationShipType COLLEAGUE = new RelationShipType("COLLEAGUE", 19);
    public static final RelationShipType PET = new RelationShipType("PET", 20);
    public static final RelationShipType OTHER = new RelationShipType("OTHER", 21);

    private static final /* synthetic */ RelationShipType[] $values() {
        return new RelationShipType[]{CUSTOM, NONE, SELF, DAD, MOM, MATE, SON, DAUGHTER, GRANDFATHER, GRANDMOTHER, MATERNAL_GRANDFATHER, MATERNAL_GRANDMOTHER, OLDER_SISTER, YOUNGER_SISTER, OLDER_BROTHER, YOUNGER_BROTHER, RELATIVES, FRIEND, CLASSMATE, COLLEAGUE, PET, OTHER};
    }

    static {
        RelationShipType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RelationShipType(String str, int i) {
    }

    public static EnumEntries<RelationShipType> getEntries() {
        return $ENTRIES;
    }

    public static RelationShipType valueOf(String str) {
        return (RelationShipType) Enum.valueOf(RelationShipType.class, str);
    }

    public static RelationShipType[] values() {
        return (RelationShipType[]) $VALUES.clone();
    }
}
