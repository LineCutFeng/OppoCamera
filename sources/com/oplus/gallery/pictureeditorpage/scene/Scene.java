package com.oplus.gallery.pictureeditorpage.scene;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IPhotoEditScene.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/scene/Scene;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "include", "", "targetSceneValue", "NONE", "WATER_MASK", "HDR_IMAGE", "PORTRAIT_BLUR_HDR", "OLIVE_IMAGE", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Scene extends Enum<Scene> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Scene[] $VALUES;
    private final int value;
    public static final Scene NONE = new Scene("NONE", 0, 0);
    public static final Scene WATER_MASK = new Scene("WATER_MASK", 1, 1);
    public static final Scene HDR_IMAGE = new Scene("HDR_IMAGE", 2, 2);
    public static final Scene PORTRAIT_BLUR_HDR = new Scene("PORTRAIT_BLUR_HDR", 3, 4);
    public static final Scene OLIVE_IMAGE = new Scene("OLIVE_IMAGE", 4, 8);

    private static final /* synthetic */ Scene[] $values() {
        return new Scene[]{NONE, WATER_MASK, HDR_IMAGE, PORTRAIT_BLUR_HDR, OLIVE_IMAGE};
    }

    static {
        Scene[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Scene(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<Scene> getEntries() {
        return $ENTRIES;
    }

    public static Scene valueOf(String str) {
        return (Scene) Enum.valueOf(Scene.class, str);
    }

    public static Scene[] values() {
        return (Scene[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    public final boolean include(int i) {
        int i2 = this.value;
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }
}
