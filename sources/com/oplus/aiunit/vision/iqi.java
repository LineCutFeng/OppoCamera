package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.business_lib.api.IWidgetDM;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RemoveFromWidgetListOperation.kt */
@SourceDebugExtension({"SMAP\nRemoveFromWidgetListOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoveFromWidgetListOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/RemoveFromWidgetListOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,114:1\n1855#2,2:115\n37#3,2:117\n*S KotlinDebug\n*F\n+ 1 RemoveFromWidgetListOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/RemoveFromWidgetListOperation\n*L\n69#1:115,2\n84#1:117,2\n*E\n"})
/* loaded from: classes8.dex */
public final class iqi extends gxc<Unit> {
    public final ArrayList i = new ArrayList();
    public String j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iqi(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List list;
        boolean z;
        String str;
        boolean z2;
        ArrayList arrayList;
        Map<String, Object> map = this.b;
        Object obj = map.get("path_list");
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_invalid", null), false, 10);
            kg8.e("RemoveFromWidgetListOperation", "onCheckAndPrepare, no path list", null);
            return false;
        }
        Object obj2 = map.get("display_list_id");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_invalid", null), false, 10);
            kg8.e("RemoveFromWidgetListOperation", "onCheckAndPrepare, invalid displayListId", null);
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = this.i;
            if (!hasNext) {
                break;
            }
            fue fue = (fue) it.next();
            MediaObject g = j45.g(fue);
            Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
            String w = ((qlc) g).w();
            if (w != null) {
                Intrinsics.checkNotNull(w);
                arrayList.add(w);
            } else {
                kg8.e("RemoveFromWidgetListOperation", "onCheckAndPrepare, null file path, path = " + fue, null);
                String str2 = fue.b;
                Intrinsics.checkNotNullExpressionValue(str2, "getSuffix(...)");
                arrayList2.add(str2);
            }
        }
        if (!arrayList2.isEmpty()) {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new String[]{"_data"};
            aVar.g = m65.G(arrayList2.size(), GalleryOpenProvider.COLUMN_MEDIA_ID);
            aVar.h = (String[]) arrayList2.toArray(new String[0]);
            aVar.m = new vv7();
            arrayList.addAll((Collection) loi.a(aVar, "exec(...)"));
        }
        if (arrayList.isEmpty()) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_invalid", null), false, 10);
            kg8.e("RemoveFromWidgetListOperation", "onCheckAndPrepare, no item left", null);
            return false;
        }
        this.j = str;
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        IWidgetDM o = e01.o();
        ArrayList arrayList = this.i;
        String str = this.j;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayListId");
            str = null;
        }
        if (o.j(str, arrayList)) {
            gxc.m(this, "result_success", null, null, false, 14);
        } else {
            gxc.m(this, "result_failed", null, new gxc.c("failed_unknown", null), false, 10);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
