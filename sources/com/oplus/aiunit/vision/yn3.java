package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class yn3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12623a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yn3(Object obj, int i) {
        this.f12623a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f12623a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Activity activity = (Activity) obj;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                do3.i(activity);
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                CloudSyncTrackHelper.s(2, 2);
                return;
            default:
                fe7 fe7 = (fe7) obj;
                Intrinsics.checkNotNullParameter(fe7, "this$0");
                he7 he7 = fe7.b;
                if (he7 != null) {
                    EditorActivity editorActivity = ((wa6) he7).f11616a;
                    AlertDialog alertDialog = editorActivity.d0.c;
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                    }
                    if (!editorActivity.C) {
                        editorActivity.finish();
                        editorActivity.x0(0);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
