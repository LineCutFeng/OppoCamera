package com.oplus.gallery.photoeditor.editingvvm.operating.stack;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingStack.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/stack/CommandFormat;", "", "(Ljava/lang/String;I)V", "JSON", "PROTOBUF", "XML", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CommandFormat extends Enum<CommandFormat> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CommandFormat[] $VALUES;
    public static final CommandFormat JSON = new CommandFormat("JSON", 0);
    public static final CommandFormat PROTOBUF = new CommandFormat("PROTOBUF", 1);
    public static final CommandFormat XML = new CommandFormat("XML", 2);

    private static final /* synthetic */ CommandFormat[] $values() {
        return new CommandFormat[]{JSON, PROTOBUF, XML};
    }

    static {
        CommandFormat[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CommandFormat(String str, int i) {
    }

    public static EnumEntries<CommandFormat> getEntries() {
        return $ENTRIES;
    }

    public static CommandFormat valueOf(String str) {
        return (CommandFormat) Enum.valueOf(CommandFormat.class, str);
    }

    public static CommandFormat[] values() {
        return (CommandFormat[]) $VALUES.clone();
    }
}
