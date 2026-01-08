package com.oplus.aiunit.vision;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class hxg extends Lambda implements Function0<Boolean> {
    final /* synthetic */ PhotoItemViewData $itemViewData;
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hxg(vvg vvg, PhotoItemViewData photoItemViewData, t7l t7l) {
        super(0);
        this.this$0 = vvg;
        this.$itemViewData = photoItemViewData;
        this.$reply = t7l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        vvg vvg = this.this$0;
        PhotoItemViewData photoItemViewData = this.$itemViewData;
        t7l t7l = this.$reply;
        PhotoInputArgumentsViewModel.f value = vvg.b.J().g.getValue();
        Drawable drawable = value != null ? value.e : null;
        if (t7l.f10242a.i != null || drawable == null || (drawable instanceof ColorDrawable) || !Intrinsics.areEqual(value.c, photoItemViewData.c)) {
            kg8.i("PhotoSlotLoadingProxy", ewg.INSTANCE, 2);
        } else {
            kg8.P("PhotoSlotLoadingProxy", null, new fwg(photoItemViewData), 2);
            Job unused = BuildersKt__Builders_commonKt.launch$default(vvg.b, Dispatchers.getMain().getImmediate(), null, new gwg(vvg, t7l, drawable, photoItemViewData, null), 2, null);
        }
        return Boolean.TRUE;
    }
}
