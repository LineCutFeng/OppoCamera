package com.oplus.gallery.photo_page.viewmodel.details;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DetailsPanelTransitionStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/details/DetailsPanelTransitionStatus;", "", "(Ljava/lang/String;I)V", "EnterStart", "EnterEnd", "ExitStart", "ExitEnd", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class DetailsPanelTransitionStatus extends Enum<DetailsPanelTransitionStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DetailsPanelTransitionStatus[] $VALUES;
    public static final DetailsPanelTransitionStatus EnterStart = new DetailsPanelTransitionStatus("EnterStart", 0);
    public static final DetailsPanelTransitionStatus EnterEnd = new DetailsPanelTransitionStatus("EnterEnd", 1);
    public static final DetailsPanelTransitionStatus ExitStart = new DetailsPanelTransitionStatus("ExitStart", 2);
    public static final DetailsPanelTransitionStatus ExitEnd = new DetailsPanelTransitionStatus("ExitEnd", 3);

    private static final /* synthetic */ DetailsPanelTransitionStatus[] $values() {
        return new DetailsPanelTransitionStatus[]{EnterStart, EnterEnd, ExitStart, ExitEnd};
    }

    static {
        DetailsPanelTransitionStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DetailsPanelTransitionStatus(String str, int i) {
    }

    public static EnumEntries<DetailsPanelTransitionStatus> getEntries() {
        return $ENTRIES;
    }

    public static DetailsPanelTransitionStatus valueOf(String str) {
        return (DetailsPanelTransitionStatus) Enum.valueOf(DetailsPanelTransitionStatus.class, str);
    }

    public static DetailsPanelTransitionStatus[] values() {
        return (DetailsPanelTransitionStatus[]) $VALUES.clone();
    }
}
