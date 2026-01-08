package com.oplus.gallery.photo_page.viewmodel.liftandshift;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ILnSSelectedSubsProcess.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/liftandshift/ComposeResultCode;", "", "(Ljava/lang/String;I)V", "COMPOSE_SUCCESS", "COMPOSE_FAIL", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ComposeResultCode extends Enum<ComposeResultCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ComposeResultCode[] $VALUES;
    public static final ComposeResultCode COMPOSE_SUCCESS = new ComposeResultCode("COMPOSE_SUCCESS", 0);
    public static final ComposeResultCode COMPOSE_FAIL = new ComposeResultCode("COMPOSE_FAIL", 1);

    private static final /* synthetic */ ComposeResultCode[] $values() {
        return new ComposeResultCode[]{COMPOSE_SUCCESS, COMPOSE_FAIL};
    }

    static {
        ComposeResultCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ComposeResultCode(String str, int i) {
    }

    public static EnumEntries<ComposeResultCode> getEntries() {
        return $ENTRIES;
    }

    public static ComposeResultCode valueOf(String str) {
        return (ComposeResultCode) Enum.valueOf(ComposeResultCode.class, str);
    }

    public static ComposeResultCode[] values() {
        return (ComposeResultCode[]) $VALUES.clone();
    }
}
