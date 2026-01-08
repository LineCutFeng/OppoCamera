package com.oplus.gallery.videoeditorpage.video.business.adjust;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AdjustAttr.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/adjust/FxProgressType;", "", "minProgress", "", "maxProgress", "(Ljava/lang/String;III)V", "getMaxProgress", "()I", "getMinProgress", "TYPE_POSITIVE_1", "TYPE_NEGATIVE_1", "TYPE_POSITIVE_5", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FxProgressType extends Enum<FxProgressType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FxProgressType[] $VALUES;
    private final int maxProgress;
    private final int minProgress;
    public static final FxProgressType TYPE_POSITIVE_1 = new FxProgressType("TYPE_POSITIVE_1", 0, 0, 1);
    public static final FxProgressType TYPE_NEGATIVE_1 = new FxProgressType("TYPE_NEGATIVE_1", 1, -1, 1);
    public static final FxProgressType TYPE_POSITIVE_5 = new FxProgressType("TYPE_POSITIVE_5", 2, 0, 5);

    private static final /* synthetic */ FxProgressType[] $values() {
        return new FxProgressType[]{TYPE_POSITIVE_1, TYPE_NEGATIVE_1, TYPE_POSITIVE_5};
    }

    static {
        FxProgressType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FxProgressType(String str, int i, int i2, int i3) {
        this.minProgress = i2;
        this.maxProgress = i3;
    }

    public static EnumEntries<FxProgressType> getEntries() {
        return $ENTRIES;
    }

    public static FxProgressType valueOf(String str) {
        return (FxProgressType) Enum.valueOf(FxProgressType.class, str);
    }

    public static FxProgressType[] values() {
        return (FxProgressType[]) $VALUES.clone();
    }

    public final int getMaxProgress() {
        return this.maxProgress;
    }

    public final int getMinProgress() {
        return this.minProgress;
    }
}
