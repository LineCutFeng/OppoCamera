package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.aiunit.vision.z2h;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuRemoveFromWidgetListActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuRemoveFromWidgetListActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuRemoveFromWidgetListActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuRemoveFromWidgetListActionRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
/* loaded from: classes8.dex */
public final class rcg extends j3g {
    public final BottomMenuHelper k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rcg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity, BottomMenuHelper bottomMenuHelper) {
        super("PhotoMenuRemoveFromWidgetListActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(bottomMenuHelper, "bottomMenuHelper");
        this.k = bottomMenuHelper;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        z2h.a value = ((z2h) this.c.X().a(z2h.class)).d.getValue();
        if (value == null) {
            kg8.K("PhotoMenuRemoveFromWidgetListActionRule", "[execute] widgetState is null", null);
            function0.invoke();
            return;
        }
        List listOf = CollectionsKt.listOf(qlc.b);
        TrackCallerEntry h = h();
        qcg qcg = new qcg(function0);
        this.k.getClass();
        BottomMenuHelper.W(listOf, value.e, h, qcg);
        ExtraMap extraMap = new ExtraMap();
        extraMap.putString("widget_mode", value.d);
        Unit unit = Unit.INSTANCE;
        j3g.p(this, "27", extraMap, null, 4);
    }
}
