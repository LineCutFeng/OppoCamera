package com.oplus.gallery.cobox.workflow;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ExportReply.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cobox/workflow/ExportResultStatus;", "", "(Ljava/lang/String;I)V", "SUCCESS", "FAIL", LanUtils.US.CANCEL, "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExportResultStatus extends Enum<ExportResultStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportResultStatus[] $VALUES;
    public static final ExportResultStatus SUCCESS = new ExportResultStatus("SUCCESS", 0);
    public static final ExportResultStatus FAIL = new ExportResultStatus("FAIL", 1);
    public static final ExportResultStatus CANCEL = new ExportResultStatus(LanUtils.US.CANCEL, 2);

    private static final /* synthetic */ ExportResultStatus[] $values() {
        return new ExportResultStatus[]{SUCCESS, FAIL, CANCEL};
    }

    static {
        ExportResultStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExportResultStatus(String str, int i) {
    }

    public static EnumEntries<ExportResultStatus> getEntries() {
        return $ENTRIES;
    }

    public static ExportResultStatus valueOf(String str) {
        return (ExportResultStatus) Enum.valueOf(ExportResultStatus.class, str);
    }

    public static ExportResultStatus[] values() {
        return (ExportResultStatus[]) $VALUES.clone();
    }
}
