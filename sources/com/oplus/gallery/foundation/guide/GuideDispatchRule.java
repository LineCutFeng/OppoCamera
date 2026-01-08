package com.oplus.gallery.foundation.guide;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: GuideEventDispatcher.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/foundation/guide/GuideDispatchRule;", "", "(Ljava/lang/String;I)V", "HandleAllEvents", "HandleSingleEvent", "libtaskscheduling_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class GuideDispatchRule extends Enum<GuideDispatchRule> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GuideDispatchRule[] $VALUES;
    public static final GuideDispatchRule HandleAllEvents = new GuideDispatchRule("HandleAllEvents", 0);
    public static final GuideDispatchRule HandleSingleEvent = new GuideDispatchRule("HandleSingleEvent", 1);

    private static final /* synthetic */ GuideDispatchRule[] $values() {
        return new GuideDispatchRule[]{HandleAllEvents, HandleSingleEvent};
    }

    static {
        GuideDispatchRule[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private GuideDispatchRule(String str, int i) {
    }

    public static EnumEntries<GuideDispatchRule> getEntries() {
        return $ENTRIES;
    }

    public static GuideDispatchRule valueOf(String str) {
        return (GuideDispatchRule) Enum.valueOf(GuideDispatchRule.class, str);
    }

    public static GuideDispatchRule[] values() {
        return (GuideDispatchRule[]) $VALUES.clone();
    }
}
