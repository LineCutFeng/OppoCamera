package com.oplus.gallery.basebiz.constants;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IntentConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/oplus/gallery/basebiz/constants/IntentConstant$CShotPageConstant$Feature", "", "Lcom/oplus/gallery/basebiz/constants/IntentConstant$CShotPageConstant$Feature;", "<init>", "(Ljava/lang/String;I)V", "CSHOT_RELEASE_DEFAULT", "CSHOT_GIF_SYNTHESIS_EDITOR", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class IntentConstant$CShotPageConstant$Feature extends Enum<IntentConstant$CShotPageConstant$Feature> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IntentConstant$CShotPageConstant$Feature[] $VALUES;
    public static final IntentConstant$CShotPageConstant$Feature CSHOT_RELEASE_DEFAULT = new IntentConstant$CShotPageConstant$Feature("CSHOT_RELEASE_DEFAULT", 0);
    public static final IntentConstant$CShotPageConstant$Feature CSHOT_GIF_SYNTHESIS_EDITOR = new IntentConstant$CShotPageConstant$Feature("CSHOT_GIF_SYNTHESIS_EDITOR", 1);

    private static final /* synthetic */ IntentConstant$CShotPageConstant$Feature[] $values() {
        return new IntentConstant$CShotPageConstant$Feature[]{CSHOT_RELEASE_DEFAULT, CSHOT_GIF_SYNTHESIS_EDITOR};
    }

    static {
        IntentConstant$CShotPageConstant$Feature[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private IntentConstant$CShotPageConstant$Feature(String str, int i) {
    }

    public static EnumEntries<IntentConstant$CShotPageConstant$Feature> getEntries() {
        return $ENTRIES;
    }

    public static IntentConstant$CShotPageConstant$Feature valueOf(String str) {
        return (IntentConstant$CShotPageConstant$Feature) Enum.valueOf(IntentConstant$CShotPageConstant$Feature.class, str);
    }

    public static IntentConstant$CShotPageConstant$Feature[] values() {
        return (IntentConstant$CShotPageConstant$Feature[]) $VALUES.clone();
    }
}
