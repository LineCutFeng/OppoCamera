package com.oplus.gallery.videoeditorpage.video.business.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PageLevelEnum.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/base/PageLevelEnum;", "", "(Ljava/lang/String;I)V", "PAGE_LEVEL_FIRST", "PAGE_LEVEL_SECOND", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class PageLevelEnum extends Enum<PageLevelEnum> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PageLevelEnum[] $VALUES;
    public static final PageLevelEnum PAGE_LEVEL_FIRST = new PageLevelEnum("PAGE_LEVEL_FIRST", 0);
    public static final PageLevelEnum PAGE_LEVEL_SECOND = new PageLevelEnum("PAGE_LEVEL_SECOND", 1);

    private static final /* synthetic */ PageLevelEnum[] $values() {
        return new PageLevelEnum[]{PAGE_LEVEL_FIRST, PAGE_LEVEL_SECOND};
    }

    static {
        PageLevelEnum[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PageLevelEnum(String str, int i) {
    }

    public static EnumEntries<PageLevelEnum> getEntries() {
        return $ENTRIES;
    }

    public static PageLevelEnum valueOf(String str) {
        return (PageLevelEnum) Enum.valueOf(PageLevelEnum.class, str);
    }

    public static PageLevelEnum[] values() {
        return (PageLevelEnum[]) $VALUES.clone();
    }
}
