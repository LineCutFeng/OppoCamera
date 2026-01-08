package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.photoeditor.R$dimen;

/* compiled from: GLWidgetSpec.java */
/* loaded from: classes10.dex */
public final class jg8 {

    /* renamed from: a  reason: collision with root package name */
    public final int f5886a;
    public final int b;
    public final int c;
    public final int d;
    public int e;
    public final int f;
    public final int g;

    public jg8(Context context) {
        Resources resources = context.getResources();
        int i = resources.getDisplayMetrics().widthPixels;
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_container_height);
        this.c = resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_photo_page_land_height);
        this.d = resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_photo_page_height);
        this.e = dimensionPixelSize;
        this.f = resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_container_lr_padding);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_item_max_icon_size);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_item_max_width);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_item_top_drawable_padding);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_item_left_drawable_padding);
        this.f5886a = resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_item_left_padding);
        this.b = resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_item_top_padding);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_item_double_lines_top_padding);
        this.g = resources.getDimensionPixelSize(R$dimen.picture3d_gl_split_menu_item_bottom_padding);
    }
}
