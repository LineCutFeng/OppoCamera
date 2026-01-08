package com.oplus.gallery.photo_page.viewmodel.cloudsync;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PhotoOnlinePlayerViewModel.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/cloudsync/PlayerStateOnNetwork;", "", "(Ljava/lang/String;I)V", "PAUSED_ON_MOBILE", "PLAYING_ON_MOBILE", "PLAYING_ON_WIFI", "KEEP_PLAYING", "KEEP_PAUSED", "PAUSED_ON_NO_NETWORK", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PlayerStateOnNetwork extends Enum<PlayerStateOnNetwork> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayerStateOnNetwork[] $VALUES;
    public static final PlayerStateOnNetwork PAUSED_ON_MOBILE = new PlayerStateOnNetwork("PAUSED_ON_MOBILE", 0);
    public static final PlayerStateOnNetwork PLAYING_ON_MOBILE = new PlayerStateOnNetwork("PLAYING_ON_MOBILE", 1);
    public static final PlayerStateOnNetwork PLAYING_ON_WIFI = new PlayerStateOnNetwork("PLAYING_ON_WIFI", 2);
    public static final PlayerStateOnNetwork KEEP_PLAYING = new PlayerStateOnNetwork("KEEP_PLAYING", 3);
    public static final PlayerStateOnNetwork KEEP_PAUSED = new PlayerStateOnNetwork("KEEP_PAUSED", 4);
    public static final PlayerStateOnNetwork PAUSED_ON_NO_NETWORK = new PlayerStateOnNetwork("PAUSED_ON_NO_NETWORK", 5);

    private static final /* synthetic */ PlayerStateOnNetwork[] $values() {
        return new PlayerStateOnNetwork[]{PAUSED_ON_MOBILE, PLAYING_ON_MOBILE, PLAYING_ON_WIFI, KEEP_PLAYING, KEEP_PAUSED, PAUSED_ON_NO_NETWORK};
    }

    static {
        PlayerStateOnNetwork[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PlayerStateOnNetwork(String str, int i) {
    }

    public static EnumEntries<PlayerStateOnNetwork> getEntries() {
        return $ENTRIES;
    }

    public static PlayerStateOnNetwork valueOf(String str) {
        return (PlayerStateOnNetwork) Enum.valueOf(PlayerStateOnNetwork.class, str);
    }

    public static PlayerStateOnNetwork[] values() {
        return (PlayerStateOnNetwork[]) $VALUES.clone();
    }
}
