package com.oplus.aiunit.vision;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import com.oplus.supertext.ostatic.R$id;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ToolbarHelper.kt */
/* loaded from: classes8.dex */
public final class yim {
    public static void a(BaseActivity baseActivity, boolean z, int i, COUIToolbar cOUIToolbar, AppBarLayout appBarLayout, Function1 function1, boolean z2) {
        Intrinsics.checkNotNullParameter(baseActivity, "<this>");
        Unit unit = (Unit) qi8.b("ToolbarHelper.setupToolbar", new wim(cOUIToolbar, baseActivity, appBarLayout, z2, z, function1, i));
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r9, boolean r10, int r11, com.coui.appcompat.toolbar.COUIToolbar r12, com.google.android.material.appbar.AppBarLayout r13, int r14) {
        /*
            r0 = r14 & 1
            r1 = 0
            if (r0 == 0) goto L_0x0007
            r3 = r1
            goto L_0x0008
        L_0x0007:
            r3 = r10
        L_0x0008:
            r10 = r14 & 2
            if (r10 == 0) goto L_0x000e
            r4 = r1
            goto L_0x000f
        L_0x000e:
            r4 = r11
        L_0x000f:
            r10 = r14 & 4
            r11 = 0
            if (r10 == 0) goto L_0x0026
            android.view.View r10 = r9.getView()
            if (r10 == 0) goto L_0x0024
            int r12 = com.oplus.supertext.ostatic.R$id.toolbar
            android.view.View r10 = r10.findViewById(r12)
            r12 = r10
            com.coui.appcompat.toolbar.COUIToolbar r12 = (com.coui.appcompat.toolbar.COUIToolbar) r12
            goto L_0x0026
        L_0x0024:
            r5 = r11
            goto L_0x0027
        L_0x0026:
            r5 = r12
        L_0x0027:
            r10 = r14 & 8
            if (r10 == 0) goto L_0x003d
            android.view.View r10 = r9.getView()
            if (r10 == 0) goto L_0x003b
            int r12 = com.oplus.gallery.basebiz.R$id.appbar_layout
            android.view.View r10 = r10.findViewById(r12)
            r13 = r10
            com.google.android.material.appbar.AppBarLayout r13 = (com.google.android.material.appbar.AppBarLayout) r13
            goto L_0x003d
        L_0x003b:
            r6 = r11
            goto L_0x003e
        L_0x003d:
            r6 = r13
        L_0x003e:
            r7 = 0
            r10 = r14 & 32
            r12 = 1
            if (r10 == 0) goto L_0x0046
            r8 = r1
            goto L_0x0047
        L_0x0046:
            r8 = r12
        L_0x0047:
            java.lang.String r10 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r10)
            r9.setHasOptionsMenu(r12)
            androidx.fragment.app.FragmentActivity r10 = r9.getActivity()
            boolean r12 = r10 instanceof com.oplus.gallery.basebiz.uikit.activity.BaseActivity
            if (r12 == 0) goto L_0x005b
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r10 = (com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r10
            r2 = r10
            goto L_0x005c
        L_0x005b:
            r2 = r11
        L_0x005c:
            if (r2 == 0) goto L_0x0065
            r9.getView()
            a(r2, r3, r4, r5, r6, r7, r8)
            goto L_0x006c
        L_0x0065:
            java.lang.String r9 = "ToolbarHelper"
            java.lang.String r10 = "Fragment.setupToolbar. Activity should extends AppCompatActivity."
            com.oplus.aiunit.vision.kg8.o(r9, r10, r11)
        L_0x006c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yim.b(com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, boolean, int, com.coui.appcompat.toolbar.COUIToolbar, com.google.android.material.appbar.AppBarLayout, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.oplus.aiunit.vision.xim] */
    public static void c(BaseFragment baseFragment, boolean z, int i, View view, boolean z2, SharedAlbumTimelineFragment.d dVar, int i2) {
        COUIToolbar cOUIToolbar;
        AppBarLayout appBarLayout;
        BaseActivity baseActivity;
        View view2;
        View view3;
        boolean z3 = false;
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) == 0 || (view3 = baseFragment.getView()) == null) {
            cOUIToolbar = null;
        } else {
            cOUIToolbar = (COUIToolbar) view3.findViewById(R$id.toolbar);
        }
        if ((i2 & 8) == 0 || (view2 = baseFragment.getView()) == null) {
            appBarLayout = null;
        } else {
            appBarLayout = (AppBarLayout) view2.findViewById(com.oplus.gallery.basebiz.R$id.appbar_layout);
        }
        if ((i2 & 32) == 0) {
            z3 = z2;
        }
        if ((i2 & 64) != 0) {
            dVar = null;
        }
        Intrinsics.checkNotNullParameter(baseFragment, "<this>");
        baseFragment.setHasOptionsMenu(true);
        FragmentActivity activity = baseFragment.getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            baseFragment.getView();
            Intrinsics.checkNotNullParameter(baseActivity, "<this>");
            if (dVar == null) {
                dVar = new xim(view);
            }
            a(baseActivity, z, i, cOUIToolbar, appBarLayout, dVar, z3);
            return;
        }
        kg8.o("ToolbarHelper", "Fragment.setupToolbarWithList. Activity should extends AppCompatActivity.", null);
    }
}
