package com.oplus.gallery.photo_page.viewmodel.liftandshift;

import com.platform.usercenter.account.ams.apis.beans.MethodConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LnSMenuState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSMenuAction;", "", "(Ljava/lang/String;I)V", "SHARE", "COPY", MethodConstant.SAVE, "STICKER", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class LnSMenuAction extends Enum<LnSMenuAction> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LnSMenuAction[] $VALUES;
    public static final LnSMenuAction SHARE = new LnSMenuAction("SHARE", 0);
    public static final LnSMenuAction COPY = new LnSMenuAction("COPY", 1);
    public static final LnSMenuAction SAVE = new LnSMenuAction(MethodConstant.SAVE, 2);
    public static final LnSMenuAction STICKER = new LnSMenuAction("STICKER", 3);

    private static final /* synthetic */ LnSMenuAction[] $values() {
        return new LnSMenuAction[]{SHARE, COPY, SAVE, STICKER};
    }

    static {
        LnSMenuAction[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LnSMenuAction(String str, int i) {
    }

    public static EnumEntries<LnSMenuAction> getEntries() {
        return $ENTRIES;
    }

    public static LnSMenuAction valueOf(String str) {
        return (LnSMenuAction) Enum.valueOf(LnSMenuAction.class, str);
    }

    public static LnSMenuAction[] values() {
        return (LnSMenuAction[]) $VALUES.clone();
    }
}
