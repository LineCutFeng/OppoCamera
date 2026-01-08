package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import com.oplus.gallery.business_lib.http.cloudparameter.base.GroupResponseBean;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FunctionVariableRequestHelper.kt */
/* loaded from: classes8.dex */
public final class od8 implements x41<uhe<GroupResponseBean>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f7995a;

    public od8(String str) {
        this.f7995a = str;
    }

    @Override // com.oplus.aiunit.vision.x41
    public final void onFailed(int i, String str) {
        StringBuilder sb = new StringBuilder("onFailed, group=");
        q2o.a(sb, this.f7995a, " onFailed ", i, ", ");
        sb.append(str);
        kg8.o("FunctionVariableRequestHelper", sb.toString(), null);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.x41
    public final void onSuccess(uhe<GroupResponseBean> uhe) {
        GroupResponseBean b;
        boolean z;
        boolean z2;
        uhe<GroupResponseBean> uhe2 = uhe;
        if (uhe2 != null && (b = uhe2.b()) != null) {
            String str = this.f7995a;
            GroupResponseBean.Group group = b.getGroup(str);
            if (group == null) {
                nd8.a("onSuccess, group=", str, ", group is null, return", "FunctionVariableRequestHelper", null);
            } else if (group.getStatus() == 0) {
                nd8.a("onSuccess, group=", str, " forbidden", "FunctionVariableRequestHelper", null);
                po3.f8587a.getClass();
                po3.a(str, null, null);
            } else {
                ArrayList<GroupResponseBean.Module> modules = group.getModules();
                if (modules == null) {
                    nd8.a("onSuccess, group=", str, ", module is null, return", "FunctionVariableRequestHelper", null);
                    return;
                }
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                SharedPreferences.Editor edit = r8j.f(context, "pref_cloud_param_storage").edit();
                Iterator<GroupResponseBean.Module> it = modules.iterator();
                while (it.hasNext()) {
                    GroupResponseBean.Module next = it.next();
                    String moduleName = next.getModuleName();
                    if (next.getStatus() == 0) {
                        nd8.a("onSuccess, module=", moduleName, " forbidden", "FunctionVariableRequestHelper", null);
                        po3 po3 = po3.f8587a;
                        String moduleName2 = next.getModuleName();
                        po3.getClass();
                        po3.a(str, moduleName2, null);
                    } else {
                        ArrayList<GroupResponseBean.Variable> vars = next.getVars();
                        if (vars == null || vars.isEmpty()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            kg8.K("FunctionVariableRequestHelper", k73.b("onSuccess, group=", str, ", module=", moduleName, ", variables is null, continue"), null);
                        } else {
                            Iterator<GroupResponseBean.Variable> it2 = vars.iterator();
                            while (it2.hasNext()) {
                                GroupResponseBean.Variable next2 = it2.next();
                                String desc = next2.getDesc();
                                if (next2.getStatus() == 0) {
                                    nd8.a("onSuccess, variable=", desc, " forbidden", "FunctionVariableRequestHelper", null);
                                    po3.f8587a.getClass();
                                    po3.a(str, moduleName, desc);
                                } else {
                                    po3.f8587a.getClass();
                                    edit.putString(po3.d(str, moduleName, desc), next2.getValue());
                                    if (bi8.f2380a) {
                                        z2 = ((Boolean) ci8.g2.getValue()).booleanValue();
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        StringBuilder a2 = xdo.a("onSuccess, group=", str, ", module=", moduleName, ", variable=");
                                        a2.append(desc);
                                        a2.append(", values=");
                                        a2.append(next2.getValue());
                                        kg8.e("FunctionVariableRequestHelper", a2.toString(), null);
                                    }
                                }
                            }
                        }
                    }
                }
                edit.apply();
            }
        }
    }
}
