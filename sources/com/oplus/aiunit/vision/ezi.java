package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Process;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RestoreRecycledOperation.kt */
@SourceDebugExtension({"SMAP\nRestoreRecycledOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestoreRecycledOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/RestoreRecycledOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1#2:112\n*E\n"})
/* loaded from: classes8.dex */
public final class ezi extends gxc<Unit> {
    public List<fue> i = CollectionsKt.emptyList();
    public int j = 2;
    public boolean k = true;
    public boolean l;
    public WeakReference<Activity> m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ezi(HashMap hashMap, Function2 function2) {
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
        return "restore_recycle";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List<fue> list;
        Unit unit;
        Boolean bool;
        Boolean bool2;
        Map<String, Object> map = this.b;
        Object obj = map.get("file_path_list");
        WeakReference<Activity> weakReference = null;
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
            gxc.m(this, "RESULT_FILE_PATH_LIST_PARAMETER_ERROR", null, wv4.a("RestoreRecycledOperation", "onCheckAndPrepare, restoreList is null", null, "failed_param_no_data", null), false, 10);
            return false;
        }
        Object obj2 = map.get("restore_cshot_collection");
        if (obj2 instanceof Boolean) {
            bool = (Boolean) obj2;
        } else {
            bool = null;
        }
        if (bool != null) {
            this.k = bool.booleanValue();
        }
        Object obj3 = map.get("restore_all_recycled");
        if (obj3 instanceof Boolean) {
            bool2 = (Boolean) obj3;
        } else {
            bool2 = null;
        }
        if (bool2 != null) {
            this.l = bool2.booleanValue();
        }
        Object obj4 = map.get("activity");
        if (obj4 instanceof WeakReference) {
            weakReference = (WeakReference) obj4;
        }
        if (weakReference == null) {
            return true;
        }
        this.m = weakReference;
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        kg8.e("RestoreRecycledOperation", "onRun restore count: " + this.i.size(), null);
        int threadPriority = Process.getThreadPriority(Process.myTid());
        Process.setThreadPriority(-8);
        e01.f().o();
        this.j = ((Number) qi8.b("RestoreRecycledOperation.recycle", new dzi(this))).intValue();
        e01.f().g();
        Process.setThreadPriority(threadPriority);
        this.e.post(new vl3(this, 2));
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
