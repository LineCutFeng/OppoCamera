package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class eb2 implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomMenuHelper f3610a;

    public /* synthetic */ eb2(BottomMenuHelper bottomMenuHelper) {
        this.f3610a = bottomMenuHelper;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return BottomMenuHelper.d0.invoke$lambda$1(this.f3610a, dialogInterface, i, keyEvent);
    }
}
