package com.oplus.aiunit.vision;

import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.AlbumGroupSortDialog;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class vf0 implements PanelDialog.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11227a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vf0(Object obj, int i) {
        this.f11227a = i;
        this.b = obj;
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog.f
    public final void onDismiss() {
        int i = this.f11227a;
        BaseActivity baseActivity = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                AlbumGroupSortDialog albumGroupSortDialog = (AlbumGroupSortDialog) obj;
                int i2 = AlbumGroupSortDialog.s;
                Intrinsics.checkNotNullParameter(albumGroupSortDialog, "this$0");
                FragmentActivity activity = albumGroupSortDialog.getActivity();
                if (activity instanceof BaseActivity) {
                    baseActivity = (BaseActivity) activity;
                }
                if (baseActivity != null) {
                    baseActivity.e0(false);
                    return;
                }
                return;
            default:
                s9d s9d = (s9d) obj;
                Intrinsics.checkNotNullParameter(s9d, "this$0");
                if (s9d.s == null) {
                    kg8.e("MoveToOperation", "setOnDismissListener: callbackBundle is null", null);
                    s9d.x(BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, 0)));
                    return;
                }
                return;
        }
    }
}
