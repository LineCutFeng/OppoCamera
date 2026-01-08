package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CreateAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class nx4 extends Lambda implements Function1<z3j, Unit> {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ gx4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nx4(gx4 gx4, FragmentActivity fragmentActivity) {
        super(1);
        this.this$0 = gx4;
        this.$activity = fragmentActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(z3j z3j) {
        invoke(z3j);
        return Unit.INSTANCE;
    }

    public final void invoke(z3j z3j) {
        wtb wtb;
        Intrinsics.checkNotNullParameter(z3j, "resultEntry");
        gx4 gx4 = this.this$0;
        FragmentActivity fragmentActivity = this.$activity;
        gx4.getClass();
        int i = z3j.f12833a;
        if (i != 0) {
            if (i == 2) {
                String string = fragmentActivity.getResources().getString(R$string.base_copy_image_filter_failed_tip);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                kim.h(string);
            } else if (i == 4) {
                if (z3j.d > 0 && (wtb = gx4.q) != null) {
                    wtb.c(false);
                }
                if (z3j.f == StorageLimitHelper.State.NO_SPACE) {
                    gx4.r.b(fragmentActivity, z3j.i, z3j.j, StorageLimitHelper.Scene.CREATE_ALBUM);
                }
            } else if (i == 5) {
                String quantityString = fragmentActivity.getResources().getQuantityString(R$plurals.base_item_already_exist, z3j.h);
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                kim.h(quantityString);
            } else if (i == 6) {
                Resources resources = fragmentActivity.getResources();
                int i2 = R$plurals.base_copy_success_item;
                int i3 = z3j.b;
                String quantityString2 = resources.getQuantityString(i2, i3, Integer.valueOf(i3));
                Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
                kim.h(quantityString2);
            }
        } else if (gx4.l) {
            kim.g(R$string.base_copy_success);
        }
        gx4.n(this.this$0, z3j, "1");
    }
}
