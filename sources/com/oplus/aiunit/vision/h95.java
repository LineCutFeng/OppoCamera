package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.lpf;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: DecorationViewsContract.kt */
/* loaded from: classes9.dex */
public final class h95 implements tga {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<PanelContractEffectState, Unit> f4975a;
    public final Function0<Boolean> b;
    public final Function0<Boolean> c;
    public final Lazy d = LazyKt.lazy(new g95(this));
    public float e;

    public h95(lpf.j.e eVar, lpf.j.f fVar, lpf.j.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "onEffectStateChangeListener");
        Intrinsics.checkNotNullParameter(eVar, "hasFocusGetter");
        Intrinsics.checkNotNullParameter(fVar, "isInDetailsModeGetter");
        this.f4975a = dVar;
        this.b = eVar;
        this.c = fVar;
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
    }

    @Override // com.oplus.aiunit.vision.uga
    public final void b(DetailsTransitionController.DisplayState displayState) {
        Intrinsics.checkNotNullParameter(displayState, "state");
        Intrinsics.checkNotNullParameter(displayState, "state");
    }

    @Override // com.oplus.aiunit.vision.zga
    public final void c(float f, float f2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean booleanValue = this.b.invoke().booleanValue();
        Lazy lazy = this.d;
        boolean z10 = true;
        if (!booleanValue) {
            float coerceIn = RangesKt.coerceIn(this.e, 0.0f, 1.0f);
            if (tgc.c(coerceIn, 0.0f, 0.001f) || tgc.c(coerceIn, 1.0f, 0.001f)) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9) {
                ((n6i) lazy.getValue()).c = f2;
                n6i n6i = (n6i) lazy.getValue();
                n6i.f7459a = false;
                n6i.b = false;
                return;
            }
        }
        int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            z2 = this.c.invoke().booleanValue();
        } else {
            z2 = false;
        }
        n6i n6i2 = (n6i) lazy.getValue();
        n6i2.getClass();
        if (z2) {
            if (i == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z7) {
                if (n6i2.c == 0.0f) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z8) {
                    n6i2.c = Float.MAX_VALUE;
                    kg8.c("ProgressEffectController", 3, m6i.INSTANCE);
                }
            }
        }
        if (this.e == f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (((n6i) lazy.getValue()).c == f2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                return;
            }
        }
        this.e = f;
        n6i n6i3 = (n6i) lazy.getValue();
        float f3 = n6i3.c;
        if (f2 > f3) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!n6i3.b) {
            Lazy lazy2 = n6i3.e;
            if (z4) {
                if (f3 <= ((float) ((Number) lazy2.getValue()).intValue()) && f2 > ((float) ((Number) lazy2.getValue()).intValue()) && !n6i3.f7459a) {
                    n6i3.f7459a = true;
                    Function1<? super PanelContractEffectState, Unit> function1 = n6i3.d;
                    if (function1 != null) {
                        function1.invoke(PanelContractEffectState.EXPAND_EFFECT_STARTED);
                    }
                    kg8.c("ProgressEffectController", 3, p6i.INSTANCE);
                }
            } else if (n6i3.f7459a && f2 <= ((float) ((Number) lazy2.getValue()).intValue()) && n6i3.f7459a) {
                n6i3.f7459a = false;
                Function1<? super PanelContractEffectState, Unit> function12 = n6i3.d;
                if (function12 != null) {
                    function12.invoke(PanelContractEffectState.EXPAND_EFFECT_STOPPED);
                }
                kg8.c("ProgressEffectController", 3, r6i.INSTANCE);
            }
        }
        if (!n6i3.f7459a) {
            Lazy lazy3 = n6i3.f;
            if (!z4) {
                if (n6i3.c >= ((float) ((Number) lazy3.getValue()).intValue()) && f2 < ((float) ((Number) lazy3.getValue()).intValue()) && !n6i3.b) {
                    n6i3.b = true;
                    Function1<? super PanelContractEffectState, Unit> function13 = n6i3.d;
                    if (function13 != null) {
                        function13.invoke(PanelContractEffectState.COLLAPSE_EFFECT_STARTED);
                    }
                    kg8.c("ProgressEffectController", 3, o6i.INSTANCE);
                }
            } else if (n6i3.b && f2 >= ((float) ((Number) lazy3.getValue()).intValue()) && n6i3.b) {
                n6i3.b = false;
                Function1<? super PanelContractEffectState, Unit> function14 = n6i3.d;
                if (function14 != null) {
                    function14.invoke(PanelContractEffectState.COLLAPSE_EFFECT_STOPPED);
                }
                kg8.c("ProgressEffectController", 3, q6i.INSTANCE);
            }
        }
        n6i3.c = f2;
        float coerceIn2 = RangesKt.coerceIn(f, 0.0f, 1.0f);
        if (coerceIn2 == 0.0f) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            if (coerceIn2 != 1.0f) {
                z10 = false;
            }
            if (!z10) {
                return;
            }
        }
        n6i3.f7459a = false;
        n6i3.b = false;
    }

    public final String toString() {
        return "DecorationViewsContract@" + hashCode();
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void d() {
    }

    @Override // com.oplus.aiunit.vision.xga
    public final void f() {
    }

    @Override // com.oplus.aiunit.vision.xga
    public final void g() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void h() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void i() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void j() {
    }

    @Override // com.oplus.aiunit.vision.wga
    public final void k() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void l() {
    }

    @Override // com.oplus.aiunit.vision.zga
    public final void e(int i, int i2) {
    }
}
