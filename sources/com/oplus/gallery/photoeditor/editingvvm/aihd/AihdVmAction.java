package com.oplus.gallery.photoeditor.editingvvm.aihd;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AihdStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aihd/AihdVmAction;", "", "(Ljava/lang/String;I)V", "EXECUTE", LanUtils.US.CANCEL, "RESET", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AihdVmAction extends Enum<AihdVmAction> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AihdVmAction[] $VALUES;
    public static final AihdVmAction EXECUTE = new AihdVmAction("EXECUTE", 0);
    public static final AihdVmAction CANCEL = new AihdVmAction(LanUtils.US.CANCEL, 1);
    public static final AihdVmAction RESET = new AihdVmAction("RESET", 2);

    private static final /* synthetic */ AihdVmAction[] $values() {
        return new AihdVmAction[]{EXECUTE, CANCEL, RESET};
    }

    static {
        AihdVmAction[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AihdVmAction(String str, int i) {
    }

    public static EnumEntries<AihdVmAction> getEntries() {
        return $ENTRIES;
    }

    public static AihdVmAction valueOf(String str) {
        return (AihdVmAction) Enum.valueOf(AihdVmAction.class, str);
    }

    public static AihdVmAction[] values() {
        return (AihdVmAction[]) $VALUES.clone();
    }
}
