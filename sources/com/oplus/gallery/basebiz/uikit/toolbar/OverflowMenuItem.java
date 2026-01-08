package com.oplus.gallery.basebiz.uikit.toolbar;

import androidx.annotation.StringRes;
import com.oplus.gallery.basebiz.R$string;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OverflowMenuItem.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/toolbar/OverflowMenuItem;", "", "id", "", "titleRes", "(Ljava/lang/String;III)V", "getId", "()I", "getTitleRes", "ITEM_SELECT", "ITEM_SETTING", "ITEM_SEARCH", "ITEM_DEBUG_ANIM_CONFIG", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OverflowMenuItem extends Enum<OverflowMenuItem> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OverflowMenuItem[] $VALUES;
    private final int id;
    private final int titleRes;
    public static final OverflowMenuItem ITEM_SELECT = new OverflowMenuItem("ITEM_SELECT", 0, 0, R$string.common_select);
    public static final OverflowMenuItem ITEM_SETTING = new OverflowMenuItem("ITEM_SETTING", 1, 1, R$string.main_settings);
    public static final OverflowMenuItem ITEM_SEARCH = new OverflowMenuItem("ITEM_SEARCH", 2, 2, R$string.common_search_title);
    public static final OverflowMenuItem ITEM_DEBUG_ANIM_CONFIG = new OverflowMenuItem("ITEM_DEBUG_ANIM_CONFIG", 3, 3, R$string.base_overflow_item_anim_debug);

    private static final /* synthetic */ OverflowMenuItem[] $values() {
        return new OverflowMenuItem[]{ITEM_SELECT, ITEM_SETTING, ITEM_SEARCH, ITEM_DEBUG_ANIM_CONFIG};
    }

    static {
        OverflowMenuItem[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OverflowMenuItem(String str, @StringRes int i, int i2, int i3) {
        this.id = i2;
        this.titleRes = i3;
    }

    public static EnumEntries<OverflowMenuItem> getEntries() {
        return $ENTRIES;
    }

    public static OverflowMenuItem valueOf(String str) {
        return (OverflowMenuItem) Enum.valueOf(OverflowMenuItem.class, str);
    }

    public static OverflowMenuItem[] values() {
        return (OverflowMenuItem[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }
}
