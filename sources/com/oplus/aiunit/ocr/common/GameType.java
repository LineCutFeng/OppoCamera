package com.oplus.aiunit.ocr.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: GameType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes7.dex */
public final class GameType extends Enum<GameType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GameType[] $VALUES;
    private final String alias;
    public static final GameType WZ = new GameType("WZ", 0, "wz");
    public static final GameType CJ = new GameType("CJ", 1, "cj");

    private static final /* synthetic */ GameType[] $values() {
        return new GameType[]{WZ, CJ};
    }

    static {
        GameType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private GameType(String str, int i, String str2) {
        this.alias = str2;
    }

    public static EnumEntries<GameType> getEntries() {
        return $ENTRIES;
    }

    public static GameType valueOf(String str) {
        return (GameType) Enum.valueOf(GameType.class, str);
    }

    public static GameType[] values() {
        return (GameType[]) $VALUES.clone();
    }

    public final String getAlias() {
        return this.alias;
    }
}
