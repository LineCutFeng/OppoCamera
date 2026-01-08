package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ap6 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2018a;
    public final /* synthetic */ ym6 b;

    public /* synthetic */ ap6(ym6 ym6, int i) {
        this.f2018a = i;
        this.b = ym6;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f2018a;
        ym6 ym6 = this.b;
        switch (i2) {
            case 0:
                cp6 cp6 = (cp6) ym6;
                Intrinsics.checkNotNullParameter(cp6, "this$0");
                kg8.i("EditorPrivacyWatermarkState", ep6.INSTANCE, 2);
                cp6.Y(false);
                return;
            default:
                ym6.U();
                return;
        }
    }
}
