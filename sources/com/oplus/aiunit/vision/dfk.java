package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumSelectFileOperation.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumSelectFileOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumSelectFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/SharedAlbumSelectFileOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
/* loaded from: classes8.dex */
public final class dfk extends gxc<Unit> {
    public WeakReference<FragmentActivity> i = new WeakReference<>(null);
    public int j;
    public long k;
    public int l;
    public long m;
    public long n;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dfk(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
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
        WeakReference<FragmentActivity> weakReference;
        Unit unit;
        Map<String, Object> map = this.b;
        Object obj = map.get("activity_ref");
        if (obj instanceof WeakReference) {
            weakReference = (WeakReference) obj;
        } else {
            weakReference = null;
        }
        if (weakReference != null) {
            this.i = weakReference;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("SharedAlbumAddFileOperation", "onCheckAndPrepare, fragmentRef = null", null);
            gxc.m(this, "result_error_no_data", null, null, true, 6);
            return false;
        }
        if (map.containsKey("max-count-limit")) {
            Object obj2 = map.get("max-count-limit");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            this.j = ((Integer) obj2).intValue();
        }
        if (map.containsKey("max-size-limit")) {
            Object obj3 = map.get("max-size-limit");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Long");
            this.k = ((Long) obj3).longValue();
        }
        if (map.containsKey("single-image-max-size-limit")) {
            Object obj4 = map.get("single-image-max-size-limit");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Long");
            this.m = ((Long) obj4).longValue();
        }
        if (map.containsKey("single-video-max-size-limit")) {
            Object obj5 = map.get("single-video-max-size-limit");
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Long");
            this.n = ((Long) obj5).longValue();
        }
        if (!map.containsKey("count_limit_hint_maximum")) {
            return true;
        }
        Object obj6 = map.get("count_limit_hint_maximum");
        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Int");
        this.l = ((Integer) obj6).intValue();
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Unit unit;
        FragmentActivity fragmentActivity = this.i.get();
        if (fragmentActivity != null) {
            lsj<fue> a2 = uue.c.a(-1);
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Bundle createBundle = new SelectInputData(0, true, false, 0, 0, this.j, 0, this.l, 0, 0, this.k, this.m, this.n, null, a2.f6904a, null, null, null, null, null, "from_shared_album", null, false, 0, 0, false, false, 133145437, null).createBundle();
            createBundle.putString("request_key", "sharedAlbumSelectFileOperation.requestKey");
            PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
            if (panelDialog != null) {
                panelDialog.R1("sharedAlbumSelectFileOperation.requestKey", new FragmentResultListener() { // from class: com.oplus.aiunit.vision.cfk
                    @Override // androidx.fragment.app.FragmentResultListener
                    public final void onFragmentResult(String str, Bundle bundle) {
                        dfk dfk = dfk.this;
                        Intrinsics.checkNotNullParameter(dfk, "this$0");
                        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        dfk.getClass();
                        HashMap hashMap = new HashMap();
                        if (bundle != null) {
                            hashMap.put("result_path_list", bundle);
                        }
                        Unit unit2 = Unit.INSTANCE;
                        gxc.m(dfk, null, hashMap, null, true, 5);
                    }
                });
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, null, true, 6);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
