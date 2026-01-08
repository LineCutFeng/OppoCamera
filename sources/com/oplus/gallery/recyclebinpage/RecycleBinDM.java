package com.oplus.gallery.recyclebinpage;

import android.app.Activity;
import android.content.Context;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.jmi;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ln7;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qki;
import com.oplus.aiunit.vision.w63;
import com.oplus.aiunit.vision.yli;
import com.oplus.aiunit.vision.z7j;
import com.oplus.aiunit.vision.zn4;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.api.IRecycleBinDM;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecycleBinDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/recyclebinpage/RecycleBinDM;", "Lcom/oplus/gallery/business_lib/api/IRecycleBinDM;", "<init>", "()V", "recyclebinpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RecycleBinDM implements IRecycleBinDM {

    /* renamed from: a  reason: collision with root package name */
    public final int f15339a = 1;
    public final int b = 3;

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final int a() {
        return this.f15339a;
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final void b() {
        qki.k().getClass();
        if (!ps7.j()) {
            kg8.d("RecycleDataManager", "dealInterruptRecycleOrRestoreCardCaseAlbum no isSupportCardCase");
        } else if (zt4.f13129a.getSharedPreferences("globle_read_shared_preference", 0).getBoolean("pref_recycle_restore_status_key", false) && w63.a()) {
            yli.a(false);
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final void c(String str, boolean z, String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "whereClause");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        qki.d(context, str, strArr, z, false);
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final void d() {
        qki k = qki.k();
        k.getClass();
        if (!z7j.d(zt4.f13129a) || owe.c()) {
            kg8.e("RecycleDataManager", "refreshRecycler, permission not grant, return.", null);
            return;
        }
        k.c.removeMessages(0);
        k.c.sendEmptyMessage(0);
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final void e(Activity activity, String str, String[] strArr, boolean z) {
        Intrinsics.checkNotNullParameter(str, "whereClause");
        qki.t(activity, str, strArr, z);
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final void f() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Object obj = qki.d;
        kg8.G(3, "RecycleDataManager", "enter deleteAllRecycled");
        synchronized (qki.d) {
            qki.d(context, null, null, false, false);
            ln7.a();
            kg8.G(3, "RecycleDataManager", "leave deleteAllRecycled");
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final ArrayList g(String str, List list) {
        Intrinsics.checkNotNullParameter(list, "dataList");
        Intrinsics.checkNotNullParameter(str, "packageName");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        ArrayList r = qki.r(context, str, list);
        Intrinsics.checkNotNullExpressionValue(r, "recycleByData(...)");
        return r;
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final HashMap h(Context context, String str, List list) {
        Intrinsics.checkNotNullParameter(list, "dataList");
        Intrinsics.checkNotNullParameter(str, "packageName");
        HashMap s = qki.s(context, list);
        Intrinsics.checkNotNullExpressionValue(s, "restoreByData(...)");
        return s;
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final void i() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Object obj = qki.d;
        kg8.e("RecycleDataManager", "enter restoreAllRecycled", null);
        HashMap t = qki.t(context, null, null, false);
        if (t != null && !t.isEmpty()) {
            ArrayList arrayList = new ArrayList(t.keySet());
            ICloudSyncProxyDM c = e01.c();
            c.l0(arrayList, false);
            c.t("sync_recycle", "sync_type_restore_all_photo");
            kg8.e("RecycleDataManager", "leave restoreAllRecycled", null);
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final ArrayList j(String str, List list) {
        Intrinsics.checkNotNullParameter(list, "dataList");
        Intrinsics.checkNotNullParameter(str, "packageName");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        ArrayList e = qki.e(context, str, list);
        Intrinsics.checkNotNullExpressionValue(e, "deleteRecycledByData(...)");
        return e;
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final boolean k() {
        Object obj = qki.d;
        new jmi();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (zn4.d(context).getInt("key_is_upgrade_status", 1) == 3) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final ArrayList l(String str, String[] strArr, int i) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        ArrayList<String> q = qki.q(context, i, str, strArr, false);
        Intrinsics.checkNotNullExpressionValue(q, "recycle(...)");
        return q;
    }

    @Override // com.oplus.gallery.business_lib.api.IRecycleBinDM
    public final int m() {
        return this.b;
    }
}
