package com.oplus.gallery.framework.abilities.selection;

import com.oplus.aiunit.vision.psj;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ISelectionAbility.kt */
/* loaded from: classes9.dex */
public interface ISelectionAbility extends AutoCloseable {

    /* compiled from: ISelectionAbility.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/selection/ISelectionAbility$DataSourceType;", "", "(Ljava/lang/String;I)V", "TYPE_ALL_ALBUM_SET", "TYPE_OTHER_ALBUM_SET", "TYPE_MEMORIES_ALBUM_SET", "TYPE_PERSON_ALBUM_SET", "TYPE_OTHER_PERSON_ALBUM_SET", "TYPE_LOCAL_ALBUM", "TYPE_RECYCLE_ALBUM", "TYPE_NO_BUILTIN_DATA_SOURCE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class DataSourceType extends Enum<DataSourceType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DataSourceType[] $VALUES;
        public static final DataSourceType TYPE_ALL_ALBUM_SET = new DataSourceType("TYPE_ALL_ALBUM_SET", 0);
        public static final DataSourceType TYPE_OTHER_ALBUM_SET = new DataSourceType("TYPE_OTHER_ALBUM_SET", 1);
        public static final DataSourceType TYPE_MEMORIES_ALBUM_SET = new DataSourceType("TYPE_MEMORIES_ALBUM_SET", 2);
        public static final DataSourceType TYPE_PERSON_ALBUM_SET = new DataSourceType("TYPE_PERSON_ALBUM_SET", 3);
        public static final DataSourceType TYPE_OTHER_PERSON_ALBUM_SET = new DataSourceType("TYPE_OTHER_PERSON_ALBUM_SET", 4);
        public static final DataSourceType TYPE_LOCAL_ALBUM = new DataSourceType("TYPE_LOCAL_ALBUM", 5);
        public static final DataSourceType TYPE_RECYCLE_ALBUM = new DataSourceType("TYPE_RECYCLE_ALBUM", 6);
        public static final DataSourceType TYPE_NO_BUILTIN_DATA_SOURCE = new DataSourceType("TYPE_NO_BUILTIN_DATA_SOURCE", 7);

        private static final /* synthetic */ DataSourceType[] $values() {
            return new DataSourceType[]{TYPE_ALL_ALBUM_SET, TYPE_OTHER_ALBUM_SET, TYPE_MEMORIES_ALBUM_SET, TYPE_PERSON_ALBUM_SET, TYPE_OTHER_PERSON_ALBUM_SET, TYPE_LOCAL_ALBUM, TYPE_RECYCLE_ALBUM, TYPE_NO_BUILTIN_DATA_SOURCE};
        }

        static {
            DataSourceType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private DataSourceType(String str, int i) {
        }

        public static EnumEntries<DataSourceType> getEntries() {
            return $ENTRIES;
        }

        public static DataSourceType valueOf(String str) {
            return (DataSourceType) Enum.valueOf(DataSourceType.class, str);
        }

        public static DataSourceType[] values() {
            return (DataSourceType[]) $VALUES.clone();
        }
    }

    void n2(int i);

    psj w0(DataSourceType dataSourceType);

    psj z5(int i);
}
