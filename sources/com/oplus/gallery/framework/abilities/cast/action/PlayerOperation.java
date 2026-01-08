package com.oplus.gallery.framework.abilities.cast.action;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PlayerOperationAction.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/cast/action/PlayerOperation;", "", "(Ljava/lang/String;I)V", LanUtils.US.PAUSE, "PLAY", "SEEK_FROM", "SEEK_TO", "STOP", "VOLUME_UP", "VOLUME_DOWN", "SET_START_POSITION", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PlayerOperation extends Enum<PlayerOperation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayerOperation[] $VALUES;
    public static final PlayerOperation PAUSE = new PlayerOperation(LanUtils.US.PAUSE, 0);
    public static final PlayerOperation PLAY = new PlayerOperation("PLAY", 1);
    public static final PlayerOperation SEEK_FROM = new PlayerOperation("SEEK_FROM", 2);
    public static final PlayerOperation SEEK_TO = new PlayerOperation("SEEK_TO", 3);
    public static final PlayerOperation STOP = new PlayerOperation("STOP", 4);
    public static final PlayerOperation VOLUME_UP = new PlayerOperation("VOLUME_UP", 5);
    public static final PlayerOperation VOLUME_DOWN = new PlayerOperation("VOLUME_DOWN", 6);
    public static final PlayerOperation SET_START_POSITION = new PlayerOperation("SET_START_POSITION", 7);

    private static final /* synthetic */ PlayerOperation[] $values() {
        return new PlayerOperation[]{PAUSE, PLAY, SEEK_FROM, SEEK_TO, STOP, VOLUME_UP, VOLUME_DOWN, SET_START_POSITION};
    }

    static {
        PlayerOperation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PlayerOperation(String str, int i) {
    }

    public static EnumEntries<PlayerOperation> getEntries() {
        return $ENTRIES;
    }

    public static PlayerOperation valueOf(String str) {
        return (PlayerOperation) Enum.valueOf(PlayerOperation.class, str);
    }

    public static PlayerOperation[] values() {
        return (PlayerOperation[]) $VALUES.clone();
    }
}
