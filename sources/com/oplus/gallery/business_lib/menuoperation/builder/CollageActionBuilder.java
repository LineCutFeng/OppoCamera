package com.oplus.gallery.business_lib.menuoperation.builder;

import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.os;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageActionBuilder.kt */
@SourceDebugExtension({"SMAP\nCollageActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/CollageActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageActionBuilder extends os {
    public WeakReference<BaseFragment> e;
    public String f;
    public List<fue> d = CollectionsKt.emptyList();
    public CollageType g = CollageType.IMAGE;

    /* compiled from: CollageActionBuilder.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/business_lib/menuoperation/builder/CollageActionBuilder$CollageType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "LIVE_PHOTO", "IMAGE", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class CollageType extends Enum<CollageType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CollageType[] $VALUES;
        private final String type;
        public static final CollageType LIVE_PHOTO = new CollageType("LIVE_PHOTO", 0, "collage_type_live_photo");
        public static final CollageType IMAGE = new CollageType("IMAGE", 1, "collage_type_image");

        private static final /* synthetic */ CollageType[] $values() {
            return new CollageType[]{LIVE_PHOTO, IMAGE};
        }

        static {
            CollageType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private CollageType(String str, int i, String str2) {
            this.type = str2;
        }

        public static EnumEntries<CollageType> getEntries() {
            return $ENTRIES;
        }

        public static CollageType valueOf(String str) {
            return (CollageType) Enum.valueOf(CollageType.class, str);
        }

        public static CollageType[] values() {
            return (CollageType[]) $VALUES.clone();
        }

        public final String getType() {
            return this.type;
        }
    }

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("path_list", this.d);
        hashMap.put("fragment_ref", this.e);
        hashMap.put("current_page", this.f);
        hashMap.put("collage_type", this.g.getType());
        return hashMap;
    }
}
