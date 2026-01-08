package com.oplus.gallery.videoeditorpage.video.cache;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CacheManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/cache/CleanModel;", "", "(Ljava/lang/String;I)V", "NONE", "AUTO_TMP", "AUTO_ALL", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CleanModel extends Enum<CleanModel> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CleanModel[] $VALUES;
    public static final CleanModel NONE = new CleanModel("NONE", 0);
    public static final CleanModel AUTO_TMP = new CleanModel("AUTO_TMP", 1);
    public static final CleanModel AUTO_ALL = new CleanModel("AUTO_ALL", 2);

    private static final /* synthetic */ CleanModel[] $values() {
        return new CleanModel[]{NONE, AUTO_TMP, AUTO_ALL};
    }

    static {
        CleanModel[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CleanModel(String str, int i) {
    }

    public static EnumEntries<CleanModel> getEntries() {
        return $ENTRIES;
    }

    public static CleanModel valueOf(String str) {
        return (CleanModel) Enum.valueOf(CleanModel.class, str);
    }

    public static CleanModel[] values() {
        return (CleanModel[]) $VALUES.clone();
    }
}
