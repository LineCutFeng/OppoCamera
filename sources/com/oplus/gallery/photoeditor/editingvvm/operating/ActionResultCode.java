package com.oplus.gallery.photoeditor.editingvvm.operating;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/ActionResultCode;", "", "(Ljava/lang/String;I)V", LanUtils.US.CANCEL, "DONE_CANCEL", "CONTINUE", "DONE_CONTINUE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ActionResultCode extends Enum<ActionResultCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ActionResultCode[] $VALUES;
    public static final ActionResultCode CANCEL = new ActionResultCode(LanUtils.US.CANCEL, 0);
    public static final ActionResultCode DONE_CANCEL = new ActionResultCode("DONE_CANCEL", 1);
    public static final ActionResultCode CONTINUE = new ActionResultCode("CONTINUE", 2);
    public static final ActionResultCode DONE_CONTINUE = new ActionResultCode("DONE_CONTINUE", 3);

    private static final /* synthetic */ ActionResultCode[] $values() {
        return new ActionResultCode[]{CANCEL, DONE_CANCEL, CONTINUE, DONE_CONTINUE};
    }

    static {
        ActionResultCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ActionResultCode(String str, int i) {
    }

    public static EnumEntries<ActionResultCode> getEntries() {
        return $ENTRIES;
    }

    public static ActionResultCode valueOf(String str) {
        return (ActionResultCode) Enum.valueOf(ActionResultCode.class, str);
    }

    public static ActionResultCode[] values() {
        return (ActionResultCode[]) $VALUES.clone();
    }
}
