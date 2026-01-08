package com.oplus.gallery.photoeditor.editingvvm.pmsticker;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PmStickerUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerBeanUiId;", "", "(Ljava/lang/String;I)V", "NONE", "INIT", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PmStickerBeanUiId extends Enum<PmStickerBeanUiId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PmStickerBeanUiId[] $VALUES;
    public static final PmStickerBeanUiId NONE = new PmStickerBeanUiId("NONE", 0);
    public static final PmStickerBeanUiId INIT = new PmStickerBeanUiId("INIT", 1);

    private static final /* synthetic */ PmStickerBeanUiId[] $values() {
        return new PmStickerBeanUiId[]{NONE, INIT};
    }

    static {
        PmStickerBeanUiId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PmStickerBeanUiId(String str, int i) {
    }

    public static EnumEntries<PmStickerBeanUiId> getEntries() {
        return $ENTRIES;
    }

    public static PmStickerBeanUiId valueOf(String str) {
        return (PmStickerBeanUiId) Enum.valueOf(PmStickerBeanUiId.class, str);
    }

    public static PmStickerBeanUiId[] values() {
        return (PmStickerBeanUiId[]) $VALUES.clone();
    }
}
