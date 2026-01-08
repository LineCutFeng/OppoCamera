package com.oplus.gallery.business_lib.cloudsync;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CloudUpgradeDialogFromType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/business_lib/cloudsync/CloudUpgradeDialogFromType;", "", TypedValues.TransitionType.S_FROM, "", "showTips", "", "isRecommend", "(Ljava/lang/String;ILjava/lang/String;ZZ)V", "getFrom", "()Ljava/lang/String;", "()Z", "getShowTips", "FROM_BAR", "FROM_PUSH", "FROM_DIALOG", "FROM_SETUP", "FROM_TEST", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CloudUpgradeDialogFromType extends Enum<CloudUpgradeDialogFromType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CloudUpgradeDialogFromType[] $VALUES;
    private final String from;
    private final boolean isRecommend;
    private final boolean showTips;
    public static final CloudUpgradeDialogFromType FROM_BAR = new CloudUpgradeDialogFromType("FROM_BAR", 0, "bar", true, false);
    public static final CloudUpgradeDialogFromType FROM_PUSH = new CloudUpgradeDialogFromType("FROM_PUSH", 1, "push", true, false);
    public static final CloudUpgradeDialogFromType FROM_DIALOG = new CloudUpgradeDialogFromType("FROM_DIALOG", 2, "dialog", true, true);
    public static final CloudUpgradeDialogFromType FROM_SETUP = new CloudUpgradeDialogFromType("FROM_SETUP", 3, "setup", false, false);
    public static final CloudUpgradeDialogFromType FROM_TEST = new CloudUpgradeDialogFromType("FROM_TEST", 4, "", false, false);

    private static final /* synthetic */ CloudUpgradeDialogFromType[] $values() {
        return new CloudUpgradeDialogFromType[]{FROM_BAR, FROM_PUSH, FROM_DIALOG, FROM_SETUP, FROM_TEST};
    }

    static {
        CloudUpgradeDialogFromType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CloudUpgradeDialogFromType(String str, int i, String str2, boolean z, boolean z2) {
        this.from = str2;
        this.showTips = z;
        this.isRecommend = z2;
    }

    public static EnumEntries<CloudUpgradeDialogFromType> getEntries() {
        return $ENTRIES;
    }

    public static CloudUpgradeDialogFromType valueOf(String str) {
        return (CloudUpgradeDialogFromType) Enum.valueOf(CloudUpgradeDialogFromType.class, str);
    }

    public static CloudUpgradeDialogFromType[] values() {
        return (CloudUpgradeDialogFromType[]) $VALUES.clone();
    }

    public final String getFrom() {
        return this.from;
    }

    public final boolean getShowTips() {
        return this.showTips;
    }

    public final boolean isRecommend() {
        return this.isRecommend;
    }
}
