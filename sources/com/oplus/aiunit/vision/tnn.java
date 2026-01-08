package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.framework.abilities.videoedit.data.VideoRatio;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class tnn implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vnn f10439a;

    public /* synthetic */ tnn(vnn vnn) {
        this.f10439a = vnn;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        vnn vnn = this.f10439a;
        Intrinsics.checkNotNullParameter(vnn, "this$0");
        if (i != i5 || i3 != i7 || i2 != i6 || i4 != i8) {
            kg8.b("WallpaperInvoker", 3, "[layoutChange] liveWindow");
            ch6 ch6 = vnn.b;
            vnn.f11352a.runOnUiThread(new unn(new VideoRatio(ch6.i, ch6.j), i3 - i, i4 - i2, vnn));
        }
    }
}
