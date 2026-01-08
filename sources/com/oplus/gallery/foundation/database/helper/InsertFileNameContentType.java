package com.oplus.gallery.foundation.database.helper;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PrivacyPersonalInfoTableHelper.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/database/helper/InsertFileNameContentType;", "", "(Ljava/lang/String;I)V", "REMOTE_MODEL", "SONG_RESOURCE", "TEMPLATE_RESOURCE", "MUSIC_SOURCE", "THEME_SOURCE", "libdbaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class InsertFileNameContentType extends Enum<InsertFileNameContentType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InsertFileNameContentType[] $VALUES;
    public static final InsertFileNameContentType REMOTE_MODEL = new InsertFileNameContentType("REMOTE_MODEL", 0);
    public static final InsertFileNameContentType SONG_RESOURCE = new InsertFileNameContentType("SONG_RESOURCE", 1);
    public static final InsertFileNameContentType TEMPLATE_RESOURCE = new InsertFileNameContentType("TEMPLATE_RESOURCE", 2);
    public static final InsertFileNameContentType MUSIC_SOURCE = new InsertFileNameContentType("MUSIC_SOURCE", 3);
    public static final InsertFileNameContentType THEME_SOURCE = new InsertFileNameContentType("THEME_SOURCE", 4);

    private static final /* synthetic */ InsertFileNameContentType[] $values() {
        return new InsertFileNameContentType[]{REMOTE_MODEL, SONG_RESOURCE, TEMPLATE_RESOURCE, MUSIC_SOURCE, THEME_SOURCE};
    }

    static {
        InsertFileNameContentType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private InsertFileNameContentType(String str, int i) {
    }

    public static EnumEntries<InsertFileNameContentType> getEntries() {
        return $ENTRIES;
    }

    public static InsertFileNameContentType valueOf(String str) {
        return (InsertFileNameContentType) Enum.valueOf(InsertFileNameContentType.class, str);
    }

    public static InsertFileNameContentType[] values() {
        return (InsertFileNameContentType[]) $VALUES.clone();
    }
}
