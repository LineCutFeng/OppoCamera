package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.f3j;
import com.oplus.aiunit.vision.fqa;
import com.oplus.aiunit.vision.hqa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kon;
import com.oplus.aiunit.vision.lon;
import com.oplus.aiunit.vision.non;
import com.oplus.aiunit.vision.oon;
import com.oplus.aiunit.vision.pzn;
import com.oplus.aiunit.vision.zon;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class h extends Lambda implements Function1<Pair<? extends List<pzn>, ? extends List<? extends pzn>>, Unit> {
    final /* synthetic */ String $arg;
    final /* synthetic */ oon $watermarkCameraAutoTestUtil;
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(oon oon, String str, g gVar) {
        super(1);
        this.$watermarkCameraAutoTestUtil = oon;
        this.$arg = str;
        this.this$0 = gVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends List<pzn>, ? extends List<? extends pzn>> pair) {
        invoke((Pair<? extends List<pzn>, ? extends List<pzn>>) pair);
        return Unit.INSTANCE;
    }

    public final void invoke(Pair<? extends List<pzn>, ? extends List<pzn>> pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        oon oon = this.$watermarkCameraAutoTestUtil;
        String str = this.$arg;
        hqa hqa = this.this$0.y;
        a aVar = new Function1<String, List<f3j>>(this.this$0) { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.h.a
            public final List<f3j> invoke(String str2) {
                Intrinsics.checkNotNullParameter(str2, "p0");
                int i = g.v0;
                return ((g) this.receiver).J(str2);
            }
        };
        b bVar = new Function2<String, List<f3j>, ItemStatus>(this.this$0) { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.h.b
            public final ItemStatus invoke(String str2, List<f3j> list) {
                Intrinsics.checkNotNullParameter(str2, "p0");
                int i = g.v0;
                return ((g) this.receiver).w(str2, list);
            }
        };
        c cVar = new Function1<zon, String[]>(this.this$0) { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.h.c
            public final String[] invoke(zon zon) {
                Pair<ArrayList<Uri>, ArrayList<String>> pair2;
                ArrayList<Uri> first;
                g gVar = (g) this.receiver;
                if (zon != null) {
                    int i = g.v0;
                    gVar.getClass();
                    pair2 = zon.d();
                } else {
                    pair2 = null;
                }
                if (gVar.C == null || pair2 == null || (first = pair2.getFirst()) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(first, 10));
                for (Uri uri : first) {
                    arrayList.add(uri.toString());
                }
                return (String[]) arrayList.toArray(new String[0]);
            }
        };
        oon.getClass();
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(pair, "allPhotoAndVideoListViewData");
        Intrinsics.checkNotNullParameter(aVar, "getMaterialEntitys");
        Intrinsics.checkNotNullParameter(bVar, "checkMaterialDownloadedStatus");
        Intrinsics.checkNotNullParameter(cVar, "getUriStringList");
        kg8.b("WatermarkCameraAutoTestUtil", 3, "[sendAllStyleDataToCamera] filePath = " + str);
        oon.b(str);
        non non = new non(oon, hqa, str, cVar);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        fqa fqa = (fqa) (galleryApplication != null ? galleryApplication.a(fqa.class) : null);
        if (fqa == null) {
            kg8.s("WatermarkCameraAutoTestUtil", 3, null, lon.INSTANCE, 4);
            non.invoke((non) null, (Object) null, (Object) null, (Object) null);
            return;
        }
        if (hqa == null) {
            try {
                fqa.m4();
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(fqa, th);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (pzn pzn : (Iterable) pair.getFirst()) {
            String str2 = pzn.f8760a;
            String str3 = pzn.f8760a;
            ItemStatus invoke = bVar.invoke((b) str3, (String) aVar.invoke((a) str2));
            ItemStatus itemStatus = ItemStatus.DEFAULT;
            String str4 = pzn.c;
            String str5 = pzn.b;
            if (invoke == itemStatus) {
                arrayList.add(new pzn(str3, str5, str4, 248));
            } else {
                arrayList2.add(new pzn(str3, str5, str4, 248));
            }
        }
        for (pzn pzn2 : (Iterable) pair.getSecond()) {
            String str6 = pzn2.f8760a;
            String str7 = pzn2.f8760a;
            ItemStatus invoke2 = bVar.invoke((b) str7, (String) aVar.invoke((a) str6));
            ItemStatus itemStatus2 = ItemStatus.DEFAULT;
            String str8 = pzn2.c;
            String str9 = pzn2.b;
            if (invoke2 == itemStatus2) {
                arrayList3.add(new pzn(str7, str9, str8, 248));
            } else {
                arrayList4.add(new pzn(str7, str9, str8, 248));
            }
        }
        kg8.x("WatermarkCameraAutoTestUtil", 3, new kon(arrayList, arrayList2, arrayList3, arrayList4));
        non.invoke((non) arrayList, arrayList2, arrayList3, arrayList4);
        Unit unit = Unit.INSTANCE;
        th = null;
    }
}
