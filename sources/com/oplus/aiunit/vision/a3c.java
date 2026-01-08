package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.coloros.gallery3d.app.MainActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a3c implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity f1772a;

    public /* synthetic */ a3c(MainActivity mainActivity) {
        this.f1772a = mainActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        boolean z = MainActivity.W;
        MainActivity mainActivity = this.f1772a;
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        mainActivity.O = null;
    }
}
