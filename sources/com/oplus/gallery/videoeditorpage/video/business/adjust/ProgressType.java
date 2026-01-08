package com.oplus.gallery.videoeditorpage.video.business.adjust;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AdjustAttr.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/adjust/ProgressType;", "", "minProgress", "", "maxProgress", "defaultProgress", "(Ljava/lang/String;IIII)V", "getDefaultProgress", "()I", "getMaxProgress", "getMinProgress", "TYPE_POSITIVE_100", "TYPE_NEGATIVE_100", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ProgressType extends Enum<ProgressType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProgressType[] $VALUES;
    private final int defaultProgress;
    private final int maxProgress;
    private final int minProgress;
    public static final ProgressType TYPE_POSITIVE_100 = new ProgressType("TYPE_POSITIVE_100", 0, 0, 100, 0);
    public static final ProgressType TYPE_NEGATIVE_100 = new ProgressType("TYPE_NEGATIVE_100", 1, -100, 100, 0);

    private static final /* synthetic */ ProgressType[] $values() {
        return new ProgressType[]{TYPE_POSITIVE_100, TYPE_NEGATIVE_100};
    }

    static {
        ProgressType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ProgressType(String str, int i, int i2, int i3, int i4) {
        this.minProgress = i2;
        this.maxProgress = i3;
        this.defaultProgress = i4;
    }

    public static EnumEntries<ProgressType> getEntries() {
        return $ENTRIES;
    }

    public static ProgressType valueOf(String str) {
        return (ProgressType) Enum.valueOf(ProgressType.class, str);
    }

    public static ProgressType[] values() {
        return (ProgressType[]) $VALUES.clone();
    }

    public final int getDefaultProgress() {
        return this.defaultProgress;
    }

    public final int getMaxProgress() {
        return this.maxProgress;
    }

    public final int getMinProgress() {
        return this.minProgress;
    }
}
