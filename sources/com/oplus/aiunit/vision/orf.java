package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.pictureeditorpage.common.EnterEditType;
import com.oplus.gallery.pictureeditorpage.scene.Scene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoEditSceneSet.kt */
@SourceDebugExtension({"SMAP\nPhotoEditSceneSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoEditSceneSet.kt\ncom/oplus/gallery/pictureeditorpage/scene/PhotoEditSceneSet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n1855#2,2:248\n1855#2,2:250\n1855#2,2:252\n1855#2,2:254\n1855#2,2:256\n1855#2,2:258\n1855#2,2:260\n1855#2,2:262\n1855#2,2:264\n1855#2,2:266\n*S KotlinDebug\n*F\n+ 1 PhotoEditSceneSet.kt\ncom/oplus/gallery/pictureeditorpage/scene/PhotoEditSceneSet\n*L\n98#1:248,2\n143#1:250,2\n150#1:252,2\n157#1:254,2\n166#1:256,2\n177#1:258,2\n187#1:260,2\n196#1:262,2\n205#1:264,2\n216#1:266,2\n*E\n"})
/* loaded from: classes10.dex */
public final class orf {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f8184a;
    public final EnterEditType b;
    public final qrf c;
    public final LinkedHashMap d = new LinkedHashMap();
    public final boolean e;
    public final int f;

    /* compiled from: PhotoEditSceneSet.kt */
    @SourceDebugExtension({"SMAP\nPhotoEditSceneSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoEditSceneSet.kt\ncom/oplus/gallery/pictureeditorpage/scene/PhotoEditSceneSet$transitionSelector$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,247:1\n526#2:248\n511#2,6:249\n215#3,2:255\n*S KotlinDebug\n*F\n+ 1 PhotoEditSceneSet.kt\ncom/oplus/gallery/pictureeditorpage/scene/PhotoEditSceneSet$transitionSelector$1\n*L\n49#1:248\n49#1:249,6\n49#1:255,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Map<Scene, ? extends gia>> {
        final /* synthetic */ orf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(orf orf) {
            super(0);
            this.this$0 = orf;
        }

        /* Return type fixed from 'java.util.Map<com.oplus.gallery.pictureeditorpage.scene.Scene, com.oplus.aiunit.vision.gia>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Scene, ? extends gia> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = this.this$0.d;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                if (entry.getValue() instanceof gia) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                Object key = entry2.getKey();
                Object value = entry2.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.scene.IPhotoEditTransition");
                linkedHashMap.put(key, (gia) value);
            }
            return linkedHashMap;
        }
    }

    public orf(Bundle bundle, EnterEditType enterEditType) {
        boolean z;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(bundle, "data");
        Intrinsics.checkNotNullParameter(enterEditType, "enterEditType");
        this.f8184a = bundle;
        this.b = enterEditType;
        this.c = new qrf(enterEditType, new a(this));
        EnterEditType enterEditType2 = EnterEditType.PHOTO_DEFAULT;
        EnterEditType enterEditType3 = EnterEditType.PHOTO_PORTRAIT_BLUR;
        this.e = CollectionsKt.listOf((Object[]) new EnterEditType[]{enterEditType2, enterEditType3}).contains(enterEditType);
        Scene scene = Scene.NONE;
        int value = scene.getValue();
        if (bq4.d("feature_is_support_local_hdr_edit", false, false) || bq4.d("feature_is_support_uhdr_edit", false, false)) {
            z = true;
        } else {
            z = false;
        }
        if (z && enterEditType == enterEditType2) {
            i = Scene.HDR_IMAGE.getValue();
        } else if (!bq4.d("feature_is_support_portrait_blur_hdr_edit", false, false) || enterEditType != enterEditType3) {
            i = scene.getValue();
        } else {
            i = Scene.PORTRAIT_BLUR_HDR.getValue();
        }
        int i3 = i | value;
        if (bq4.d("feature_is_support_olive", false, false)) {
            i2 = Scene.OLIVE_IMAGE.getValue();
        } else {
            i2 = scene.getValue();
        }
        this.f = i3 | i2;
    }

    public final <T extends zd6> void a(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cancelState");
        for (fia fia : this.d.values()) {
            fia.h(cls);
        }
    }

    public final fia b(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return (fia) this.d.get(scene);
    }

    public final void c() {
        for (fia fia : this.d.values()) {
            fia.start();
        }
    }
}
