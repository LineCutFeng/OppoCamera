package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Rect;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLiveEditUIConfig.kt */
/* loaded from: classes10.dex */
public final class zod implements a {

    /* renamed from: a  reason: collision with root package name */
    public final AppUiResponder.b f13078a;

    public zod(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
        this.f13078a = bVar;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final cdj a() {
        return new cdj(1.0f, 1.0f);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final Rect b(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new Rect(0, 0, 0, resources.getDimensionPixelOffset(R$dimen.olive_edit_recommend_margin_bottom));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int c(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R$dimen.olive_edit_slow_motion_bar_bottom_margin);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int d(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R$dimen.olive_edit_preivew_area_container_margin_bottom_vertical);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int e(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R$dimen.olive_edit_slow_motion_seekbar_bottom_margin);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int f() {
        Rect rect = ogj.f8043a;
        return ogj.a(kw6.n(ogj.q(this.f13078a.f14055a.f14056a.intValue())));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int g(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R$dimen.olive_edit_recommend_view_size);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int h(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return ogj.a(kw6.l(ogj.q(this.f13078a.f14055a.f14056a.intValue()), false));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int i(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R$dimen.olive_edit_preivew_area_container_margin_bottom_vertical);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final AppUiResponder.b j() {
        return this.f13078a;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int k(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R$dimen.photoeditorpage_olive_seekbar_bottom_margin_vertical);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int l(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R$dimen.olive_edit_slow_motion_bar_bottom_margin_when_gone);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int m(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R$dimen.photoeditorpage_olive_three_tool_item_margin);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int n(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R$dimen.photoeditorpage_olive_vertical_space_small);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int o(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R$dimen.photoeditorpage_olive_vertical_space_normal);
    }
}
