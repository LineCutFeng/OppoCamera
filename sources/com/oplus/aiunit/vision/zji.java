package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import com.oplus.aiunit.vision.yji;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class zji implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13027a;
    public final /* synthetic */ Context b;

    public /* synthetic */ zji(Context context, int i) {
        this.f13027a = i;
        this.b = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f13027a;
        Context context = this.b;
        switch (i2) {
            case 0:
                yji.c.invokeSuspend$lambda$0(context, dialogInterface, i);
                return;
            default:
                wcl.d(context);
                return;
        }
    }
}
