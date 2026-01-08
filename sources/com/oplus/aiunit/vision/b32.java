package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import com.oplus.aiunit.vision.z3a;
import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BitmapAvAssetMetadata.kt */
@SourceDebugExtension({"SMAP\nBitmapAvAssetMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapAvAssetMetadata.kt\ncom/oplus/gallery/framework/editingability/codec/metadata/BitmapAvAssetMetadata\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1#2:130\n1855#3:131\n1855#3,2:132\n1856#3:134\n*S KotlinDebug\n*F\n+ 1 BitmapAvAssetMetadata.kt\ncom/oplus/gallery/framework/editingability/codec/metadata/BitmapAvAssetMetadata\n*L\n77#1:131\n78#1:132,2\n77#1:134\n*E\n"})
/* loaded from: classes9.dex */
public final class b32 implements z3a {
    public final Bitmap b;
    public z3a d;
    public final LinkedHashMap c = new LinkedHashMap();
    public final LinkedHashMap e = new LinkedHashMap();

    /* compiled from: BitmapAvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $dataKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$dataKey = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("<getMetadata> dataKey="), this.$dataKey, " is not exist! return null!");
        }
    }

    /* compiled from: BitmapAvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $dataKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$dataKey = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("<getMetadataStruct> dataKey="), this.$dataKey, " is not exist! return null!");
        }
    }

    public b32(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.b = bitmap;
    }

    @Override // com.oplus.aiunit.vision.z3a
    public final ExtendStruct<?> a(MetadataType metadataType, String str) {
        Intrinsics.checkNotNullParameter(metadataType, "type");
        Intrinsics.checkNotNullParameter(str, "dataKey");
        ExtendStruct<?> extendStruct = (ExtendStruct) this.e.get(str);
        if (extendStruct != null) {
            return extendStruct;
        }
        kg8.s("Codec#BitmapAvAssetMetadata", 3, null, new b(str), 4);
        z3a z3a = this.d;
        z3a.f12827a.getClass();
        if (z3a.a.a().contains(str)) {
            z3a = null;
        }
        if (z3a != null) {
            return z3a.a(metadataType, str);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.z3a
    public final void b() {
        this.c.clear();
        this.e.clear();
    }

    @Override // com.oplus.aiunit.vision.z3a
    public final Object c(MetadataType metadataType, String str) {
        Pair pair;
        Pair pair2;
        Gainmap gainmap;
        Intrinsics.checkNotNullParameter(metadataType, "type");
        Intrinsics.checkNotNullParameter(str, "dataKey");
        Object obj = this.c.get(str);
        if (obj != null) {
            return obj;
        }
        if (Intrinsics.areEqual(str, "ultra.hdr.info")) {
            Bitmap bitmap = this.b;
            if (!bitmap.isRecycled()) {
                Lazy lazy = gbn.f4514a;
                if (gbn.c() && (gainmap = bitmap.getGainmap()) != null) {
                    Bitmap gainmapContents = gainmap.getGainmapContents();
                    Intrinsics.checkNotNullExpressionValue(gainmapContents, "getGainmapContents(...)");
                    pair2 = new Pair(gainmapContents, com.oplus.gallery.addon.graphics.a.e(gainmap));
                    pair = pair2;
                }
            }
            pair2 = null;
            pair = pair2;
        } else {
            kg8.H("Codec#BitmapAvAssetMetadata", 3, new a(str));
            pair = null;
        }
        if (pair != null) {
            return pair;
        }
        z3a z3a = this.d;
        z3a.f12827a.getClass();
        if (z3a.a.a().contains(str)) {
            z3a = null;
        }
        if (z3a != null) {
            return z3a.c(metadataType, str);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.z3a
    public final Map<String, Object> d(Map<MetadataType, ? extends List<String>> map) {
        Map<String, Object> map2;
        Intrinsics.checkNotNullParameter(map, "dataKeys");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (MetadataType metadataType : map.keySet()) {
            List<String> list = (List) map.get(metadataType);
            if (list != null) {
                for (String str : list) {
                    linkedHashMap.put(str, c(metadataType, str));
                }
            }
        }
        if (!linkedHashMap.isEmpty()) {
            return linkedHashMap;
        }
        z3a z3a = this.d;
        if (z3a != null) {
            map2 = z3a.d(map);
        } else {
            map2 = null;
        }
        return map2;
    }

    @Override // com.oplus.aiunit.vision.z3a
    public final void e(MetadataType metadataType, String str, Object obj) {
        Intrinsics.checkNotNullParameter(metadataType, "type");
        Intrinsics.checkNotNullParameter(str, "dataKey");
        Intrinsics.checkNotNullParameter(obj, "value");
        this.c.put(str, obj);
    }
}
