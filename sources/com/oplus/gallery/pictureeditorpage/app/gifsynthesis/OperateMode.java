package com.oplus.gallery.pictureeditorpage.app.gifsynthesis;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IGifSynthesisPreviewOperator.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/OperateMode;", "", "(Ljava/lang/String;I)V", "EDIT", "APPLY", LanUtils.US.CANCEL, "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OperateMode extends Enum<OperateMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperateMode[] $VALUES;
    public static final OperateMode EDIT = new OperateMode("EDIT", 0);
    public static final OperateMode APPLY = new OperateMode("APPLY", 1);
    public static final OperateMode CANCEL = new OperateMode(LanUtils.US.CANCEL, 2);

    private static final /* synthetic */ OperateMode[] $values() {
        return new OperateMode[]{EDIT, APPLY, CANCEL};
    }

    static {
        OperateMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OperateMode(String str, int i) {
    }

    public static EnumEntries<OperateMode> getEntries() {
        return $ENTRIES;
    }

    public static OperateMode valueOf(String str) {
        return (OperateMode) Enum.valueOf(OperateMode.class, str);
    }

    public static OperateMode[] values() {
        return (OperateMode[]) $VALUES.clone();
    }
}
