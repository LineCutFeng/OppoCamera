package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecycleHeadViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class tki {

    /* renamed from: a  reason: collision with root package name */
    public final String f10395a;
    public final a b;
    public ViewGroup c;
    public COUIDefaultTopTips d;
    public View e;
    public final rki f = new rki(this, 0);
    public View g;
    public View h;

    /* compiled from: RecycleHeadViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a();

        void b();
    }

    public tki(String str, rji rji) {
        Intrinsics.checkNotNullParameter(str, "tipsText");
        Intrinsics.checkNotNullParameter(rji, "listener");
        this.f10395a = str;
        this.b = rji;
    }

    public final void a(COUIDefaultTopTips cOUIDefaultTopTips) {
        this.d = cOUIDefaultTopTips;
        if (cOUIDefaultTopTips != null) {
            cOUIDefaultTopTips.setCardBackgroundColor(cOUIDefaultTopTips.getContext().getColor(R$color.common_card_background_color));
            this.e = null;
            rki rki = this.f;
            cOUIDefaultTopTips.removeOnLayoutChangeListener(rki);
            cOUIDefaultTopTips.addOnLayoutChangeListener(rki);
        }
    }

    public final void b(COUIDefaultTopTips cOUIDefaultTopTips) {
        if (cOUIDefaultTopTips != null) {
            cOUIDefaultTopTips.setStartIcon(ResourcesCompat.getDrawable(cOUIDefaultTopTips.getResources(), R$drawable.recycle_password_button, cOUIDefaultTopTips.getContext().getTheme()));
            cOUIDefaultTopTips.setTipsText(this.f10395a);
            cOUIDefaultTopTips.setPositiveButton(cOUIDefaultTopTips.getContext().getResources().getString(R$string.main_settings));
            cOUIDefaultTopTips.setPositiveButtonListener(new zlk(this, 2));
            cOUIDefaultTopTips.setNegativeButton(cOUIDefaultTopTips.getContext().getResources().getString(R$string.main_network_tip_ignore));
            cOUIDefaultTopTips.setNegativeButtonListener(new amk(this, 2));
        }
    }
}
