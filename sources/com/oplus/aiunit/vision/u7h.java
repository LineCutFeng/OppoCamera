package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.t7h;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickerShareConvertHelper.kt */
/* loaded from: classes9.dex */
public final class u7h extends Lambda implements Function2<Map<fue, Uri>, Map<String, Pair<? extends String, ? extends String>>, Unit> {
    final /* synthetic */ String $packageName;
    final /* synthetic */ t7h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u7h(t7h t7h, String str) {
        super(2);
        this.this$0 = t7h;
        this.$packageName = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Map<fue, Uri> map, Map<String, Pair<? extends String, ? extends String>> map2) {
        invoke(map, (Map<String, Pair<String, String>>) map2);
        return Unit.INSTANCE;
    }

    public final void invoke(Map<fue, Uri> map, Map<String, Pair<String, String>> map2) {
        Map<fue, Uri> map3;
        String str;
        Intrinsics.checkNotNullParameter(map, "convertedMap");
        Intrinsics.checkNotNullParameter(map2, "transStatusMap");
        kg8.b("PickerShareConvertHelper", 3, "onTransCodingTaskFinished " + map + ' ' + map2);
        if (map2.containsKey("heif_image_key")) {
            t7h t7h = this.this$0;
            Pair<String, String> pair = map2.get("heif_image_key");
            if (pair != null) {
                pair.getFirst();
            }
            t7h.getClass();
        }
        if (map2.containsKey("hdr_video_key")) {
            dt9 dt9 = this.this$0.e;
            Pair<String, String> pair2 = map2.get("hdr_video_key");
            if (pair2 == null || (str = pair2.getFirst()) == null) {
                str = "2";
            }
            dt9.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            dt9.f3407a = str;
        }
        t7h t7h2 = this.this$0;
        t7h.b bVar = t7h2.c;
        if (bVar != null) {
            String str2 = this.$packageName;
            boolean contains = CollectionsKt.contains(y8k.f12454a, str2);
            if (t7h2.d) {
                map3 = new LinkedHashMap<>();
                for (Map.Entry<fue, Uri> entry : map.entrySet()) {
                    map3.put(entry.getKey(), entry.getValue());
                }
            } else {
                Lazy lazy = t7h2.g;
                if (contains) {
                    if (map.isEmpty()) {
                        kg8.b("PickerShareConvertHelper", 3, "convertToFileProviderUriMap convertedMap is null");
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<fue, Uri> entry2 : map.entrySet()) {
                            fue key = entry2.getKey();
                            Uri value = entry2.getValue();
                            GalleryFileProvider.Companion.getClass();
                            if (GalleryFileProvider.a.h(value)) {
                                String a2 = GalleryFileProvider.a.a(value);
                                if (pv7.w(a2)) {
                                    Context context = null;
                                    if (str2 != null) {
                                        Context context2 = zt4.f13129a;
                                        if (context2 != null) {
                                            context = context2;
                                        } else {
                                            Intrinsics.throwUninitializedPropertyAccessException("context");
                                        }
                                        linkedHashMap.put(key, GalleryFileProvider.a.e(context, new tt7(a2), str2));
                                    } else {
                                        kg8.s("PickerShareConvertHelper", 3, null, w7h.INSTANCE, 4);
                                    }
                                }
                            } else {
                                linkedHashMap.put(key, value);
                                if (str2 != null) {
                                    ((h99) lazy.getValue()).a(value, str2);
                                }
                            }
                        }
                        map = linkedHashMap;
                    }
                } else if (map.isEmpty()) {
                    kg8.c("PickerShareConvertHelper", 3, x7h.INSTANCE);
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<fue, Uri> entry3 : map.entrySet()) {
                        fue key2 = entry3.getKey();
                        Uri value2 = entry3.getValue();
                        GalleryFileProvider.Companion.getClass();
                        if (GalleryFileProvider.a.g(value2)) {
                            linkedHashMap2.put(key2, value2);
                            if (str2 != null) {
                                ((h99) lazy.getValue()).a(value2, str2);
                            }
                        } else {
                            linkedHashMap2.put(key2, value2);
                        }
                    }
                    map = linkedHashMap2;
                }
                map3 = map;
            }
            bVar.a(9, map3);
        }
    }
}
