package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import com.coloros.gallery3d.app.tab.TabFragment;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.aiunit.vision.r0m;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: TabFragment.kt */
/* loaded from: classes5.dex */
public final class zql implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TabFragment f13105a;
    public final /* synthetic */ COUISegmentButtonLayout b;

    public zql(TabFragment tabFragment, COUISegmentButtonLayout cOUISegmentButtonLayout) {
        this.f13105a = tabFragment;
        this.b = cOUISegmentButtonLayout;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        int i = TabFragment.f1;
        TabFragment tabFragment = this.f13105a;
        if (tabFragment.e) {
            bgi.a(tabFragment.X1());
            tabFragment.e = false;
        }
        y41 y41 = y41.f12395a;
        MainCoroutineDispatcher main = Dispatchers.getMain();
        Intrinsics.checkNotNull(main, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext");
        ew4.d(y41, main, CoroutineStart.DEFAULT, new r0m.b(this) { // from class: com.oplus.aiunit.vision.yql
            public final /* synthetic */ zql b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.r0m.b
            public final Object a(r0m.c cVar) {
                COUISegmentButtonLayout cOUISegmentButtonLayout = COUISegmentButtonLayout.this;
                Intrinsics.checkNotNullParameter(cOUISegmentButtonLayout, "$segmentButton");
                zql zql = this.b;
                Intrinsics.checkNotNullParameter(zql, "this$0");
                cOUISegmentButtonLayout.getViewTreeObserver().removeOnDrawListener(zql);
                return null;
            }
        }, null, 8);
    }
}
