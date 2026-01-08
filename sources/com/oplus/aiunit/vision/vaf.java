package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListAdapter;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class vaf implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11167a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vaf(int i, Object obj, Object obj2) {
        this.f11167a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseActivity baseActivity;
        ShareInnerViewModel shareInnerViewModel;
        rpj rpj;
        int i = this.f11167a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhotoCastingDeviceListAdapter photoCastingDeviceListAdapter = (PhotoCastingDeviceListAdapter) obj2;
                PhotoCastingDeviceListAdapter.c cVar = (PhotoCastingDeviceListAdapter.c) obj;
                Intrinsics.checkNotNullParameter(photoCastingDeviceListAdapter, "this$0");
                Intrinsics.checkNotNullParameter(cVar, "$viewData");
                Function1<? super PhotoCastingDeviceListAdapter.c, Unit> function1 = photoCastingDeviceListAdapter.b;
                if (function1 != null) {
                    function1.invoke(cVar);
                    return;
                }
                return;
            default:
                ShareViewBinding shareViewBinding = (ShareViewBinding) obj2;
                Context context = (Context) obj;
                Intrinsics.checkNotNullParameter(shareViewBinding, "this$0");
                Intrinsics.checkNotNullParameter(context, "$context");
                shareViewBinding.getClass();
                if (context instanceof BaseActivity) {
                    baseActivity = (BaseActivity) context;
                } else {
                    baseActivity = null;
                }
                if (baseActivity != null) {
                    if (shareViewBinding.j == null) {
                        shareViewBinding.j = new kpj(baseActivity);
                    }
                    kpj kpj = shareViewBinding.j;
                    if (kpj != null) {
                        if (!kpj.a() && !shareViewBinding.d(baseActivity) && (shareInnerViewModel = shareViewBinding.T) != null && (rpj = shareInnerViewModel.S) != null) {
                            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(rpj.f9568a), Dispatchers.getIO(), null, new upj(rpj, null), 2, null);
                        }
                        kpj.b = new fbk(shareViewBinding, baseActivity);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
