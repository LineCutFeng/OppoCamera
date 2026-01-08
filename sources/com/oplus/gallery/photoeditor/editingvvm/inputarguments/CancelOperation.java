package com.oplus.gallery.photoeditor.editingvvm.inputarguments;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: InputArgumentsVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/inputarguments/CancelOperation;", "", "(Ljava/lang/String;I)V", LanUtils.US.CANCEL, "FINISH", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CancelOperation extends Enum<CancelOperation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CancelOperation[] $VALUES;
    public static final CancelOperation CANCEL = new CancelOperation(LanUtils.US.CANCEL, 0);
    public static final CancelOperation FINISH = new CancelOperation("FINISH", 1);

    private static final /* synthetic */ CancelOperation[] $values() {
        return new CancelOperation[]{CANCEL, FINISH};
    }

    static {
        CancelOperation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CancelOperation(String str, int i) {
    }

    public static EnumEntries<CancelOperation> getEntries() {
        return $ENTRIES;
    }

    public static CancelOperation valueOf(String str) {
        return (CancelOperation) Enum.valueOf(CancelOperation.class, str);
    }

    public static CancelOperation[] values() {
        return (CancelOperation[]) $VALUES.clone();
    }
}
