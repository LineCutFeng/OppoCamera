package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import com.oplus.aiunit.vision.gxc;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoToPdfOperation.kt */
@SourceDebugExtension({"SMAP\nPhotoToPdfOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoToPdfOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/PhotoToPdfOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,251:1\n1#2:252\n*E\n"})
/* loaded from: classes8.dex */
public final class i1h extends gxc<Unit> {
    public WeakReference<Context> i;
    public List<String> j = new ArrayList();
    public final ArrayList<fue> k = new ArrayList<>();
    public Handler l;
    public Runnable m;
    public h6i n;
    public jve o;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i1h(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
        h6i h6i = this.n;
        if (h6i != null) {
            h6i.a();
        }
        this.n = null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return new Pair<>(String.valueOf(this.j.size()), "0");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "rename_file";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Context context;
        Unit unit;
        List<String> list;
        Unit unit2;
        List list2;
        boolean z;
        Map<String, Object> map = this.b;
        Object obj = map.get("context");
        if (obj instanceof Context) {
            context = (Context) obj;
        } else {
            context = null;
        }
        if (context != null) {
            this.i = new WeakReference<>(context);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.K("MenuOperation", "onCheckAndPrepare context is null", null);
            return false;
        }
        Object obj2 = map.get("current_path_list");
        if (obj2 instanceof List) {
            list = (List) obj2;
        } else {
            list = null;
        }
        if (list != null) {
            this.j = list;
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 == null) {
            kg8.K("MenuOperation", "onCheckAndPrepare currentPath is null", null);
            return false;
        }
        Object obj3 = map.get("path_list");
        if (obj3 instanceof List) {
            list2 = (List) obj3;
        } else {
            list2 = null;
        }
        List list3 = list2;
        if (list3 == null || list3.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.K("MenuOperation", "onCheckAndPrepare, path list = null", null);
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", "onCheckAndPrepare, path list = null"), false, 10);
            return false;
        }
        this.k.addAll(list3);
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        boolean z;
        List<String> list = this.j;
        if (list == null || list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.e.post(new mv3(this, 1));
        } else {
            kg8.K("MenuOperation", "onRun, filePaths isNullOrEmpty", null);
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_process_data_invalid", "onRun, filePaths isNullOrEmpty"), false, 10);
        }
        return Unit.INSTANCE;
    }
}
