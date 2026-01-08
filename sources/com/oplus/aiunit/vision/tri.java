package com.oplus.aiunit.vision;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Size;
import android.view.Choreographer;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.graphics.RenderQueue;
import com.google.android.material.appbar.COUICollapsableAppBarLayout;
import com.oplus.aiunit.vision.em8;
import com.oplus.aiunit.vision.jk6;
import com.oplus.aiunit.vision.vrf;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class tri implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10483a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tri(Object obj, int i) {
        this.f10483a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect;
        int i;
        boolean z = true;
        int i2 = this.f10483a;
        mc3 mc3 = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                RenderQueue.c((RenderQueue) obj);
                return;
            case 1:
                ((COUICollapsableAppBarLayout) obj).updateSubtitle();
                return;
            case 2:
                Function0 function0 = (Function0) obj;
                int i3 = x0m.b;
                Intrinsics.checkNotNullParameter(function0, "$tmp0");
                function0.invoke();
                return;
            case 3:
                ((ykd) obj).c = 0;
                Object obj2 = LongBgTaskQuotaManager.f13303a;
                LongBgTaskQuotaManager.d(zt4.f13129a, "NomediaScanner.startNomediaCheckTask post delayed");
                return;
            case 4:
                em8 em8 = (em8) obj;
                int i4 = em8.m;
                Intrinsics.checkNotNullParameter(em8, "this$0");
                kg8.c("GalleryPickerSurfaceController", 3, em8.q.INSTANCE);
                Choreographer choreographer = em8.i;
                if (choreographer != null) {
                    choreographer.removeFrameCallback(em8.k);
                }
                em8.j = false;
                return;
            case 5:
                es9 es9 = (es9) obj;
                int i5 = es9.m;
                Intrinsics.checkNotNullParameter(es9, "this$0");
                jna jna = es9.e;
                if (jna != null) {
                    jna.b();
                    return;
                }
                return;
            case 6:
                r86 r86 = (r86) obj;
                Object obj3 = r86.r0;
                if (r86.y()) {
                    rect = new Rect(0, 0, r86.b.r0().k().f14055a.f14056a.intValue(), r86.b.r0().k().b.f14056a.intValue());
                } else {
                    if (TextUtils.isEmpty(r86.z) || !PhotoEditorType.isPrivacyWatermarkEditor(r86.z)) {
                        z = false;
                    }
                    if (z || PhotoEditorType.isGroupPhotoEditor(r86.z)) {
                        RelativeLayout relativeLayout = r86.F.d;
                        vrf.b bVar = vrf.l;
                        bVar.getClass();
                        Rect b = vrf.b.b(relativeLayout);
                        zd6 i6 = r86.F.i();
                        bVar.getClass();
                        Intrinsics.checkNotNullParameter(b, "defaultDisplayRect");
                        Intrinsics.checkNotNullParameter(i6, "editorBaseState");
                        RectF D = i6.D(new RectF(b));
                        Intrinsics.checkNotNullExpressionValue(D, "onDisplayRectUpdated(...)");
                        rect = tue.a(D);
                    } else {
                        RelativeLayout relativeLayout2 = r86.F.d;
                        vrf.l.getClass();
                        rect = vrf.b.b(relativeLayout2);
                    }
                }
                r86.g0 = new jk6(r86.c, r86.f0, r86.d0, rect, new Size(r86.C.getWidth(), r86.C.getHeight()), r86.x());
                gia a2 = r86.n0.c.a();
                if (a2 != null) {
                    mc3 = a2.j();
                }
                if (mc3 instanceof mc3) {
                    jk6 jk6 = r86.g0;
                    jk6.getClass();
                    Intrinsics.checkNotNullParameter(mc3, "viewPosture");
                    jk6.e.d = mc3;
                }
                if (!r86.t()) {
                    ArgbEvaluator argbEvaluator = new ArgbEvaluator();
                    int i7 = wp4.d.f11805a;
                    if (r86.y()) {
                        i = wp4.d.f11805a;
                    } else {
                        i = wp4.d.b;
                    }
                    jk6 jk62 = r86.g0;
                    l86 l86 = new Function1(argbEvaluator, i7, i) { // from class: com.oplus.aiunit.vision.l86
                        public final /* synthetic */ ArgbEvaluator b;
                        public final /* synthetic */ int c;
                        public final /* synthetic */ int d;

                        {
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            r86 r862 = r86.this;
                            r862.getClass();
                            r862.f0.setBackgroundColor(((Integer) this.b.evaluate(((Float) obj4).floatValue(), Integer.valueOf(this.c), Integer.valueOf(this.d))).intValue());
                            return null;
                        }
                    };
                    if (!Intrinsics.areEqual(jk62.b, l86)) {
                        jk62.b = l86;
                        hk6 hk6 = jk62.e;
                        if (!Intrinsics.areEqual(hk6.c, l86)) {
                            hk6.c = l86;
                        }
                    }
                    jk6 jk63 = r86.g0;
                    m86 m86 = new Function0() { // from class: com.oplus.aiunit.vision.m86
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            r86 r862 = r86.this;
                            r862.O.O(false);
                            kg8.d("EditablePhotoPage", "[startEnterAnimation] animation is started");
                            View view = r862.e0;
                            if (view == null) {
                                return null;
                            }
                            view.setAlpha(0.0f);
                            return null;
                        }
                    };
                    pn4 pn4 = new pn4(r86, 2);
                    if (jk63.h == jk6.a.INIT) {
                        jk63.e.a(jk63.f, new kk6(jk63, m86), new lk6(jk63, pn4));
                        return;
                    }
                    return;
                }
                ClipBoundTransitionView clipBoundTransitionView = r86.f0;
                if (clipBoundTransitionView != null) {
                    clipBoundTransitionView.setVisibility(4);
                    return;
                }
                return;
            case 7:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                Intrinsics.checkNotNullParameter(valueAnimator, "$this_cancelAnimation");
                valueAnimator.cancel();
                return;
            case 8:
                no6 no6 = (no6) obj;
                so6 so6 = no6.u;
                Uri uri = no6.b.t;
                so6.getClass();
                BuildersKt.launch(y41.f12395a, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new oo6(so6, uri, null));
                return;
            case 9:
                TimelineTabFragment timelineTabFragment = (TimelineTabFragment) obj;
                int i8 = TimelineTabFragment.W1;
                Intrinsics.checkNotNullParameter(timelineTabFragment, "this$0");
                TimelineFrameLayout timelineFrameLayout = timelineTabFragment.i1;
                if (timelineFrameLayout != null) {
                    timelineFrameLayout.v(false, true, true);
                    timelineTabFragment.F4();
                }
                timelineTabFragment.J4().a();
                timelineTabFragment.K4().a();
                return;
            default:
                CpuFrequencyManager.Action action = muc.k;
                ((muc) obj).a();
                return;
        }
    }
}
