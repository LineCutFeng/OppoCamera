package com.oplus.gallery.basebiz.uikit.toolbar;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IToolbarElementController.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/oplus/gallery/basebiz/uikit/toolbar/IToolbarElementController$Operation", "", "Lcom/oplus/gallery/basebiz/uikit/toolbar/IToolbarElementController$Operation;", "<init>", "(Ljava/lang/String;I)V", "HIDE", "SHOW", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class IToolbarElementController$Operation extends Enum<IToolbarElementController$Operation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IToolbarElementController$Operation[] $VALUES;
    public static final IToolbarElementController$Operation HIDE = new IToolbarElementController$Operation("HIDE", 0);
    public static final IToolbarElementController$Operation SHOW = new IToolbarElementController$Operation("SHOW", 1);

    private static final /* synthetic */ IToolbarElementController$Operation[] $values() {
        return new IToolbarElementController$Operation[]{HIDE, SHOW};
    }

    static {
        IToolbarElementController$Operation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private IToolbarElementController$Operation(String str, int i) {
    }

    public static EnumEntries<IToolbarElementController$Operation> getEntries() {
        return $ENTRIES;
    }

    public static IToolbarElementController$Operation valueOf(String str) {
        return (IToolbarElementController$Operation) Enum.valueOf(IToolbarElementController$Operation.class, str);
    }

    public static IToolbarElementController$Operation[] values() {
        return (IToolbarElementController$Operation[]) $VALUES.clone();
    }
}
