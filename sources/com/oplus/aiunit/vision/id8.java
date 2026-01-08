package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.PreferenceManager;
import com.oplus.aiunit.vision.dd8;
import com.oplus.aiunit.vision.jd8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: FunctionSwitcherHelper.java */
/* loaded from: classes8.dex */
public final class id8 implements x41<uhe<dd8>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f5453a;
    public final /* synthetic */ jd8 b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public id8(jd8 jd8, String str) {
        this.b = jd8;
        this.f5453a = str;
    }

    @Override // com.oplus.aiunit.vision.x41
    public final void onFailed(int i, String str) {
        StringBuilder sb = new StringBuilder("[onFailed] groupName: ");
        q2o.a(sb, this.f5453a, ", code: ", i, ", msg: ");
        sb.append(str);
        kg8.n("FunctionSwitcherHelper", sb.toString());
        this.b.a();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.x41
    public final void onSuccess(uhe<dd8> uhe) {
        String str;
        uhe<dd8> uhe2 = uhe;
        jd8 jd8 = this.b;
        if (uhe2 == null) {
            jd8.a();
            kg8.o("FunctionSwitcherHelper", "[onSuccess], responseData is null", null);
            return;
        }
        dd8 b = uhe2.b();
        if (b == null) {
            jd8.a();
            kg8.o("FunctionSwitcherHelper", "[onSuccess], functionResponseBean is null", null);
            return;
        }
        List<dd8.a> a2 = b.a();
        if (a2 == null) {
            jd8.a();
            kg8.o("FunctionSwitcherHelper", "[onSuccess], functionListBeans is null", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<dd8.a> it = a2.iterator();
        boolean z = false;
        while (true) {
            boolean hasNext = it.hasNext();
            str = this.f5453a;
            if (!hasNext) {
                break;
            }
            dd8.a next = it.next();
            arrayList.add(next);
            if (!z && (str == null || str.equals(next.c()))) {
                z = true;
            }
            kg8.e("FunctionSwitcherHelper", "[onSuccess]funcName: " + next.b() + ", groupName: " + next.c() + ", funcId: " + next.a() + ", enable: " + next.d() + ", isSuccess: " + z, null);
        }
        kg8.e("FunctionSwitcherHelper", "[onSuccess]groupName: " + str + ", isSuccess: " + z, null);
        ArrayList arrayList2 = hd8.f5027a;
        Intrinsics.checkNotNullParameter(str, "groupName");
        Intrinsics.checkNotNullParameter(arrayList, "resultFunctionList");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            dd8.a aVar = (dd8.a) it2.next();
            if (Intrinsics.areEqual("aiidphoto", aVar.a())) {
                edit.putBoolean("pref_aiidphoto_enable", aVar.d());
            } else if (Intrinsics.areEqual("socialSecureCardID", aVar.a())) {
                edit.putBoolean("pref_socialsecurecard_enable", aVar.d());
            } else if (Intrinsics.areEqual("driveLicenseID", aVar.a())) {
                edit.putBoolean("pref_drivelicense_enable", aVar.d());
            } else if (Intrinsics.areEqual("aifilter", aVar.a())) {
                edit.putBoolean("pref_ai_filter_enable", aVar.d());
            } else {
                String a3 = aVar.a();
                Intrinsics.checkNotNullExpressionValue(a3, "getFunctionId(...)");
                if (StringsKt__StringsJVMKt.endsWith$default("yuv_function_id", a3, false, 2, null)) {
                    edit.putBoolean("pref_yuv_enable", aVar.d());
                } else {
                    String a4 = aVar.a();
                    Intrinsics.checkNotNullExpressionValue(a4, "getFunctionId(...)");
                    if (StringsKt__StringsJVMKt.endsWith$default("airepair_2.0", a4, false, 2, null)) {
                        edit.putBoolean("pref_ai_repair_enable", aVar.d());
                    } else if (Intrinsics.areEqual("jiang_wen_filter", aVar.a())) {
                        edit.putBoolean("pref_jiangwen_filter_enable", aVar.d());
                    } else if (Intrinsics.areEqual("new_date_taken_parse_enable", aVar.a())) {
                        edit.putBoolean("pref_new_date_taken_parse_enable", aVar.d());
                    } else if (Intrinsics.areEqual("hlog_enable", aVar.a())) {
                        edit.putBoolean("pref_hlog_enable", aVar.d());
                    }
                }
            }
        }
        edit.apply();
        jd8.a aVar2 = jd8.f5847a;
        if (aVar2 != null) {
            aVar2.b(arrayList, z);
            jd8.f5847a = null;
        }
    }
}
