package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionModelCache.kt */
/* loaded from: classes8.dex */
public final class gtj {

    /* renamed from: a */
    public static final HashMap<String, WeakReference<a<?>>> f4737a = new HashMap<>();
    public static final String[] b = {"/Local/AllPicture", "/Local/RecycleAlbum"};
    public static final String[] c = {"/Local/AllSelectableSet", "/Local/OtherAlbumSet", "/Label/LabelAlbumSet", "/Location/LocationAlbumSet", "/Memories/MemoriesAlbumSet", "/Person/PersonAlbumSet", "/Person/PersonOtherAlbumSet"};

    public static a a(Bundle bundle, String str) {
        a<?> aVar;
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        HashMap<String, WeakReference<a<?>>> hashMap = f4737a;
        WeakReference<a<?>> weakReference = hashMap.get(str);
        if (weakReference != null) {
            aVar = weakReference.get();
        } else {
            aVar = null;
        }
        if (aVar == null) {
            aVar = y45.c(bundle, str);
            if (ArraysKt.contains(b, str)) {
                hashMap.put(str, new WeakReference<>(aVar));
            }
        }
        return aVar;
    }

    public static a c(String str) {
        a<?> aVar;
        Bundle bundle = new Bundle();
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        HashMap<String, WeakReference<a<?>>> hashMap = f4737a;
        WeakReference<a<?>> weakReference = hashMap.get(str);
        if (weakReference != null) {
            aVar = weakReference.get();
        } else {
            aVar = null;
        }
        if (aVar == null) {
            aVar = y45.d(bundle, str);
            if (ArraysKt.contains(c, str)) {
                hashMap.put(str, new WeakReference<>(aVar));
            }
        }
        return aVar;
    }
}
