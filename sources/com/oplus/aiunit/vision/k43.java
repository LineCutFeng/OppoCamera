package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CaptionStyleStorage.kt */
@SourceDebugExtension({"SMAP\nCaptionStyleStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionStyleStorage.kt\ncom/oplus/gallery/videoeditorpage/resource/storage/CaptionStyleStorage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1726#2,3:109\n1549#2:112\n1620#2,3:113\n*S KotlinDebug\n*F\n+ 1 CaptionStyleStorage.kt\ncom/oplus/gallery/videoeditorpage/resource/storage/CaptionStyleStorage\n*L\n41#1:109,3\n102#1:112\n102#1:113,3\n*E\n"})
/* loaded from: classes11.dex */
public final class k43 extends cv1<CaptionStyleItem> {

    /* renamed from: a  reason: collision with root package name */
    public final l43 f6147a;

    public k43() {
        l43 d = gxi.a().f4832a.d();
        Intrinsics.checkNotNullExpressionValue(d, "getCaptionStylesDao(...)");
        this.f6147a = d;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>] */
    @Override // com.oplus.aiunit.vision.cv1
    public final int a(List<? extends CaptionStyleItem> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        List<? extends CaptionStyleItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (CaptionStyleItem captionStyleItem : list2) {
            arrayList.add(captionStyleItem.getResourceId());
        }
        return this.f6147a.a(arrayList);
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.resource.room.bean.Item' to match base method */
    @Override // com.oplus.aiunit.vision.cv1
    public final CaptionStyleItem b(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        return this.f6147a.e(str);
    }

    @Override // com.oplus.aiunit.vision.cv1
    public final List<CaptionStyleItem> c() {
        return this.f6147a.c();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.videoeditorpage.resource.room.bean.Item] */
    @Override // com.oplus.aiunit.vision.cv1
    public final long d(CaptionStyleItem captionStyleItem) {
        CaptionStyleItem captionStyleItem2 = captionStyleItem;
        Intrinsics.checkNotNullParameter(captionStyleItem2, MapController.ITEM_LAYER_TAG);
        try {
            Result.Companion companion = Result.Companion;
            return this.f6147a.d(captionStyleItem2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                v83.f("save e:", c, "CaptionStyleStorage", 3, null);
            }
            return -1;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>] */
    @Override // com.oplus.aiunit.vision.cv1
    public final boolean e(List<? extends CaptionStyleItem> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "items");
        try {
            Result.Companion companion = Result.Companion;
            List<Long> b = this.f6147a.b(list);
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
