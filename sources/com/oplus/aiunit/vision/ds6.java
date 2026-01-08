package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import com.oplus.aiunit.vision.au;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ds6 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3396a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ds6(Object obj, int i) {
        this.f3396a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f3396a;
        Object obj = this.b;
        switch (i) {
            case 0:
                hs6 hs6 = (hs6) obj;
                boolean z = hs6.r;
                r86 r86 = hs6.g;
                if (z) {
                    for (fia fia : r86.n0.d.values()) {
                        fia.e();
                    }
                } else {
                    orf orf = r86.n0;
                    orf.getClass();
                    Bundle bundle = new Bundle();
                    for (fia fia2 : orf.d.values()) {
                        fia2.g(bundle);
                    }
                    Intent intent = new Intent();
                    intent.putExtra("is_cancel_from_edit", true);
                    intent.putExtras(bundle);
                    au.b bVar = r86.f;
                    if (bVar != null) {
                        bVar.b = -1;
                        bVar.c = intent;
                    }
                    for (fia fia3 : r86.n0.d.values()) {
                        fia3.a();
                    }
                }
                ClipBoundTransitionView clipBoundTransitionView = r86.f0;
                if (clipBoundTransitionView != null) {
                    clipBoundTransitionView.setVisibility(0);
                }
                ClipBoundTransitionView clipBoundTransitionView2 = r86.f0;
                if (clipBoundTransitionView2 == null) {
                    return null;
                }
                clipBoundTransitionView2.getViewTreeObserver().addOnDrawListener(new ViewTreeObserver.OnDrawListener() { // from class: com.oplus.aiunit.vision.n86
                    @Override // android.view.ViewTreeObserver.OnDrawListener
                    public final void onDraw() {
                        r86 r862 = r86.this;
                        r862.f0.post(new tji(r862, 7));
                    }
                });
                return null;
            default:
                CpuFrequencyManager.Action action = muc.k;
                return "[takeCover] currentCover=" + ((MediaInfo) obj) + ", sCurMemoriesInfo.mCover=" + muc.p.l;
        }
    }
}
