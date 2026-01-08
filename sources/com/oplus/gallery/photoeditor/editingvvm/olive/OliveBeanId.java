package com.oplus.gallery.photoeditor.editingvvm.olive;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OliveUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/OliveBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "RECOVER", "INIT_COVER", "COVER", "SLIDING", "TOTAL_DURATION", "THUMBNAIL_LIST", "ADSORBENT_LIST", "START_TIME", "END_TIME", "OLIVE_ENABLE_STATUS", "OLIVE_SOUND_STATUS", "OLIVE_EXPORT_IMAGE", "OLIVE_SLOW_MOTION", "OLIVE_SLOW_MOTION_POSITION", "FIRST_THUMBNAIL_LOADED", "LAST_THUMBNAIL_LOADED", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OliveBeanId extends Enum<OliveBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OliveBeanId[] $VALUES;
    public static final OliveBeanId NONE = new OliveBeanId("NONE", 0);
    public static final OliveBeanId RECOVER = new OliveBeanId("RECOVER", 1);
    public static final OliveBeanId INIT_COVER = new OliveBeanId("INIT_COVER", 2);
    public static final OliveBeanId COVER = new OliveBeanId("COVER", 3);
    public static final OliveBeanId SLIDING = new OliveBeanId("SLIDING", 4);
    public static final OliveBeanId TOTAL_DURATION = new OliveBeanId("TOTAL_DURATION", 5);
    public static final OliveBeanId THUMBNAIL_LIST = new OliveBeanId("THUMBNAIL_LIST", 6);
    public static final OliveBeanId ADSORBENT_LIST = new OliveBeanId("ADSORBENT_LIST", 7);
    public static final OliveBeanId START_TIME = new OliveBeanId("START_TIME", 8);
    public static final OliveBeanId END_TIME = new OliveBeanId("END_TIME", 9);
    public static final OliveBeanId OLIVE_ENABLE_STATUS = new OliveBeanId("OLIVE_ENABLE_STATUS", 10);
    public static final OliveBeanId OLIVE_SOUND_STATUS = new OliveBeanId("OLIVE_SOUND_STATUS", 11);
    public static final OliveBeanId OLIVE_EXPORT_IMAGE = new OliveBeanId("OLIVE_EXPORT_IMAGE", 12);
    public static final OliveBeanId OLIVE_SLOW_MOTION = new OliveBeanId("OLIVE_SLOW_MOTION", 13);
    public static final OliveBeanId OLIVE_SLOW_MOTION_POSITION = new OliveBeanId("OLIVE_SLOW_MOTION_POSITION", 14);
    public static final OliveBeanId FIRST_THUMBNAIL_LOADED = new OliveBeanId("FIRST_THUMBNAIL_LOADED", 15);
    public static final OliveBeanId LAST_THUMBNAIL_LOADED = new OliveBeanId("LAST_THUMBNAIL_LOADED", 16);

    private static final /* synthetic */ OliveBeanId[] $values() {
        return new OliveBeanId[]{NONE, RECOVER, INIT_COVER, COVER, SLIDING, TOTAL_DURATION, THUMBNAIL_LIST, ADSORBENT_LIST, START_TIME, END_TIME, OLIVE_ENABLE_STATUS, OLIVE_SOUND_STATUS, OLIVE_EXPORT_IMAGE, OLIVE_SLOW_MOTION, OLIVE_SLOW_MOTION_POSITION, FIRST_THUMBNAIL_LOADED, LAST_THUMBNAIL_LOADED};
    }

    static {
        OliveBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OliveBeanId(String str, int i) {
    }

    public static EnumEntries<OliveBeanId> getEntries() {
        return $ENTRIES;
    }

    public static OliveBeanId valueOf(String str) {
        return (OliveBeanId) Enum.valueOf(OliveBeanId.class, str);
    }

    public static OliveBeanId[] values() {
        return (OliveBeanId[]) $VALUES.clone();
    }
}
