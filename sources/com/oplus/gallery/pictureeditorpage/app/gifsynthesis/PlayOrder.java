package com.oplus.gallery.pictureeditorpage.app.gifsynthesis;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IGifSynthesisPreviewOperator.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/PlayOrder;", "", "(Ljava/lang/String;I)V", "ORDER_POSITIVE", "ORDER_REVERSE", "ORDER_FETCH", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PlayOrder extends Enum<PlayOrder> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayOrder[] $VALUES;
    public static final PlayOrder ORDER_POSITIVE = new PlayOrder("ORDER_POSITIVE", 0);
    public static final PlayOrder ORDER_REVERSE = new PlayOrder("ORDER_REVERSE", 1);
    public static final PlayOrder ORDER_FETCH = new PlayOrder("ORDER_FETCH", 2);

    private static final /* synthetic */ PlayOrder[] $values() {
        return new PlayOrder[]{ORDER_POSITIVE, ORDER_REVERSE, ORDER_FETCH};
    }

    static {
        PlayOrder[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PlayOrder(String str, int i) {
    }

    public static EnumEntries<PlayOrder> getEntries() {
        return $ENTRIES;
    }

    public static PlayOrder valueOf(String str) {
        return (PlayOrder) Enum.valueOf(PlayOrder.class, str);
    }

    public static PlayOrder[] values() {
        return (PlayOrder[]) $VALUES.clone();
    }
}
