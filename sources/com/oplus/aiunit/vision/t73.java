package com.oplus.aiunit.vision;

import android.app.Presentation;
import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CastPresentation.kt */
/* loaded from: classes9.dex */
public final class t73 extends Presentation {

    /* renamed from: a  reason: collision with root package name */
    public final s5a f10236a;
    public View b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t73(Context context, Display display, s5a s5a) {
        super(context, display);
        Intrinsics.checkNotNullParameter(context, "activityContext");
        Intrinsics.checkNotNullParameter(display, IndexProtocol.CONFIG_DISPLAY);
        Intrinsics.checkNotNullParameter(s5a, "customContent");
        this.f10236a = s5a;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        View decorView;
        super.onCreate(bundle);
        kg8.e("CastPresentation", "onCreate", null);
        Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            View d = this.f10236a.d(decorView);
            setContentView(d);
            this.b = d;
        }
    }

    @Override // android.app.Presentation, android.app.Dialog
    public final void onStop() {
        ViewParent viewParent;
        View view;
        super.onStop();
        ViewGroup viewGroup = null;
        kg8.e("CastPresentation", "onStop", null);
        View view2 = this.b;
        if (view2 != null) {
            viewParent = view2.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewParent;
        }
        if (viewGroup != null && (view = this.b) != null) {
            viewGroup.removeView(view);
        }
    }
}
