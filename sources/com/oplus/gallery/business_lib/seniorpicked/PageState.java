package com.oplus.gallery.business_lib.seniorpicked;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PageState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/business_lib/seniorpicked/PageState;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "STATE_ALL_MEDIA", "STATE_PICKED_MEDIA", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PageState extends Enum<PageState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PageState[] $VALUES;
    public static final PageState STATE_ALL_MEDIA = new PageState("STATE_ALL_MEDIA", 0, 0);
    public static final PageState STATE_PICKED_MEDIA = new PageState("STATE_PICKED_MEDIA", 1, 1);
    private final int value;

    private static final /* synthetic */ PageState[] $values() {
        return new PageState[]{STATE_ALL_MEDIA, STATE_PICKED_MEDIA};
    }

    static {
        PageState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PageState(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<PageState> getEntries() {
        return $ENTRIES;
    }

    public static PageState valueOf(String str) {
        return (PageState) Enum.valueOf(PageState.class, str);
    }

    public static PageState[] values() {
        return (PageState[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
