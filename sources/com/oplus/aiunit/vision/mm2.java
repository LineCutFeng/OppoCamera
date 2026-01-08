package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.helper.function.restrict.RestrictWatermarkGuideDialogBuilder;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class mm2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7229a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mm2(Object obj, int i) {
        this.f7229a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FragmentManager supportFragmentManager;
        AlertDialog alertDialog;
        AlertDialog alertDialog2 = null;
        int i = this.f7229a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIUserStatementDialog.initViewHolderBind$lambda$14$lambda$13((COUIUserStatementDialog) obj, view);
                return;
            case 1:
                xfd xfd = (xfd) obj;
                Intrinsics.checkNotNullParameter(xfd, "this$0");
                COUIRecyclerView cOUIRecyclerView = xfd.i;
                if (cOUIRecyclerView != null) {
                    qmi.c(cOUIRecyclerView);
                }
                m3c m3c = xfd.c;
                FragmentActivity fragmentActivity = m3c.b;
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    pkh pkh = new pkh("router://main/my_album_set_tab_fragment");
                    int i2 = R$id.base_fragment_container;
                    int[] iArr = BaseFragment.B;
                    FragmentActivity fragmentActivity2 = m3c.b;
                    Intrinsics.checkNotNull(fragmentActivity2, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
                    i58.e(supportFragmentManager, 1, i2, pkh, null, null, null, (uaa) fragmentActivity2, true, iArr, 0, 568);
                    return;
                }
                return;
            case 2:
                RestrictWatermarkGuideDialogBuilder restrictWatermarkGuideDialogBuilder = (RestrictWatermarkGuideDialogBuilder) obj;
                int i3 = RestrictWatermarkGuideDialogBuilder.h;
                Intrinsics.checkNotNullParameter(restrictWatermarkGuideDialogBuilder, "this$0");
                if (!e8k.g() && (alertDialog = restrictWatermarkGuideDialogBuilder.c) != null) {
                    if (alertDialog.isShowing()) {
                        alertDialog2 = alertDialog;
                    }
                    if (alertDialog2 != null) {
                        alertDialog2.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                or2 or2 = (or2) obj;
                Intrinsics.checkNotNullParameter(or2, "this$0");
                FragmentActivity activity = or2.f8175a.w1().getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
            default:
                MemoriesActivity memoriesActivity = (MemoriesActivity) obj;
                int i4 = MemoriesActivity.s0;
                memoriesActivity.getClass();
                kg8.e("MemoriesActivity", "Back.onClick", null);
                memoriesActivity.finish();
                return;
        }
    }
}
