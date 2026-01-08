package com.oplus.gallery.videoeditorpage.memories.resource.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SongByTagRequestParam.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/memories/resource/data/SongCategory;", "", "(Ljava/lang/String;I)V", "VIDEO", "MEMORY", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SongCategory extends Enum<SongCategory> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SongCategory[] $VALUES;
    public static final SongCategory VIDEO = new SongCategory("VIDEO", 0);
    public static final SongCategory MEMORY = new SongCategory("MEMORY", 1);

    private static final /* synthetic */ SongCategory[] $values() {
        return new SongCategory[]{VIDEO, MEMORY};
    }

    static {
        SongCategory[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SongCategory(String str, int i) {
    }

    public static EnumEntries<SongCategory> getEntries() {
        return $ENTRIES;
    }

    public static SongCategory valueOf(String str) {
        return (SongCategory) Enum.valueOf(SongCategory.class, str);
    }

    public static SongCategory[] values() {
        return (SongCategory[]) $VALUES.clone();
    }
}
