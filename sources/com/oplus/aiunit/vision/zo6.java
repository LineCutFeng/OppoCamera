package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class zo6 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13075a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zo6(Object obj, int i) {
        this.f13075a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f13075a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                cp6 cp6 = (cp6) obj;
                Intrinsics.checkNotNullParameter(cp6, "this$0");
                kg8.i("EditorPrivacyWatermarkState", dp6.INSTANCE, 2);
                cp6.Y(true);
                return;
            default:
                VideoEditorSendActivity videoEditorSendActivity = (VideoEditorSendActivity) obj;
                int i3 = VideoEditorSendActivity.n0;
                videoEditorSendActivity.r0();
                mu8 mu8 = videoEditorSendActivity.Q;
                if (mu8 != null) {
                    mu8.M3();
                }
                videoEditorSendActivity.U.removeMessages(2);
                videoEditorSendActivity.U.sendEmptyMessageDelayed(2, 100);
                return;
        }
    }
}
