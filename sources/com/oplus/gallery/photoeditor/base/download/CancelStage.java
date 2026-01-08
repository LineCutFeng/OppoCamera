package com.oplus.gallery.photoeditor.base.download;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: BaseModelUpdater.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/base/download/CancelStage;", "", "(Ljava/lang/String;I)V", "NOT_DOWNLOAD", LanUtils.US.DOWNLOADING, "UPDATING", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CancelStage extends Enum<CancelStage> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CancelStage[] $VALUES;
    public static final CancelStage NOT_DOWNLOAD = new CancelStage("NOT_DOWNLOAD", 0);
    public static final CancelStage DOWNLOADING = new CancelStage(LanUtils.US.DOWNLOADING, 1);
    public static final CancelStage UPDATING = new CancelStage("UPDATING", 2);

    private static final /* synthetic */ CancelStage[] $values() {
        return new CancelStage[]{NOT_DOWNLOAD, DOWNLOADING, UPDATING};
    }

    static {
        CancelStage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CancelStage(String str, int i) {
    }

    public static EnumEntries<CancelStage> getEntries() {
        return $ENTRIES;
    }

    public static CancelStage valueOf(String str) {
        return (CancelStage) Enum.valueOf(CancelStage.class, str);
    }

    public static CancelStage[] values() {
        return (CancelStage[]) $VALUES.clone();
    }
}
