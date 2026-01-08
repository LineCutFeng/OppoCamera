package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class eje implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3711a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eje(Object obj, int i) {
        this.f3711a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f3711a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) obj;
                Intrinsics.checkNotNullParameter(onClickListener, "$listener");
                Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
                onClickListener.onClick(dialogInterface, i);
                return;
            default:
                ((no6) obj).U();
                return;
        }
    }
}
