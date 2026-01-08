package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CaptionFontStorage.kt */
@SourceDebugExtension({"SMAP\nCaptionFontStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionFontStorage.kt\ncom/oplus/gallery/videoeditorpage/resource/storage/CaptionFontStorage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1726#2,3:120\n1549#2:123\n1620#2,3:124\n*S KotlinDebug\n*F\n+ 1 CaptionFontStorage.kt\ncom/oplus/gallery/videoeditorpage/resource/storage/CaptionFontStorage\n*L\n50#1:120,3\n113#1:123\n113#1:124,3\n*E\n"})
/* loaded from: classes11.dex */
public final class t03 extends cv1<CaptionFontItem> {

    /* renamed from: a  reason: collision with root package name */
    public final u03 f10159a;

    public t03() {
        u03 c = gxi.a().f4832a.c();
        Intrinsics.checkNotNullExpressionValue(c, "getCaptionFontsDao(...)");
        this.f10159a = c;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem>] */
    @Override // com.oplus.aiunit.vision.cv1
    public final int a(List<? extends CaptionFontItem> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        List<? extends CaptionFontItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (CaptionFontItem captionFontItem : list2) {
            arrayList.add(captionFontItem.getResourceId());
        }
        return this.f10159a.a(arrayList);
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.resource.room.bean.Item' to match base method */
    @Override // com.oplus.aiunit.vision.cv1
    public final CaptionFontItem b(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        return this.f10159a.c(str);
    }

    @Override // com.oplus.aiunit.vision.cv1
    public final List<CaptionFontItem> c() {
        return this.f10159a.d();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.videoeditorpage.resource.room.bean.Item] */
    @Override // com.oplus.aiunit.vision.cv1
    public final long d(CaptionFontItem captionFontItem) {
        CaptionFontItem captionFontItem2 = captionFontItem;
        Intrinsics.checkNotNullParameter(captionFontItem2, MapController.ITEM_LAYER_TAG);
        try {
            Result.Companion companion = Result.Companion;
            return this.f10159a.e(captionFontItem2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                v83.f("save e:", c, "CaptionStyleStorage", 3, null);
            }
            return -1;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem>] */
    @Override // com.oplus.aiunit.vision.cv1
    public final boolean e(List<? extends CaptionFontItem> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "items");
        try {
            Result.Companion companion = Result.Companion;
            List<Long> b = this.f10159a.b(list);
            if (!(b instanceof Collection) || !b.isEmpty()) {
                for (Number number : b) {
                    if (number.longValue() != -1) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (!z) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                v83.f("save e:", c, "CaptionStyleStorage", 3, null);
            }
            return false;
        }
    }
}
