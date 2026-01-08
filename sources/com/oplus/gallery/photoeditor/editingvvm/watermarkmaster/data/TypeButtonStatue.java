package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkTypeItemViewData.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/data/TypeButtonStatue;", "", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "SELECTED", "UNSELECTED", "DISABLED", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TypeButtonStatue extends Enum<TypeButtonStatue> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TypeButtonStatue[] $VALUES;
    private final int value;
    public static final TypeButtonStatue SELECTED = new TypeButtonStatue("SELECTED", 0, 1);
    public static final TypeButtonStatue UNSELECTED = new TypeButtonStatue("UNSELECTED", 1, 2);
    public static final TypeButtonStatue DISABLED = new TypeButtonStatue("DISABLED", 2, 3);
    public static final a Companion = new a();

    /* compiled from: WatermarkTypeItemViewData.kt */
    @SourceDebugExtension({"SMAP\nWatermarkTypeItemViewData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkTypeItemViewData.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/data/TypeButtonStatue$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n288#2,2:59\n*S KotlinDebug\n*F\n+ 1 WatermarkTypeItemViewData.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/data/TypeButtonStatue$Companion\n*L\n55#1:59,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a {
    }

    private static final /* synthetic */ TypeButtonStatue[] $values() {
        return new TypeButtonStatue[]{SELECTED, UNSELECTED, DISABLED};
    }

    static {
        TypeButtonStatue[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TypeButtonStatue(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<TypeButtonStatue> getEntries() {
        return $ENTRIES;
    }

    public static TypeButtonStatue valueOf(String str) {
        return (TypeButtonStatue) Enum.valueOf(TypeButtonStatue.class, str);
    }

    public static TypeButtonStatue[] values() {
        return (TypeButtonStatue[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
