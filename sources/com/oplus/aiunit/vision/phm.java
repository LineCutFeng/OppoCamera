package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import androidx.core.graphics.drawable.DrawableCompat;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TintFilterElement.kt */
/* loaded from: classes8.dex */
public final class phm extends bz1 {
    public final MenuItem l;
    public final float m;
    public final boolean n;
    public final int o;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public phm(Context context, MenuItem menuItem, gnb gnb, boolean z, Function0 function0) {
        super(gnb);
        float f;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(menuItem, "filterMenuItem");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        Intrinsics.checkNotNullParameter(function0, "isFiltered");
        this.l = menuItem;
        boolean isNightMode = COUIDarkModeUtil.isNightMode(context);
        if (z) {
            f = 0.5f;
        } else {
            f = this.c;
        }
        this.m = f;
        if (((Boolean) function0.invoke()).booleanValue() || isNightMode) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.n = z2;
        this.o = bz1.j.getValue().intValue();
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final float b() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final boolean c() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final int h() {
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final void j(int i) {
        Drawable icon = this.l.getIcon();
        if (icon != null) {
            Intrinsics.checkNotNullParameter(icon, "<this>");
            DrawableCompat.setTint(icon, i);
        }
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final void k(int i) {
        Drawable icon = this.l.getIcon();
        if (icon != null) {
            Intrinsics.checkNotNullParameter(icon, "<this>");
            DrawableCompat.setTint(icon, i);
        }
    }
}
