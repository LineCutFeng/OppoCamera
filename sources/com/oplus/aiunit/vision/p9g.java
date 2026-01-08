package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.IdRes;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuFavoriteActionRule.kt */
/* loaded from: classes8.dex */
public final class p9g extends j3g {
    public final yrf k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p9g(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment) {
        super("PhotoMenuFavoriteActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.k = (yrf) photoViewModel.L().q.getValue();
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        String str;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        if (qlc.U()) {
            str = "6.1";
        } else {
            str = TrackHelper.VALUE_SOURCE_QQ_1;
        }
        Context context = null;
        j3g.p(this, str, null, new o9g(this), 2);
        boolean areEqual = Intrinsics.areEqual(f(), "/Local/FavoritesAlbum");
        yrf yrf = this.k;
        if (areEqual) {
            boolean a2 = yrf.a(qlc);
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            HashSet<String> hashSet = yrf.f12682a;
            if (a2) {
                String w = qlc.w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                Intrinsics.checkNotNullParameter(w, "mediaItemPath");
                hashSet.add(w);
            } else {
                Context context2 = zt4.f13129a;
                if (context2 != null) {
                    context = context2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                VibratorUtils.d(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, false);
                String w2 = qlc.w();
                Intrinsics.checkNotNullExpressionValue(w2, "getFilePath(...)");
                Intrinsics.checkNotNullParameter(w2, "mediaItemPath");
                hashSet.remove(w2);
            }
            String w3 = qlc.w();
            Intrinsics.checkNotNullExpressionValue(w3, "getFilePath(...)");
            Intrinsics.checkNotNullParameter(w3, "mediaItemPath");
            yrf.b.put(w3, Boolean.valueOf(!yrf.a(qlc)));
        } else {
            boolean a3 = yrf.a(qlc);
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            if (a3) {
                cqi cqi = new cqi();
                List<String> listOf = CollectionsKt.listOf(qlc.w());
                Intrinsics.checkNotNullParameter(listOf, "filePaths");
                cqi.d = listOf;
                cqi.f8198a = h();
                jxc.f(4, cqi.a(), null, 12);
            } else {
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                VibratorUtils.d(context3, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, false);
                hu huVar = new hu();
                Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                huVar.d = qlc;
                huVar.f8198a = h();
                jxc.f(3, huVar.a(), null, 12);
            }
        }
        function0.invoke();
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void l() {
        super.l();
        if (Intrinsics.areEqual(f(), "/Local/FavoritesAlbum")) {
            yrf yrf = this.k;
            if (!CollectionsKt.toList(yrf.f12682a).isEmpty()) {
                cqi cqi = new cqi();
                List<String> list = CollectionsKt.toList(yrf.f12682a);
                Intrinsics.checkNotNullParameter(list, "filePaths");
                cqi.d = list;
                cqi.f8198a = new TrackCallerEntry("picture_fragment", null, null, null, null, 30, null);
                jxc.f(4, cqi.a(), null, 12);
            }
        }
    }
}
