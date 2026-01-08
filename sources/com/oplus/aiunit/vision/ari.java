package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.gxc;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: RenameFileOperation.kt */
/* loaded from: classes8.dex */
public final class ari extends gxc<Unit> {
    public Context i;
    public fue j;
    public qlc k;
    public prk l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ari(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
        n();
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        fue[] fueArr = new fue[1];
        qlc qlc = this.k;
        if (qlc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
            qlc = null;
        }
        fueArr[0] = qlc.b;
        return gxc.d(CollectionsKt.arrayListOf(fueArr));
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "rename_file";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Context context;
        Unit unit;
        fue fue;
        Unit unit2;
        Boolean bool;
        Unit unit3;
        Map<String, Object> map = this.b;
        Object obj = map.get("context");
        if (obj instanceof Context) {
            context = (Context) obj;
        } else {
            context = null;
        }
        if (context != null) {
            this.i = context;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.K("MenuOperation", "onCheckAndPrepare context is null", null);
            return false;
        }
        Object obj2 = map.get("current_path");
        if (obj2 instanceof fue) {
            fue = (fue) obj2;
        } else {
            fue = null;
        }
        if (fue != null) {
            this.j = fue;
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 == null) {
            kg8.K("MenuOperation", "onCheckAndPrepare currentPath is null", null);
            return false;
        }
        Object obj3 = map.get("is_floating_window_mode");
        if (obj3 instanceof Boolean) {
            bool = (Boolean) obj3;
        } else {
            bool = null;
        }
        if (bool != null) {
            bool.booleanValue();
            unit3 = Unit.INSTANCE;
        } else {
            unit3 = null;
        }
        if (unit3 != null) {
            return true;
        }
        kg8.K("MenuOperation", "onCheckAndPrepare isFloatingWindowMode is null", null);
        return false;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final void i(int i) {
        prk prk;
        if (i == 1 && (prk = this.l) != null) {
            prk.d();
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        fue fue = this.j;
        if (fue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentPath");
            fue = null;
        }
        qlc i = fwb.i(fue, false, false);
        if (i == null) {
            StringBuilder sb = new StringBuilder("onRun, mediaItem is null, currentPath:");
            fue fue2 = this.j;
            if (fue2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentPath");
                fue2 = null;
            }
            sb.append(fue2);
            kg8.K("MenuOperation", sb.toString(), null);
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", "onRun, mediaItem = null"), false, 10);
        } else {
            this.k = i;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new wqi(this, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public final void n() {
        prk prk = this.l;
        if (prk != null) {
            prk.a();
            this.l = null;
        }
    }
}
