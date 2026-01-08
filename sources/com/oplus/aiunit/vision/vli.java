package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import com.oplus.gallery.addon.os.VibratorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecycleOperation.kt */
@SourceDebugExtension({"SMAP\nRecycleOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/RecycleOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,141:1\n1#2:142\n1855#3,2:143\n*S KotlinDebug\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/RecycleOperation\n*L\n85#1:143,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vli extends gxc<Unit> {
    public List<fue> i = CollectionsKt.emptyList();
    public int j = 2;
    public boolean k = true;
    public boolean l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vli(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        HashMap hashMap = new HashMap();
        hashMap.put("is_contain_cshot_collection", String.valueOf(this.k));
        hashMap.put("is_select_all", String.valueOf(this.l));
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.i);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "recycle";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List<fue> list;
        Unit unit;
        Boolean bool;
        Map<String, Object> map = this.b;
        Object obj = map.get("file_path_list");
        Boolean bool2 = null;
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        if (list != null) {
            this.i = list;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_file_path_list_parameter_error", null, wv4.a("RecycleOperation", "onCheckAndPrepare, list is empty", null, "failed_param_no_data", null), false, 10);
            return false;
        }
        Object obj2 = map.get("recycle_cshot_collection");
        if (obj2 instanceof Boolean) {
            bool = (Boolean) obj2;
        } else {
            bool = null;
        }
        if (bool != null) {
            this.k = bool.booleanValue();
        }
        Object obj3 = map.get("recycle_albums");
        if (obj3 instanceof Boolean) {
            bool2 = (Boolean) obj3;
        }
        if (bool2 == null) {
            return true;
        }
        this.l = bool2.booleanValue();
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Context context = null;
        if (this.l) {
            kg8.e("RecycleOperation", "onCheckAndPrepare, isDeleteAlbum is true, loading all items under the selected lists", null);
            ArrayList arrayList = new ArrayList();
            for (fue fue : this.i) {
                Bundle bundle = new Bundle();
                bundle.putString("path_str", fue.toString());
                arrayList.addAll(y45.c(bundle, "/Local/LocalAlbum").getAllPath());
            }
            this.i = arrayList;
        }
        int threadPriority = Process.getThreadPriority(Process.myTid());
        Process.setThreadPriority(-8);
        e01.f().o();
        this.j = ((Number) qi8.b("RecycleOperation.recycle", new lli(this))).intValue();
        e01.f().g();
        Process.setThreadPriority(threadPriority);
        if (this.i.size() == 1 && this.j == 1) {
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            VibratorUtils.b(context);
            j79.b();
        }
        this.e.post(new awl(this, 1));
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
