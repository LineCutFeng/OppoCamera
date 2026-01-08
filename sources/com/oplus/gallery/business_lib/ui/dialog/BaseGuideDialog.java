package com.oplus.gallery.business_lib.ui.dialog;

import android.content.Context;
import androidx.annotation.StyleRes;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.dialog.base.GalleryBottomSheetDialog;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.uikit.responsiveui.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseGuideDialog.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/dialog/BaseGuideDialog;", "Lcom/oplus/gallery/foundation/ui/dialog/base/GalleryBottomSheetDialog;", "Lcom/oplus/gallery/foundation/uikit/responsiveui/c;", com.baidu.mapauto.auth.net.a.b, "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class BaseGuideDialog extends GalleryBottomSheetDialog implements c {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f13688a;

    /* compiled from: BaseGuideDialog.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void c();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGuideDialog(BaseActivity baseActivity, @StyleRes int i) {
        super(baseActivity, i);
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.f13688a = baseActivity;
        COUIThemeOverlay.getInstance().applyThemeOverlays(getContext());
        SystemBarController systemBarController = new SystemBarController(getWindow());
        systemBarController.q(!COUIDarkModeUtil.isNightMode(getContext()));
        systemBarController.y(getContext().getResources().getColor(R$color.common_navigation_bar_color, null));
        setCanceledOnTouchOutside(false);
        getBehavior().setDraggable(false);
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        if (bVar.b.b() || bVar.f14055a.b()) {
            g();
        }
    }

    public final AppUiResponder.b e() {
        return this.f13688a.k();
    }

    public final boolean f(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        if (bVar.e.f14056a.intValue() == 2) {
            return true;
        }
        return false;
    }

    public abstract void g();

    public final boolean h(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        if (f(bVar)) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!ogj.l(context) && !this.f13688a.isInMultiWindowMode()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BaseActivity baseActivity = this.f13688a;
        baseActivity.w(baseActivity, this);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStop() {
        super.onStop();
        this.f13688a.l(this);
    }

    @Override // com.oplus.gallery.foundation.ui.dialog.base.GalleryBottomSheetDialog, com.coui.appcompat.panel.COUIBottomSheetDialog, android.app.Dialog
    public final void show() {
        super.show();
        g();
    }
}
