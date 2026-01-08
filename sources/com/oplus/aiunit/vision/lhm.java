package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.R$drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TintBackElement.kt */
/* loaded from: classes8.dex */
public final class lhm extends bz1 {
    public final Activity l;
    public final float m;
    public final Drawable n;
    public final Drawable o;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lhm(Context context, FragmentActivity fragmentActivity, gnb gnb, boolean z) {
        super(gnb);
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        this.l = fragmentActivity;
        if (z) {
            f = 0.5f;
        } else {
            f = this.c;
        }
        this.m = f;
        this.n = AppCompatResources.getDrawable(context, R$drawable.base_menu_ic_back_arrow);
        this.o = AppCompatResources.getDrawable(context, R$drawable.base_menu_ic_back_arrow_sliding_up);
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final float b() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final void j(int i) {
        AppCompatActivity appCompatActivity;
        ActionBar supportActionBar;
        Activity activity = this.l;
        Drawable drawable = null;
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null && (supportActionBar = appCompatActivity.getSupportActionBar()) != null) {
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                drawable = wv5.e(drawable2, i);
            }
            supportActionBar.setHomeAsUpIndicator(drawable);
        }
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final void k(int i) {
        AppCompatActivity appCompatActivity;
        ActionBar supportActionBar;
        Activity activity = this.l;
        Drawable drawable = null;
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null && (supportActionBar = appCompatActivity.getSupportActionBar()) != null) {
            Drawable drawable2 = this.o;
            if (drawable2 != null) {
                drawable = wv5.e(drawable2, i);
            }
            supportActionBar.setHomeAsUpIndicator(drawable);
        }
    }
}
