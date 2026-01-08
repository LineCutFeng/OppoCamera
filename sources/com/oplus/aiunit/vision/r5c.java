package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ManualCreateMemoryOperation.kt */
/* loaded from: classes8.dex */
public final class r5c implements k16 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p5c f9286a;
    public final /* synthetic */ FragmentActivity b;

    public r5c(p5c p5c, FragmentActivity fragmentActivity) {
        this.f9286a = p5c;
        this.b = fragmentActivity;
    }

    @Override // com.oplus.aiunit.vision.k16
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        p5c p5c = this.f9286a;
        p5c.i = str;
        FragmentManager supportFragmentManager = this.b.getSupportFragmentManager();
        Bundle createBundle = new SelectInputData(0, true, false, 3, 20, 500, R$string.base_toast_memories_photos_insufficient, R$string.base_toast_memories_photos_exceeded, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, "from_manual_create_memory", null, false, 0, 0, false, false, 133168901, null).createBundle();
        createBundle.putString("request_key", "manualCreateMemory.requestKey");
        PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
        if (panelDialog != null) {
            panelDialog.R1("manualCreateMemory.requestKey", new FragmentResultListener() { // from class: com.oplus.aiunit.vision.q5c
                @Override // androidx.fragment.app.FragmentResultListener
                public final void onFragmentResult(String str2, Bundle bundle) {
                    FragmentActivity activity;
                    boolean z;
                    p5c p5c2 = p5c.this;
                    Intrinsics.checkNotNullParameter(p5c2, "this$0");
                    Intrinsics.checkNotNullParameter(str2, "requestKey");
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    p5c2.getClass();
                    if (bundle == null) {
                        gxc.m(p5c2, "result_failed", null, new gxc.c(TrackHelper.KEY_CANCEL, "no data"), false, 10);
                    } else if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
                        kg8.K("ManualCreateMemoryOperation", "onSelectionFinished: cancel select items.", null);
                        gxc.m(p5c2, "result_cancel", null, new gxc.c(TrackHelper.KEY_CANCEL, TrackHelper.KEY_CANCEL), false, 10);
                    } else {
                        String[] stringArray = bundle.getStringArray("result_data_list");
                        boolean z2 = true;
                        if (stringArray != null) {
                            if (stringArray.length == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                z2 = false;
                            }
                        }
                        if (z2) {
                            gxc.m(p5c2, "result_error_no_data", null, iu.a("ManualCreateMemoryOperation", "onSelectionFinished, paths = null", null, "failed_param_no_data", "onSelectionFinished, paths = null"), false, 10);
                            return;
                        }
                        ArrayList<fue> arrayList = p5c2.j;
                        ArrayList arrayList2 = new ArrayList(stringArray.length);
                        for (String str3 : stringArray) {
                            arrayList2.add(fue.b(str3));
                        }
                        arrayList.addAll(arrayList2);
                        WeakReference<Fragment> weakReference = p5c2.k;
                        if (weakReference == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("currentFragmentRef");
                            weakReference = null;
                        }
                        Fragment fragment = weakReference.get();
                        if (fragment == null || (activity = fragment.getActivity()) == null) {
                            kg8.K("ManualCreateMemoryOperation", "onSelectionFinished: activity is null", null);
                            gxc.m(p5c2, "result_error_no_data", null, new gxc.c("failed_param_no_context", "onSelectionFinished, activity = null"), false, 10);
                            return;
                        }
                        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), tfj.i(Dispatchers.INSTANCE).plus(tfj.f10336a), null, new s5c(activity, p5c2, new Ref.ObjectRef(), null), 2, null);
                    }
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.k16
    public final void a() {
    }
}
