package com.oplus.gallery.framework.abilities.moduleaccess;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IModuleAccessAbility.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/moduleaccess/PhotoPageModuleTopics;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "PHOTO_STATE_AND_CALLBACK_FUNCTION", "PRE_PHOTO_PAGE_TRANSITION_STATE", "PHOTO_PAGE_COULD_INVALIDATE_MENU", "FIRST_FRAME_RENDERING_STATE", "PHOTO_PAGE_TRANSITION_STATE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PhotoPageModuleTopics extends Enum<PhotoPageModuleTopics> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhotoPageModuleTopics[] $VALUES;
    public static final String MODULE_NAME = "photo_pager";
    public static final PhotoPageModuleTopics PHOTO_STATE_AND_CALLBACK_FUNCTION = new PhotoPageModuleTopics("PHOTO_STATE_AND_CALLBACK_FUNCTION", 0);
    public static final PhotoPageModuleTopics PRE_PHOTO_PAGE_TRANSITION_STATE = new PhotoPageModuleTopics("PRE_PHOTO_PAGE_TRANSITION_STATE", 1);
    public static final PhotoPageModuleTopics PHOTO_PAGE_COULD_INVALIDATE_MENU = new PhotoPageModuleTopics("PHOTO_PAGE_COULD_INVALIDATE_MENU", 2);
    public static final PhotoPageModuleTopics FIRST_FRAME_RENDERING_STATE = new PhotoPageModuleTopics("FIRST_FRAME_RENDERING_STATE", 3);
    public static final PhotoPageModuleTopics PHOTO_PAGE_TRANSITION_STATE = new PhotoPageModuleTopics("PHOTO_PAGE_TRANSITION_STATE", 4);
    public static final a Companion = new a();

    /* compiled from: IModuleAccessAbility.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    private static final /* synthetic */ PhotoPageModuleTopics[] $values() {
        return new PhotoPageModuleTopics[]{PHOTO_STATE_AND_CALLBACK_FUNCTION, PRE_PHOTO_PAGE_TRANSITION_STATE, PHOTO_PAGE_COULD_INVALIDATE_MENU, FIRST_FRAME_RENDERING_STATE, PHOTO_PAGE_TRANSITION_STATE};
    }

    static {
        PhotoPageModuleTopics[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PhotoPageModuleTopics(String str, int i) {
    }

    public static EnumEntries<PhotoPageModuleTopics> getEntries() {
        return $ENTRIES;
    }

    public static PhotoPageModuleTopics valueOf(String str) {
        return (PhotoPageModuleTopics) Enum.valueOf(PhotoPageModuleTopics.class, str);
    }

    public static PhotoPageModuleTopics[] values() {
        return (PhotoPageModuleTopics[]) $VALUES.clone();
    }
}
