package com.oplus.gallery.framework.abilities.editing.asset;

import android.net.Uri;
import com.oplus.aiunit.vision.z3a;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IAvAsset.kt */
/* loaded from: classes9.dex */
public interface IAvAsset {

    /* compiled from: IAvAsset.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/framework/abilities/editing/asset/IAvAsset$AvAssetType;", "", "(Ljava/lang/String;I)V", "VIDEO", "AUDIO", "SUBTITLE", "BITMAP", "TEXTURE", "BYTEARRAY", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class AvAssetType extends Enum<AvAssetType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AvAssetType[] $VALUES;
        public static final AvAssetType VIDEO = new AvAssetType("VIDEO", 0);
        public static final AvAssetType AUDIO = new AvAssetType("AUDIO", 1);
        public static final AvAssetType SUBTITLE = new AvAssetType("SUBTITLE", 2);
        public static final AvAssetType BITMAP = new AvAssetType("BITMAP", 3);
        public static final AvAssetType TEXTURE = new AvAssetType("TEXTURE", 4);
        public static final AvAssetType BYTEARRAY = new AvAssetType("BYTEARRAY", 5);

        private static final /* synthetic */ AvAssetType[] $values() {
            return new AvAssetType[]{VIDEO, AUDIO, SUBTITLE, BITMAP, TEXTURE, BYTEARRAY};
        }

        static {
            AvAssetType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AvAssetType(String str, int i) {
        }

        public static EnumEntries<AvAssetType> getEntries() {
            return $ENTRIES;
        }

        public static AvAssetType valueOf(String str) {
            return (AvAssetType) Enum.valueOf(AvAssetType.class, str);
        }

        public static AvAssetType[] values() {
            return (AvAssetType[]) $VALUES.clone();
        }
    }

    void a(IAvAsset iAvAsset);

    z3a b();

    Uri getSource();

    AvAssetType getType();
}
