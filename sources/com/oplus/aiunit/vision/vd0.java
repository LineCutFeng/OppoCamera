package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.olivesdk.util.GLog;
import kotlin.jvm.JvmStatic;

/* compiled from: AlbumCardListUtils.kt */
/* loaded from: classes8.dex */
public final class vd0 {
    @JvmStatic
    public static final int a(int i, Context context) {
        if (context == null) {
            GLog.f14265a.a("AlbumCardListUtils", "getRecyclerViewEdge context is null ", (Throwable) null);
            return -1;
        } else if (i < context.getResources().getDimensionPixelSize(R$dimen.face_album_set_medium_width)) {
            return 4;
        } else {
            if (i < context.getResources().getDimensionPixelSize(R$dimen.face_album_set_max_width)) {
                return 6;
            }
            return 8;
        }
    }

    @JvmStatic
    public static final int b(int i, Context context) {
        if (context == null) {
            GLog.f14265a.a("AlbumCardListUtils", "getRecyclerViewEdge context is null ", (Throwable) null);
            return -1;
        } else if (i < context.getResources().getDimensionPixelSize(R$dimen.card_album_list_two_span_width)) {
            return 2;
        } else {
            if (i < context.getResources().getDimensionPixelSize(R$dimen.card_album_list_three_span_width)) {
                return 3;
            }
            if (i < context.getResources().getDimensionPixelSize(R$dimen.card_album_list_four_span_width)) {
                return 4;
            }
            return 5;
        }
    }

    public static int c(int i) {
        if (ikn.b(i, 4)) {
            return 5;
        }
        if (ikn.b(i, 16)) {
            return 4;
        }
        if (ikn.b(i, 2) || ikn.b(i, 64)) {
            return 3;
        }
        if (ikn.b(i, 8)) {
            return 2;
        }
        if (ikn.b(i, 1)) {
            return 1;
        }
        return 0;
    }
}
