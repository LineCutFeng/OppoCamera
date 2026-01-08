package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment;
import com.oplus.gallery.photo_page.ui.section.PhotoSharedMediaSection;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class xo3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12206a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xo3(Object obj, int i) {
        this.f12206a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f12206a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                CloudPayRecommendedPanelFragment cloudPayRecommendedPanelFragment = (CloudPayRecommendedPanelFragment) obj;
                cloudPayRecommendedPanelFragment.k.setChecked(true);
                cloudPayRecommendedPanelFragment.k.getPayButton().callOnClick();
                return;
            case 1:
                Activity activity = (Activity) obj;
                boolean z = q9j.f8880a;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                q9j.c();
                q9j.a(false);
                q9j.d(activity);
                return;
            case 2:
                PhotoSharedMediaSection photoSharedMediaSection = (PhotoSharedMediaSection) obj;
                Intrinsics.checkNotNullParameter(photoSharedMediaSection, "this$0");
                photoSharedMediaSection.D().Y().j(TrackHelper.KEY_CANCEL, photoSharedMediaSection.D().Y().e);
                return;
            default:
                SharedAlbumTimelineFragment sharedAlbumTimelineFragment = (SharedAlbumTimelineFragment) obj;
                int i3 = SharedAlbumTimelineFragment.y1;
                Intrinsics.checkNotNullParameter(sharedAlbumTimelineFragment, "this$0");
                sharedAlbumTimelineFragment.Q3().exitSelectionMode();
                sharedAlbumTimelineFragment.Q4().Y();
                sharedAlbumTimelineFragment.Q4().U();
                sharedAlbumTimelineFragment.Q4().I();
                return;
        }
    }
}
