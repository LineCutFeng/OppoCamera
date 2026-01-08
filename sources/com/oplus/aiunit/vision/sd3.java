package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.heytap.cloudkit.libpay.coui.panel.CloudBottomSheetDialog;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.explorepage.ExplorerTabFragment;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog;
import com.oplus.gallery.searchpage.SearchResultFragment;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class sd3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9852a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sd3(Object obj, int i) {
        this.f9852a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f9852a;
        Object obj = this.b;
        switch (i) {
            case 0:
                CloudBottomSheetDialog cloudBottomSheetDialog = (CloudBottomSheetDialog) obj;
                int i2 = CloudBottomSheetDialog.d;
                if (cloudBottomSheetDialog.isShowing() && cloudBottomSheetDialog.f1519a && cloudBottomSheetDialog.b) {
                    cloudBottomSheetDialog.cancel();
                    return;
                }
                return;
            case 1:
                ExplorerTabFragment explorerTabFragment = (ExplorerTabFragment) obj;
                int i3 = ExplorerTabFragment.q0;
                Intrinsics.checkNotNullParameter(explorerTabFragment, "this$0");
                kg8.e("ExplorerTabFragment", "memories show all: on click: ", null);
                BaseFragment.D2(explorerTabFragment, null, 0, new pkh("router://main/memories_album_set_fragment"), null, null, null, BaseFragment.B, 59);
                return;
            case 2:
                OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog = (OliveSlowMotionRecommendDialog) obj;
                String str = OliveSlowMotionRecommendDialog.j;
                Intrinsics.checkNotNullParameter(oliveSlowMotionRecommendDialog, "this$0");
                AlertDialog alertDialog = oliveSlowMotionRecommendDialog.f;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    return;
                }
                return;
            default:
                SearchResultFragment.f fVar = (SearchResultFragment.f) obj;
                WeakReference<slj> weakReference = fVar.f15356a;
                if (weakReference != null) {
                    SearchResultFragment.G2(SearchResultFragment.this, weakReference.get());
                    return;
                }
                return;
        }
    }
}
