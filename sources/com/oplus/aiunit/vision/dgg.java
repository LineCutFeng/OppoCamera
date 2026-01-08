package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business.renderer.olive.b;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.OLivePlayType;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;

/* compiled from: PhotoOliveSection.kt */
@SourceDebugExtension({"SMAP\nPhotoOliveSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoOliveSection.kt\ncom/oplus/gallery/photo_page/ui/section/olive/PhotoOliveSection$handleLongPress$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,826:1\n1#2:827\n*E\n"})
/* loaded from: classes9.dex */
public final class dgg extends Lambda implements Function1<PhotoOliveViewModel.OLiveLongPressConditions, Unit> {
    final /* synthetic */ Ref.BooleanRef $canHandleLongPress;
    final /* synthetic */ boolean $canHasOtherOverlay;
    final /* synthetic */ PhotoOliveSection this$0;

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<handleLongPress> play olive from long pressed";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dgg(Ref.BooleanRef booleanRef, PhotoOliveSection photoOliveSection, boolean z) {
        super(1);
        this.$canHandleLongPress = booleanRef;
        this.this$0 = photoOliveSection;
        this.$canHasOtherOverlay = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoOliveViewModel.OLiveLongPressConditions oLiveLongPressConditions) {
        invoke(oLiveLongPressConditions);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoOliveViewModel.OLiveLongPressConditions oLiveLongPressConditions) {
        Intrinsics.checkNotNullParameter(oLiveLongPressConditions, "conditions");
        Ref.BooleanRef booleanRef = this.$canHandleLongPress;
        PhotoOliveViewModel.OLiveLongPressConditions oLiveLongPressConditions2 = PhotoOliveViewModel.OLiveLongPressConditions.READY;
        boolean z = oLiveLongPressConditions == oLiveLongPressConditions2;
        booleanRef.element = z;
        if (z) {
            kg8.i("PhotoOliveSection", a.INSTANCE, 2);
            if (!(!this.this$0.D().M().p())) {
                this.this$0.D().M().u();
                return;
            }
            this.this$0.D().M().v(true);
            Context P = this.this$0.f13946a.P();
            if (P != null) {
                VibratorUtils.d(P, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
            }
            b bVar = this.this$0.D().M().w;
            BaseActivity baseActivity = null;
            PhotoOliveViewModel.w(this.this$0.D().M(), bVar != null ? (LongRange) bVar.b.getValue() : null, false, PhotoOliveViewModel.B, AVPlayer.VideoPlayType.MAIN, 10);
            Context P2 = this.this$0.f13946a.P();
            if (P2 instanceof BaseActivity) {
                baseActivity = (BaseActivity) P2;
            }
            if (baseActivity != null) {
                this.this$0.D().S().P(baseActivity, false, "PhotoOliveSection handleLongPress");
            }
            PhotoOliveSection photoOliveSection = this.this$0;
            photoOliveSection.f = true;
            photoOliveSection.D().M().t(this.this$0.f);
        }
        if (oLiveLongPressConditions == oLiveLongPressConditions2 || oLiveLongPressConditions == PhotoOliveViewModel.OLiveLongPressConditions.SLIMMING_FILE) {
            this.this$0.D().M().y(OLivePlayType.LONG_PRESS_PHOTO, this.$canHasOtherOverlay);
        }
    }
}
