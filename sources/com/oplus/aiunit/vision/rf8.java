package com.oplus.aiunit.vision;

import android.view.View;
import androidx.graphics.opengl.GLRenderer;
import androidx.preference.R;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.gallery.settingpage.R$id;
import com.oplus.gallery.settingpage.SettingsAboutActivity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class rf8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9446a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rf8(int i, Object obj, Object obj2) {
        this.f9446a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        View view;
        int i2 = this.f9446a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                GLRenderer.requestRender$lambda$2((Function1) obj2, (GLRenderer.RenderTarget) obj);
                return;
            case 1:
                SettingsAboutActivity.SettingsAboutFragment settingsAboutFragment = (SettingsAboutActivity.SettingsAboutFragment) obj2;
                View view2 = (View) obj;
                int i3 = SettingsAboutActivity.SettingsAboutFragment.l;
                Intrinsics.checkNotNullParameter(settingsAboutFragment, "this$0");
                Intrinsics.checkNotNullParameter(view2, "$view");
                settingsAboutFragment.getClass();
                RecyclerView recyclerView = (RecyclerView) view2.findViewById(R.id.recycler_view);
                if (recyclerView != null) {
                    i = recyclerView.getChildCount();
                } else {
                    i = 0;
                }
                for (int i4 = 0; i4 < i; i4++) {
                    COUIRoundImageView cOUIRoundImageView = null;
                    if (recyclerView != null) {
                        view = recyclerView.getChildAt(i4);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        cOUIRoundImageView = (COUIRoundImageView) view.findViewById(R$id.about_app_icon);
                    }
                    if (cOUIRoundImageView != null) {
                        cOUIRoundImageView.setOnClickListener(new s84(settingsAboutFragment, 2));
                        return;
                    }
                }
                return;
            default:
                pq6 pq6 = (pq6) obj2;
                pi7 pi7 = (pi7) obj;
                Intrinsics.checkNotNullParameter(pq6, "this$0");
                Intrinsics.checkNotNullParameter(pi7, "$newTask");
                pi7.i();
                pq6.m = pi7;
                return;
        }
    }
}
