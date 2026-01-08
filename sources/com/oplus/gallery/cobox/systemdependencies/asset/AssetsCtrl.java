package com.oplus.gallery.cobox.systemdependencies.asset;

import com.oplus.aiunit.vision.g81;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AssetManagerCtrl.kt */
/* loaded from: classes8.dex */
public interface AssetsCtrl extends b {

    /* compiled from: AssetManagerCtrl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/asset/AssetsCtrl$LinkAssetType;", "", "(Ljava/lang/String;I)V", "Source", "Overlay", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class LinkAssetType extends Enum<LinkAssetType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LinkAssetType[] $VALUES;
        public static final LinkAssetType Source = new LinkAssetType("Source", 0);
        public static final LinkAssetType Overlay = new LinkAssetType("Overlay", 1);

        private static final /* synthetic */ LinkAssetType[] $values() {
            return new LinkAssetType[]{Source, Overlay};
        }

        static {
            LinkAssetType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private LinkAssetType(String str, int i) {
            super(str, i);
        }

        public static EnumEntries<LinkAssetType> getEntries() {
            return $ENTRIES;
        }

        public static LinkAssetType valueOf(String str) {
            return (LinkAssetType) Enum.valueOf(LinkAssetType.class, str);
        }

        public static LinkAssetType[] values() {
            return (LinkAssetType[]) $VALUES.clone();
        }
    }

    /* compiled from: AssetManagerCtrl.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    g81.a c(int i, LinkAssetType linkAssetType);
}
