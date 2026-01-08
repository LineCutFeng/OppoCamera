package com.oplus.gallery.business_lib.viewmodel.limit;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LimitRule.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/limit/SelectLimitType;", "", "isFixedLimit", "", "(Ljava/lang/String;IZ)V", "()Z", "NO_LIMIT", "LIMIT_MAX_SIZE", "LIMIT_SINGLE_IMAGE_SIZE", "LIMIT_SINGLE_VIDEO_SIZE", "LIMIT_FIXED_SELECTED", "LIMIT_MAX_COUNT", "LIMIT_STRATEGY_IMAGE", "LIMIT_MIN_VIDEO_DURATION", "LIMIT_MAX_OLIVE_DURATION", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SelectLimitType extends Enum<SelectLimitType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SelectLimitType[] $VALUES;
    private final boolean isFixedLimit;
    public static final SelectLimitType NO_LIMIT = new SelectLimitType("NO_LIMIT", 0, false);
    public static final SelectLimitType LIMIT_MAX_SIZE = new SelectLimitType("LIMIT_MAX_SIZE", 1, false);
    public static final SelectLimitType LIMIT_SINGLE_IMAGE_SIZE = new SelectLimitType("LIMIT_SINGLE_IMAGE_SIZE", 2, true);
    public static final SelectLimitType LIMIT_SINGLE_VIDEO_SIZE = new SelectLimitType("LIMIT_SINGLE_VIDEO_SIZE", 3, true);
    public static final SelectLimitType LIMIT_FIXED_SELECTED = new SelectLimitType("LIMIT_FIXED_SELECTED", 4, true);
    public static final SelectLimitType LIMIT_MAX_COUNT = new SelectLimitType("LIMIT_MAX_COUNT", 5, false);
    public static final SelectLimitType LIMIT_STRATEGY_IMAGE = new SelectLimitType("LIMIT_STRATEGY_IMAGE", 6, true);
    public static final SelectLimitType LIMIT_MIN_VIDEO_DURATION = new SelectLimitType("LIMIT_MIN_VIDEO_DURATION", 7, true);
    public static final SelectLimitType LIMIT_MAX_OLIVE_DURATION = new SelectLimitType("LIMIT_MAX_OLIVE_DURATION", 8, true);

    private static final /* synthetic */ SelectLimitType[] $values() {
        return new SelectLimitType[]{NO_LIMIT, LIMIT_MAX_SIZE, LIMIT_SINGLE_IMAGE_SIZE, LIMIT_SINGLE_VIDEO_SIZE, LIMIT_FIXED_SELECTED, LIMIT_MAX_COUNT, LIMIT_STRATEGY_IMAGE, LIMIT_MIN_VIDEO_DURATION, LIMIT_MAX_OLIVE_DURATION};
    }

    static {
        SelectLimitType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SelectLimitType(String str, int i, boolean z) {
        this.isFixedLimit = z;
    }

    public static EnumEntries<SelectLimitType> getEntries() {
        return $ENTRIES;
    }

    public static SelectLimitType valueOf(String str) {
        return (SelectLimitType) Enum.valueOf(SelectLimitType.class, str);
    }

    public static SelectLimitType[] values() {
        return (SelectLimitType[]) $VALUES.clone();
    }

    public final boolean isFixedLimit() {
        return this.isFixedLimit;
    }
}
