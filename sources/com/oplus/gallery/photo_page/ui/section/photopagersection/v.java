package com.oplus.gallery.photo_page.ui.section.photopagersection;

import android.graphics.Rect;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class v extends Lambda implements Function2<Integer, Rect, Unit> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onNotifyPageExit] why is containerSection null, no config? CHECK CODE!";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v(PhotoPagerSection photoPagerSection) {
        super(2);
        this.this$0 = photoPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Rect rect) {
        invoke(num.intValue(), rect);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, Rect rect) {
        Unit unit;
        Intrinsics.checkNotNullParameter(rect, "slotRect");
        kg8.e("PhotoPagerSection", "[onNotifyPageExit] trigger photo page exit, slot area at " + rect, null);
        PhotoPagerSection photoPagerSection = this.this$0;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        PhotoContainerSection photoContainerSection = (PhotoContainerSection) ((PhotoFragment) photoPagerSection.f13946a.w1()).getSections().a(PhotoContainerSection.class);
        if (photoContainerSection != null) {
            PhotoContainerSection.D0(photoContainerSection, PhotoPageTransitionManager.TransitionType.THUMBNAIL_TRANSITION, rect, "down_finish", PhotoPageTransitionManager.ExitTransitionFromType.TYPE_PULL_DONE, 4);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.u("PhotoPagerSection", null, a.INSTANCE, 2);
        }
    }
}
