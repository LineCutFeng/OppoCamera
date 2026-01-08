package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class e1f implements FragmentResultListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3511a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e1f(int i, Object obj, Object obj2) {
        this.f3511a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public final void onFragmentResult(String str, Bundle bundle) {
        String[] stringArray;
        int i = this.f3511a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PanelDialog panelDialog = (PanelDialog) obj2;
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                int i2 = PersonPetGroupAlbumSetFragment.K0;
                Intrinsics.checkNotNullParameter(panelDialog, "$this_apply");
                Intrinsics.checkNotNullParameter(fragmentActivity, "$activity");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) == -1 && (stringArray = bundle.getStringArray("result_data_list")) != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(panelDialog), Dispatchers.getIO(), null, new j1f(stringArray, fragmentActivity, null), 2, null);
                    return;
                }
                return;
            default:
                sw5 sw5 = (sw5) obj2;
                Function3<? super fue, ? super String, ? super String, Unit> function3 = (Function3) obj;
                Intrinsics.checkNotNullParameter(sw5, "this$0");
                Intrinsics.checkNotNullParameter(function3, "$onCompleted");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                sw5.a(bundle, function3);
                return;
        }
    }
}
