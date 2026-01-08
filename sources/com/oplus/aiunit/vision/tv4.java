package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class tv4 implements FragmentResultListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10542a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tv4(Object obj, int i) {
        this.f10542a = i;
        this.b = obj;
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public final void onFragmentResult(String str, Bundle bundle) {
        fue fue;
        boolean z;
        Integer num;
        int i = this.f10542a;
        Object obj = this.b;
        switch (i) {
            case 0:
                zv4 zv4 = (zv4) obj;
                Intrinsics.checkNotNullParameter(zv4, "this$0");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                zv4.y = bundle;
                kg8.e("CopyToOperation", "setFragmentResultListener: callbackBundle is null", null);
                zv4.B(bundle);
                return;
            default:
                ea4 ea4 = (ea4) obj;
                Lazy<Long> lazy = ea4.k;
                Intrinsics.checkNotNullParameter(ea4, "this$0");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) == -1) {
                    String string = bundle.getString("result_data");
                    if (string != null) {
                        fue = fue.b(string);
                    } else {
                        fue = null;
                    }
                    Integer valueOf = Integer.valueOf(ea4.i.c);
                    if (valueOf.intValue() > -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        num = ea4.b.invoke(valueOf);
                    } else {
                        num = null;
                    }
                    if (!(fue == null || num == null)) {
                        CollageInputArgumentViewModel I = ea4.f3596a.I();
                        int intValue = num.intValue();
                        I.getClass();
                        Intrinsics.checkNotNullParameter(fue, "path");
                        if (intValue >= I.c.getValue().size()) {
                            kg8.s("CollageInputArgumentViewModel", 3, null, new xa4(intValue, I), 4);
                        } else {
                            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(I.f13883a), tfj.b(Dispatchers.INSTANCE), null, new ya4(fue, I, intValue, null), 2, null);
                        }
                    }
                    kg8.c("CollageFloatActionBarViewModel", 3, new ja4(bundle, fue, num));
                    return;
                }
                return;
        }
    }
}
