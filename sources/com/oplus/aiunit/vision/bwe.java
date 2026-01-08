package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.mwe;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class bwe implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2558a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bwe(Object obj, int i) {
        this.f2558a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f2558a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                mwe.c cVar = (mwe.c) obj;
                Intrinsics.checkNotNullParameter(cVar, "$positiveClick");
                cVar.b();
                return;
            default:
                Function0 function0 = (Function0) obj;
                Intrinsics.checkNotNullParameter(function0, "$negativeButtonClick");
                function0.invoke();
                return;
        }
    }
}
