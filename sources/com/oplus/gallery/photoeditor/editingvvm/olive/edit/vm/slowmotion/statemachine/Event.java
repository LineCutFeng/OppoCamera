package com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.slowmotion.statemachine;

import com.oplus.aiunit.vision.t9a;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Event.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/slowmotion/statemachine/Event;", "", "Lcom/oplus/aiunit/vision/t9a;", "<init>", "(Ljava/lang/String;I)V", "BEGIN_PROCESS", "MARKED_SUCCESS", "MARKED_ERROR", "USER_CANCEL", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class Event extends Enum<Event> implements t9a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Event[] $VALUES;
    public static final Event BEGIN_PROCESS = new Event("BEGIN_PROCESS", 0);
    public static final Event MARKED_SUCCESS = new Event("MARKED_SUCCESS", 1);
    public static final Event MARKED_ERROR = new Event("MARKED_ERROR", 2);
    public static final Event USER_CANCEL = new Event("USER_CANCEL", 3);

    private static final /* synthetic */ Event[] $values() {
        return new Event[]{BEGIN_PROCESS, MARKED_SUCCESS, MARKED_ERROR, USER_CANCEL};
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
