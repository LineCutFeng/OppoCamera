package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: DragHelper.kt */
/* loaded from: classes8.dex */
public final class zu5 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f13140a = CollectionsKt.listOf(z1l.f12809a.toString());

    @JvmStatic
    public static final boolean a(int i, Context context) {
        boolean z;
        if (context == null) {
            return true;
        }
        if (i <= 99) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        String quantityString = context.getResources().getQuantityString(R$plurals.common_drag_select_count_limit_plurals, 99, 99);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        kim.d(quantityString);
        return false;
    }

    public static void b(FragmentActivity fragmentActivity, Lifecycle lifecycle, List list, Function1 function1) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(list, "selectedItems");
        if (fragmentActivity != null) {
            kg8.e("DragHelper", "[downloadOriginalPhoto] Execute file process task", null);
            yv7 yv7 = new yv7(fragmentActivity, list, new yu5(fragmentActivity, function1, list), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_SHARE);
            yv7.a();
            mp1 b = yv7.b();
            if (b != null) {
                wv7.c(b);
                Intrinsics.checkNotNullParameter(b, "<this>");
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b));
            }
        }
    }

    @JvmStatic
    public static final int c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return w2n.a((float) ogj.g, ((float) 2) * 0.0f, context.getResources().getDimension(R$dimen.base_album_fragment_item_view_horizontal_gap), RangesKt.rangeTo(context.getResources().getDimension(R$dimen.base_album_list_min_item_width), context.getResources().getDimension(R$dimen.base_album_list_max_item_width))).f11537a;
    }
}
