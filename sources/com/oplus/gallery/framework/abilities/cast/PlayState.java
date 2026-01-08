package com.oplus.gallery.framework.abilities.cast;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CastPlayer.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/cast/PlayState;", "", "(Ljava/lang/String;I)V", "STOPPED", "PAUSED", "PLAYING", "COMPLETED", "PREPARED", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PlayState extends Enum<PlayState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayState[] $VALUES;
    public static final PlayState STOPPED = new PlayState("STOPPED", 0);
    public static final PlayState PAUSED = new PlayState("PAUSED", 1);
    public static final PlayState PLAYING = new PlayState("PLAYING", 2);
    public static final PlayState COMPLETED = new PlayState("COMPLETED", 3);
    public static final PlayState PREPARED = new PlayState("PREPARED", 4);

    private static final /* synthetic */ PlayState[] $values() {
        return new PlayState[]{STOPPED, PAUSED, PLAYING, COMPLETED, PREPARED};
    }

    static {
        PlayState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PlayState(String str, int i) {
    }

    public static EnumEntries<PlayState> getEntries() {
        return $ENTRIES;
    }

    public static PlayState valueOf(String str) {
        return (PlayState) Enum.valueOf(PlayState.class, str);
    }

    public static PlayState[] values() {
        return (PlayState[]) $VALUES.clone();
    }
}
