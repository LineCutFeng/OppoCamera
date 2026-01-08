package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import com.oplus.tblplayer.misc.MediaInfo;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SyncType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncType;", "", "(Ljava/lang/String;I)V", MediaInfo.RENDERER_TYPE_METADATA, "UPLOAD", LanUtils.US.DOWNLOAD, "DOWNLOAD_ORIGIN", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class SyncType extends Enum<SyncType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SyncType[] $VALUES;
    public static final SyncType METADATA = new SyncType(MediaInfo.RENDERER_TYPE_METADATA, 0);
    public static final SyncType UPLOAD = new SyncType("UPLOAD", 1);
    public static final SyncType DOWNLOAD = new SyncType(LanUtils.US.DOWNLOAD, 2);
    public static final SyncType DOWNLOAD_ORIGIN = new SyncType("DOWNLOAD_ORIGIN", 3);

    private static final /* synthetic */ SyncType[] $values() {
        return new SyncType[]{METADATA, UPLOAD, DOWNLOAD, DOWNLOAD_ORIGIN};
    }

    static {
        SyncType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SyncType(String str, int i) {
    }

    public static EnumEntries<SyncType> getEntries() {
        return $ENTRIES;
    }

    public static SyncType valueOf(String str) {
        return (SyncType) Enum.valueOf(SyncType.class, str);
    }

    public static SyncType[] values() {
        return (SyncType[]) $VALUES.clone();
    }
}
