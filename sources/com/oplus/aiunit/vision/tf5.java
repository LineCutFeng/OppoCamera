package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetailViewModeControl.kt */
/* loaded from: classes9.dex */
public final class tf5 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f10321a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final PanelContractEffectState f;

    public tf5(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, PanelContractEffectState panelContractEffectState) {
        Intrinsics.checkNotNullParameter(panelContractEffectState, "panelContractEffectState");
        this.f10321a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = panelContractEffectState;
    }

    public final boolean equals(Object obj) {
        tf5 tf5;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof tf5) && this.f10321a == (tf5 = (tf5) obj).f10321a && this.b == tf5.b && this.c == tf5.c && this.d == tf5.d && this.e == tf5.e && this.f == tf5.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f10321a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "DetailsModeInfo(isUnderImmersionInteractive=" + this.f10321a + ", verticalStructure=" + this.b + ", isTabletLargeScreen=" + this.c + ", isFoldLargeScreen=" + this.d + ", hasVirtualKey=" + this.e + ", panelContractEffectState=" + this.f + ')';
    }
}
