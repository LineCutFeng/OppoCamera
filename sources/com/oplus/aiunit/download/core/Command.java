package com.oplus.aiunit.download.core;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/download/core/Command;", "", "(Ljava/lang/String;I)V", LanUtils.US.DOWNLOAD, "UPDATE", "QUERY", LanUtils.US.CANCEL, "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Command extends Enum<Command> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Command[] $VALUES;
    public static final Command DOWNLOAD = new Command(LanUtils.US.DOWNLOAD, 0);
    public static final Command UPDATE = new Command("UPDATE", 1);
    public static final Command QUERY = new Command("QUERY", 2);
    public static final Command CANCEL = new Command(LanUtils.US.CANCEL, 3);

    private static final /* synthetic */ Command[] $values() {
        return new Command[]{DOWNLOAD, UPDATE, QUERY, CANCEL};
    }

    static {
        Command[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Command(String str, int i) {
    }

    public static EnumEntries<Command> getEntries() {
        return $ENTRIES;
    }

    public static Command valueOf(String str) {
        return (Command) Enum.valueOf(Command.class, str);
    }

    public static Command[] values() {
        return (Command[]) $VALUES.clone();
    }
}
