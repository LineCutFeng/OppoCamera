package com.oplus.aiunit.vision;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenameAlbumActionBuilder.kt */
@SourceDebugExtension({"SMAP\nRenameAlbumActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenameAlbumActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/RenameAlbumActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
/* loaded from: classes8.dex */
public final class oqi extends os {
    public WeakReference<Context> d;
    public String f;
    public String e = "";
    public List<Integer> g = CollectionsKt.emptyList();

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("context_ref", this.d);
        hashMap.put("album_name", this.e);
        hashMap.put("folder_path", this.f);
        hashMap.put("bucket_id", this.g);
        return hashMap;
    }
}
