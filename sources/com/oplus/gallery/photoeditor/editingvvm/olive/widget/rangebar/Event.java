package com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar;

import com.oplus.aiunit.vision.t9a;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: RangeBarStateMachine.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/rangebar/Event;", "", "Lcom/oplus/aiunit/vision/t9a;", "<init>", "(Ljava/lang/String;I)V", "CLOSE", "TO_NORMAL", "TO_LOADING", "LOAD_SUCCESS", "ANIM_TO_NORMAL", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class Event extends Enum<Event> implements t9a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Event[] $VALUES;
    public static final Event CLOSE = new Event("CLOSE", 0);
    public static final Event TO_NORMAL = new Event("TO_NORMAL", 1);
    public static final Event TO_LOADING = new Event("TO_LOADING", 2);
    public static final Event LOAD_SUCCESS = new Event("LOAD_SUCCESS", 3);
    public static final Event ANIM_TO_NORMAL = new Event("ANIM_TO_NORMAL", 4);

    private static final /* synthetic */ Event[] $values() {
        return new Event[]{CLOSE, TO_NORMAL, TO_LOADING, LOAD_SUCCESS, ANIM_TO_NORMAL};
    }

    static {
        Event[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Event(String str, int i) {
    }

    public static EnumEntries<Event> getEntries() {
        return $ENTRIES;
    }

    public static Event valueOf(String str) {
        return (Event) Enum.valueOf(Event.class, str);
    }

    public static Event[] values() {
        return (Event[]) $VALUES.clone();
    }
}
