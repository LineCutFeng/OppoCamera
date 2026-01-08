package com.oplus.gallery.framework.abilities.groupphoto.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IGroupPhotoEngine.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/groupphoto/engine/GroupPhotoStatus;", "", "(Ljava/lang/String;I)V", "STARTED", "PROCESSING", "FAILED", "CANCELED", "COMPLETED", "groupphotoability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class GroupPhotoStatus extends Enum<GroupPhotoStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GroupPhotoStatus[] $VALUES;
    public static final GroupPhotoStatus STARTED = new GroupPhotoStatus("STARTED", 0);
    public static final GroupPhotoStatus PROCESSING = new GroupPhotoStatus("PROCESSING", 1);
    public static final GroupPhotoStatus FAILED = new GroupPhotoStatus("FAILED", 2);
    public static final GroupPhotoStatus CANCELED = new GroupPhotoStatus("CANCELED", 3);
    public static final GroupPhotoStatus COMPLETED = new GroupPhotoStatus("COMPLETED", 4);

    private static final /* synthetic */ GroupPhotoStatus[] $values() {
        return new GroupPhotoStatus[]{STARTED, PROCESSING, FAILED, CANCELED, COMPLETED};
    }

    static {
        GroupPhotoStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private GroupPhotoStatus(String str, int i) {
    }

    public static EnumEntries<GroupPhotoStatus> getEntries() {
        return $ENTRIES;
    }

    public static GroupPhotoStatus valueOf(String str) {
        return (GroupPhotoStatus) Enum.valueOf(GroupPhotoStatus.class, str);
    }

    public static GroupPhotoStatus[] values() {
        return (GroupPhotoStatus[]) $VALUES.clone();
    }
}
