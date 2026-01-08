package com.oplus.gallery.framework.abilities.editing.asset;

import com.oplus.aiunit.vision.bic;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: MetadataType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/framework/abilities/editing/asset/MetadataType;", "", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "EXIF", "EXTENDED", "DATABASE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MetadataType extends Enum<MetadataType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MetadataType[] $VALUES;
    private final int value;
    public static final MetadataType EXIF = new MetadataType("EXIF", 0, 0);
    public static final MetadataType EXTENDED = new MetadataType("EXTENDED", 1, 1);
    public static final MetadataType DATABASE = new MetadataType("DATABASE", 2, 2);
    public static final a Companion = new a();

    /* compiled from: MetadataType.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static MetadataType a(int i) {
            MetadataType metadataType = (MetadataType) CollectionsKt.getOrNull(MetadataType.getEntries(), i);
            if (metadataType != null) {
                return metadataType;
            }
            throw new IllegalArgumentException(bic.a("Invalid value: ", i));
        }
    }

    private static final /* synthetic */ MetadataType[] $values() {
        return new MetadataType[]{EXIF, EXTENDED, DATABASE};
    }

    static {
        MetadataType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MetadataType(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<MetadataType> getEntries() {
        return $ENTRIES;
    }

    public static MetadataType valueOf(String str) {
        return (MetadataType) Enum.valueOf(MetadataType.class, str);
    }

    public static MetadataType[] values() {
        return (MetadataType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
