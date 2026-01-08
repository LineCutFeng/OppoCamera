package com.oplus.aiunit.vision;

import android.app.Application;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AvAsset.kt */
@SourceDebugExtension({"SMAP\nAvAsset.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvAsset.kt\ncom/oplus/gallery/framework/editingability/asset/UriAvAsset\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,211:1\n1855#2,2:212\n1855#2,2:214\n215#3,2:216\n*S KotlinDebug\n*F\n+ 1 AvAsset.kt\ncom/oplus/gallery/framework/editingability/asset/UriAvAsset\n*L\n194#1:212,2\n197#1:214,2\n202#1:216,2\n*E\n"})
/* loaded from: classes9.dex */
public final class a7n extends sg1 {

    /* compiled from: AvAsset.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[printMetadata] test getMetadata with single key -------";
        }
    }

    /* compiled from: AvAsset.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;
        final /* synthetic */ ug1 $metadataAccessor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, ug1 ug1) {
            super(0);
            this.$key = str;
            this.$metadataAccessor = ug1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[printMetadata] " + this.$key + ": " + this.$metadataAccessor.c(MetadataType.EXIF, this.$key);
        }
    }

    /* compiled from: AvAsset.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;
        final /* synthetic */ ug1 $metadataAccessor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, ug1 ug1) {
            super(0);
            this.$key = str;
            this.$metadataAccessor = ug1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[printMetadata] " + this.$key + ": " + this.$metadataAccessor.c(MetadataType.EXTENDED, this.$key);
        }
    }

    /* compiled from: AvAsset.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[printMetadata] test getMetadata with multi keys -------";
        }
    }

    /* compiled from: AvAsset.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Map.Entry<String, Object> $entry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Map.Entry<String, ? extends Object> entry) {
            super(0);
            this.$entry = entry;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[printMetadata] " + this.$entry;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a7n(Application application, Uri uri, String str, IAvAsset.AvAssetType avAssetType) {
        super(application, uri, str, avAssetType);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(uri, "source");
        Intrinsics.checkNotNullParameter(avAssetType, "type");
    }

    @Override // com.oplus.aiunit.vision.sg1
    public final void f(ug1 ug1) {
        Intrinsics.checkNotNullParameter(ug1, "metadataAccessor");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MetadataType metadataType = MetadataType.EXIF;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ExifInterface.TAG_MAKE);
        arrayList.add(ExifInterface.TAG_MODEL);
        arrayList.add(ExifInterface.TAG_ORIENTATION);
        arrayList.add(ExifInterface.TAG_DATETIME);
        arrayList.add(ExifInterface.TAG_IMAGE_LENGTH);
        arrayList.add(ExifInterface.TAG_USER_COMMENT);
        Unit unit = Unit.INSTANCE;
        linkedHashMap.put(metadataType, arrayList);
        MetadataType metadataType2 = MetadataType.EXTENDED;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("ultra.hdr.info");
        arrayList2.add("local.hdr.linear.mask");
        arrayList2.add("local.hdr.meta.data");
        arrayList2.add(Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_DEPTH);
        arrayList2.add("filter");
        linkedHashMap.put(metadataType2, arrayList2);
        f96.e(kg8.f6299a, "UriAvAsset", a.INSTANCE);
        List<String> list = (List) linkedHashMap.get(metadataType);
        if (list != null) {
            for (String str : list) {
                f96.e(kg8.f6299a, "UriAvAsset", new b(str, ug1));
            }
        }
        List<String> list2 = (List) linkedHashMap.get(MetadataType.EXTENDED);
        if (list2 != null) {
            for (String str2 : list2) {
                f96.e(kg8.f6299a, "UriAvAsset", new c(str2, ug1));
            }
        }
        f96.e(kg8.f6299a, "UriAvAsset", d.INSTANCE);
        Map<String, Object> d2 = ug1.d(linkedHashMap);
        if (d2 != null) {
            for (Map.Entry<String, Object> entry : d2.entrySet()) {
                f96.e(kg8.f6299a, "UriAvAsset", new e(entry));
            }
        }
    }
}
