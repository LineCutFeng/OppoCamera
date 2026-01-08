package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.ay9;
import com.oplus.aiunit.vision.em8;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.tblplayer.IMediaPlayer;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class yd8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12508a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yd8(Object obj, int i) {
        this.f12508a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        COUIToolTips cOUIToolTips;
        int i = this.f12508a;
        Activity activity = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((Future) obj).cancel(false);
                return;
            case 1:
                ay9 ay9 = (ay9) obj;
                Intrinsics.checkNotNullParameter(ay9, "this$0");
                fw4.g(null, new ay9.g(ay9), 3);
                return;
            case 2:
                em8 em8 = (em8) obj;
                int i2 = em8.m;
                Intrinsics.checkNotNullParameter(em8, "this$0");
                em8.c();
                IMediaPlayer iMediaPlayer = em8.g;
                if (iMediaPlayer != null) {
                    iMediaPlayer.release();
                }
                kg8.c("GalleryPickerSurfaceController", 3, em8.h.INSTANCE);
                return;
            case 3:
                q4o q4o = (q4o) obj;
                int i3 = r4o.n;
                Intrinsics.checkNotNullParameter(q4o, "$event");
                q4o.f().invoke();
                return;
            default:
                ShareViewBinding shareViewBinding = (ShareViewBinding) obj;
                Intrinsics.checkNotNullParameter(shareViewBinding, "this$0");
                ConstraintLayout constraintLayout = shareViewBinding.d0;
                if (constraintLayout != null) {
                    context = constraintLayout.getContext();
                } else {
                    context = null;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                }
                if (activity != null && !shareViewBinding.d(activity) && (cOUIToolTips = shareViewBinding.e0) != null) {
                    cOUIToolTips.show(shareViewBinding.d0);
                    return;
                }
                return;
        }
    }
}
