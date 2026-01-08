package com.oplus.gallery.framework.abilities.moduleaccess;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IModuleAccessAbility.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/moduleaccess/PhotoPageModuleOperations;", "", "(Ljava/lang/String;I)V", "GO_TO_AIGC", "GET_CURRENT_SHOW_PHOTOURI", "GET_PHOTO_SHOW_STATE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PhotoPageModuleOperations extends Enum<PhotoPageModuleOperations> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhotoPageModuleOperations[] $VALUES;
    public static final PhotoPageModuleOperations GO_TO_AIGC = new PhotoPageModuleOperations("GO_TO_AIGC", 0);
    public static final PhotoPageModuleOperations GET_CURRENT_SHOW_PHOTOURI = new PhotoPageModuleOperations("GET_CURRENT_SHOW_PHOTOURI", 1);
    public static final PhotoPageModuleOperations GET_PHOTO_SHOW_STATE = new PhotoPageModuleOperations("GET_PHOTO_SHOW_STATE", 2);

    private static final /* synthetic */ PhotoPageModuleOperations[] $values() {
        return new PhotoPageModuleOperations[]{GO_TO_AIGC, GET_CURRENT_SHOW_PHOTOURI, GET_PHOTO_SHOW_STATE};
    }

    static {
        PhotoPageModuleOperations[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PhotoPageModuleOperations(String str, int i) {
    }

    public static EnumEntries<PhotoPageModuleOperations> getEntries() {
        return $ENTRIES;
    }

    public static PhotoPageModuleOperations valueOf(String str) {
        return (PhotoPageModuleOperations) Enum.valueOf(PhotoPageModuleOperations.class, str);
    }

    public static PhotoPageModuleOperations[] values() {
        return (PhotoPageModuleOperations[]) $VALUES.clone();
    }
}
