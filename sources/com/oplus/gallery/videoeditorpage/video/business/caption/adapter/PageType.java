package com.oplus.gallery.videoeditorpage.video.business.caption.adapter;

import com.oplus.gallery.videoeditorpage.R$string;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ViewPagerAdapter.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/PageType;", "", "value", "", "resId", "(Ljava/lang/String;III)V", "getResId", "()I", "getValue", "PAGE_TYPE_STYLE", "PAGE_TYPE_FONT", "PAGE_TYPE_TEXT", "PAGE_TYPE_STROKE", "PAGE_TYPE_SHADOW", "PAGE_TYPE_BACKGROUND", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class PageType extends Enum<PageType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PageType[] $VALUES;
    private final int resId;
    private final int value;
    public static final PageType PAGE_TYPE_STYLE = new PageType("PAGE_TYPE_STYLE", 0, 0, R$string.videoeditor_caption_text_style);
    public static final PageType PAGE_TYPE_FONT = new PageType("PAGE_TYPE_FONT", 1, 1, R$string.videoeditor_caption_text_font);
    public static final PageType PAGE_TYPE_TEXT = new PageType("PAGE_TYPE_TEXT", 2, 2, R$string.videoeditor_caption_text_text);
    public static final PageType PAGE_TYPE_STROKE = new PageType("PAGE_TYPE_STROKE", 3, 3, R$string.videoeditor_caption_text_stroke);
    public static final PageType PAGE_TYPE_SHADOW = new PageType("PAGE_TYPE_SHADOW", 4, 4, R$string.videoeditor_caption_text_shadow);
    public static final PageType PAGE_TYPE_BACKGROUND = new PageType("PAGE_TYPE_BACKGROUND", 5, 5, R$string.videoeditor_caption_text_background);

    private static final /* synthetic */ PageType[] $values() {
        return new PageType[]{PAGE_TYPE_STYLE, PAGE_TYPE_FONT, PAGE_TYPE_TEXT, PAGE_TYPE_STROKE, PAGE_TYPE_SHADOW, PAGE_TYPE_BACKGROUND};
    }

    static {
        PageType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PageType(String str, int i, int i2, int i3) {
        this.value = i2;
        this.resId = i3;
    }

    public static EnumEntries<PageType> getEntries() {
        return $ENTRIES;
    }

    public static PageType valueOf(String str) {
        return (PageType) Enum.valueOf(PageType.class, str);
    }

    public static PageType[] values() {
        return (PageType[]) $VALUES.clone();
    }

    public final int getResId() {
        return this.resId;
    }

    public final int getValue() {
        return this.value;
    }
}
