package com.oplus.aiunit.vision;

import android.content.res.Resources;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.R$dimen;

/* compiled from: GLWidgetSpec.java */
/* loaded from: classes10.dex */
public final class ig8 {

    /* renamed from: a  reason: collision with root package name */
    public final int f5480a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public int f;
    public int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;

    public ig8(BaseActivity baseActivity) {
        Resources resources = baseActivity.getResources();
        this.i = resources.getDisplayMetrics().widthPixels;
        this.f = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_menu_items_left_margin);
        this.g = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_menu_items_right_margin);
        this.h = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_menu_items_margin_side_lr_in_landscape_mode);
        this.k = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_menu_items_default_top_padding);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_default_top_padding);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_multi_window_top_padding);
        this.j = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_menu_items_default_height);
        this.m = resources.getDimensionPixelSize(R$dimen.picture3d_photo_title_adjustment);
        this.l = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_menu_items_default_top_margin);
        this.f5480a = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_menu_item_spacing);
        this.c = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_title_max_width);
        this.b = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_back_title_lr_padding);
        this.d = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_title_padding);
        this.e = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_title_margin_top);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_sub_title_margin_top);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_split_width);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_split_height);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_split_l_padding);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_bottom_divider_margin_left);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_menu_item_text_padding);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_menu_item_max_width);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_menu_item_min_width);
    }
}
