package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Config.java */
/* loaded from: classes10.dex */
public final class wp4 {

    /* compiled from: Config.java */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final boolean f11802a = fo7.h("debug.editor.click", false);
    }

    /* compiled from: Config.java */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f11803a;
        public static final int b;
        public static final int c;
        public static final int d;
        public static int e;
        public static int f;

        static {
            int i;
            int i2;
            boolean c2 = bq4.c("feature_is_open_edit_25M_level", false);
            int i3 = 2048;
            if (c2) {
                i = 6656;
            } else if (v1c.b()) {
                i = 2048;
            } else {
                i = 4096;
            }
            f11803a = fo7.j("debug.editor.limit", i);
            if (!c2 && v1c.b()) {
                i2 = 2048;
            } else {
                i2 = 4096;
            }
            b = fo7.j("debug.editor.output.limit", i2);
            c = fo7.j("debug.editor.output.16K.limit", 16384);
            if (c2 || !v1c.b()) {
                i3 = 4096;
            }
            d = fo7.j("debug.editor.preview.limit", i3);
            e = 0;
            f = 0;
        }
    }

    /* compiled from: Config.java */
    /* loaded from: classes10.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public static final int f11804a = fo7.j("debug.editor.preview", VideoUtils.VIDEO_RESOLUTION_1440);
        public static int b = 2160;
    }

    /* compiled from: Config.java */
    /* loaded from: classes10.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public static int f11805a = -16777216;
        public static int b = -16777216;
        public static int c = 0;
        public static float d = 0.0f;
        public static float e = 0.0f;
        public static int f = 0;
        public static boolean g = false;

        public static int a() {
            if (c == 0) {
                Intrinsics.checkNotNullParameter("local_gl_max_texture_size", "configId");
                c = bq4.f("local_gl_max_texture_size", 0);
            }
            return c;
        }

        public static void b(Context context) {
            int i;
            if (!g && context != null) {
                Resources resources = context.getResources();
                if (resources != null) {
                    d = (float) resources.getDimensionPixelSize(R$dimen.picture3d_rotate_clip_frame_line_scale_min_width);
                    e = (float) resources.getDimensionPixelSize(R$dimen.picture3d_rotate_clip_frame_line_scale_min_height);
                    f = resources.getDimensionPixelSize(R$dimen.picture3d_photoview_display_rect_clip_horizontal_margin);
                }
                int i2 = m8h.f7080a;
                if (ps7.f()) {
                    i = R$color.picture3d_editor_background_gray;
                } else {
                    i = com.oplus.gallery.basebiz.R$color.picture3d_editor_background_normal;
                }
                f11805a = context.getColor(i);
                b = context.getColor(R$color.picture3d_editor_background_editable);
                g = true;
            }
        }
    }

    public static void a(Context context) {
        Point point = new Point();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getRealSize(point);
        }
        int i = point.x;
        int i2 = point.y;
        b.f = i;
        b.e = i2 * 36;
        int i3 = c.f11804a;
        int min = Math.min(i, i2);
        int i4 = 720;
        if (min > 720) {
            i4 = 2160;
        }
        c.b = i4;
    }
}
