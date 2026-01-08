package com.oplus.gallery.collagepage.viewmodel.menu;

import com.oplus.gallery.collagepage.R$id;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CollageFloatMenuItem.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/collagepage/viewmodel/menu/CollageFloatMenuType;", "", "id", "", "(Ljava/lang/String;II)V", "getId", "()I", "POP_OUT", "REPLACE_PICTURE", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CollageFloatMenuType extends Enum<CollageFloatMenuType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CollageFloatMenuType[] $VALUES;
    public static final CollageFloatMenuType POP_OUT = new CollageFloatMenuType("POP_OUT", 0, R$id.collage_float_action_pop_out);
    public static final CollageFloatMenuType REPLACE_PICTURE = new CollageFloatMenuType("REPLACE_PICTURE", 1, R$id.collage_float_action_replace_pic);
    private final int id;

    private static final /* synthetic */ CollageFloatMenuType[] $values() {
        return new CollageFloatMenuType[]{POP_OUT, REPLACE_PICTURE};
    }

    static {
        CollageFloatMenuType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CollageFloatMenuType(String str, int i, int i2) {
        this.id = i2;
    }

    public static EnumEntries<CollageFloatMenuType> getEntries() {
        return $ENTRIES;
    }

    public static CollageFloatMenuType valueOf(String str) {
        return (CollageFloatMenuType) Enum.valueOf(CollageFloatMenuType.class, str);
    }

    public static CollageFloatMenuType[] values() {
        return (CollageFloatMenuType[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }
}
