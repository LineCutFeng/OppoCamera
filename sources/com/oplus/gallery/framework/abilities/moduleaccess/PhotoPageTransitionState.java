package com.oplus.gallery.framework.abilities.moduleaccess;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IModuleAccessAbility.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/framework/abilities/moduleaccess/PhotoPageTransitionState;", "", "(Ljava/lang/String;I)V", "TRANSITION_NEW", "TRANSITION_ENTERING", "TRANSITION_PRESENTED", "TRANSITION_EXITING", "TRANSITION_DESTROYED", "TRANSITION_DO_EXIT_WHEN_ENTER", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PhotoPageTransitionState extends Enum<PhotoPageTransitionState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhotoPageTransitionState[] $VALUES;
    public static final PhotoPageTransitionState TRANSITION_NEW = new PhotoPageTransitionState("TRANSITION_NEW", 0);
    public static final PhotoPageTransitionState TRANSITION_ENTERING = new PhotoPageTransitionState("TRANSITION_ENTERING", 1);
    public static final PhotoPageTransitionState TRANSITION_PRESENTED = new PhotoPageTransitionState("TRANSITION_PRESENTED", 2);
    public static final PhotoPageTransitionState TRANSITION_EXITING = new PhotoPageTransitionState("TRANSITION_EXITING", 3);
    public static final PhotoPageTransitionState TRANSITION_DESTROYED = new PhotoPageTransitionState("TRANSITION_DESTROYED", 4);
    public static final PhotoPageTransitionState TRANSITION_DO_EXIT_WHEN_ENTER = new PhotoPageTransitionState("TRANSITION_DO_EXIT_WHEN_ENTER", 5);

    private static final /* synthetic */ PhotoPageTransitionState[] $values() {
        return new PhotoPageTransitionState[]{TRANSITION_NEW, TRANSITION_ENTERING, TRANSITION_PRESENTED, TRANSITION_EXITING, TRANSITION_DESTROYED, TRANSITION_DO_EXIT_WHEN_ENTER};
    }

    static {
        PhotoPageTransitionState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PhotoPageTransitionState(String str, int i) {
    }

    public static EnumEntries<PhotoPageTransitionState> getEntries() {
        return $ENTRIES;
    }

    public static PhotoPageTransitionState valueOf(String str) {
        return (PhotoPageTransitionState) Enum.valueOf(PhotoPageTransitionState.class, str);
    }

    public static PhotoPageTransitionState[] values() {
        return (PhotoPageTransitionState[]) $VALUES.clone();
    }
}
