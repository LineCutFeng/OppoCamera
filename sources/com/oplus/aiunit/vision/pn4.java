package com.oplus.aiunit.vision;

import android.view.View;
import androidx.activity.ComponentActivity;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class pn4 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8575a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pn4(Object obj, int i) {
        this.f8575a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f8575a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((ComponentActivity) obj).lambda$new$0();
            case 1:
                return sn4.a("getAllImageForOcrScanFromLocalMedia fail, e:", (Exception) obj);
            default:
                r86 r86 = (r86) obj;
                r86.O.O(true);
                kg8.e("EditablePhotoPage", "[startEnterAnimation] animation is finished", null);
                r86.n0.c();
                ClipBoundTransitionView clipBoundTransitionView = r86.f0;
                if (clipBoundTransitionView != null) {
                    clipBoundTransitionView.setVisibility(4);
                }
                View view = r86.e0;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
                gia a2 = r86.n0.c.a();
                if (a2 != null) {
                    a2.b();
                }
                return null;
        }
    }
}
