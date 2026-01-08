package com.oplus.aiunit.vision;

import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.coloros.gallery3d.app.manager.AppModule;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.darkmode.COUIDarkModeHelper;
import com.google.common.util.concurrent.ClosingFuture;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator$SyncStateInfoBroadcastPendingAction$pendingActionReceiver$1;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairSection;
import com.oplus.gallery.pictureeditorpage.app.border.caption.CaptionTextView;
import com.oplus.gallery.videoeditorpage.video.business.caption.CaptionInputDialogFragment;
import com.oplus.tbl.exoplayer2.offline.DownloadHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class d41 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3108a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d41(Object obj, int i) {
        this.f3108a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InputMethodManager inputMethodManager;
        boolean z;
        WindowManager.LayoutParams attributes;
        int i = this.f3108a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AppModule appModule = (AppModule) obj;
                Intrinsics.checkNotNullParameter(appModule, "this$0");
                COUIDarkModeHelper.getInstance().attach(appModule.f15340a);
                return;
            case 1:
                ClosingFuture.a((AutoCloseable) obj);
                return;
            case 2:
                BaseListFragment baseListFragment = (BaseListFragment) obj;
                KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
                Intrinsics.checkNotNullParameter(baseListFragment, "this$0");
                baseListFragment.w4(true);
                return;
            case 3:
                lin lin = (lin) obj;
                Intrinsics.checkNotNullParameter(lin, "this$0");
                lin.d.a();
                return;
            case 4:
                SyncStateInfoCreator.SyncStateInfoBroadcastPendingAction syncStateInfoBroadcastPendingAction = (SyncStateInfoCreator.SyncStateInfoBroadcastPendingAction) obj;
                int i2 = SyncStateInfoCreator$SyncStateInfoBroadcastPendingAction$pendingActionReceiver$1.b;
                Intrinsics.checkNotNullParameter(syncStateInfoBroadcastPendingAction, "this$0");
                syncStateInfoBroadcastPendingAction.a(syncStateInfoBroadcastPendingAction.c);
                return;
            case 5:
                PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = (PhotoBrightenSectionCompatLHDR) obj;
                COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
                Intrinsics.checkNotNullParameter(photoBrightenSectionCompatLHDR, "this$0");
                photoBrightenSectionCompatLHDR.j0("default");
                return;
            case 6:
                pjf pjf = (pjf) obj;
                Intrinsics.checkNotNullParameter(pjf, "this$0");
                vz5<TD> vz5 = pjf.b;
                synchronized (vz5) {
                    kg8.c("DynamicPriorityRateLimiter", 3, d06.INSTANCE);
                    vz5.d = true;
                    vz5.c();
                }
                return;
            case 7:
                AiCompositionSection aiCompositionSection = (AiCompositionSection) obj;
                doj doj = AiCompositionSection.Q;
                Intrinsics.checkNotNullParameter(aiCompositionSection, "this$0");
                aiCompositionSection.y0();
                aiCompositionSection.z0();
                return;
            case 8:
                AIRepairSection aIRepairSection = (AIRepairSection) obj;
                doj doj2 = AIRepairSection.y;
                Intrinsics.checkNotNullParameter(aIRepairSection, "this$0");
                aIRepairSection.A0();
                return;
            case 9:
                c03 c03 = (c03) obj;
                Intrinsics.checkNotNullParameter(c03, "this$0");
                c03.j();
                return;
            case 10:
                CaptionTextView captionTextView = (CaptionTextView) obj;
                int i3 = CaptionTextView.w;
                Intrinsics.checkNotNullParameter(captionTextView, "this$0");
                captionTextView.v = true;
                CaptionTextView.u(captionTextView, 3);
                return;
            case 11:
                CaptionInputDialogFragment captionInputDialogFragment = (CaptionInputDialogFragment) obj;
                int i4 = CaptionInputDialogFragment.B;
                Intrinsics.checkNotNullParameter(captionInputDialogFragment, "this$0");
                FragmentActivity activity = captionInputDialogFragment.getActivity();
                if (activity != null && !activity.isFinishing()) {
                    Window window = activity.getWindow();
                    if (window == null || (attributes = window.getAttributes()) == null || attributes.softInputMode != 4) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        return;
                    }
                }
                EditText editText = captionInputDialogFragment.k;
                if (editText != null && (inputMethodManager = captionInputDialogFragment.i) != null) {
                    inputMethodManager.showSoftInput(editText, 1);
                    return;
                }
                return;
            default:
                ((DownloadHelper) obj).lambda$onMediaPrepared$4();
                return;
        }
    }
}
