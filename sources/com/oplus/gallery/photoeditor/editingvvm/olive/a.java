package com.oplus.gallery.photoeditor.editingvvm.olive;

import android.content.res.Resources;
import android.graphics.Rect;
import com.oplus.aiunit.vision.cdj;
import com.oplus.aiunit.vision.dod;
import com.oplus.aiunit.vision.eod;
import com.oplus.aiunit.vision.fod;
import com.oplus.aiunit.vision.izd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.zod;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLiveEditUIConfig.kt */
/* loaded from: classes10.dex */
public interface a {

    /* compiled from: OLiveEditUIConfig.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0935a {
        public static a a(AppUiResponder.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
            boolean booleanValue = bVar.h.f14056a.booleanValue();
            if (AppUiResponder.ScreenMode.LARGE != bVar.g.f14056a || booleanValue) {
                boolean t = kw6.t(bVar);
                WindowSizeForm.Companion.getClass();
                WindowSizeForm a2 = WindowSizeForm.a.a(bVar);
                if (a2 == WindowSizeForm.TABLET_LANDSCAPE) {
                    kg8.e("IOLiveEditViewUIConfig", "getOliveEditViewUIConfig, tablet landscape 平板横屏", null);
                    return new dod(bVar);
                } else if (WindowSizeForm.STANDARD_LANDSCAPE == a2 && !t) {
                    kg8.e("IOLiveEditViewUIConfig", "getOliveEditViewUIConfig, tablet portrait 平板竖屏", null);
                    return new fod(bVar);
                } else if (t) {
                    kg8.e("IOLiveEditViewUIConfig", "getOliveEditViewUIConfig, portrait 直板机横屏", null);
                    return new izd(bVar);
                } else {
                    kg8.e("IOLiveEditViewUIConfig", "getOliveEditViewUIConfig, portrait 直板机竖屏", null);
                    return new zod(bVar);
                }
            } else {
                kg8.e("IOLiveEditViewUIConfig", "getOliveEditViewUIConfig, unfold 折叠屏展开", null);
                return new eod(bVar);
            }
        }
    }

    cdj a();

    Rect b(Resources resources);

    int c(Resources resources);

    int d(Resources resources);

    int e(Resources resources);

    int f();

    int g(Resources resources);

    int h(Resources resources);

    int i(Resources resources);

    AppUiResponder.b j();

    int k(Resources resources);

    int l(Resources resources);

    int m(Resources resources);

    int n(Resources resources);

    int o(Resources resources);
}
