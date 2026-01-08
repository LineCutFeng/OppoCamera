package com.oplus.aiunit.vision;

import android.content.Intent;
import android.view.View;
import androidx.activity.result.ActivityResultLauncher;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.AlbumGroupSortFragment;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment;
import com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class em2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3751a;
    public final /* synthetic */ Object b;

    public /* synthetic */ em2(Object obj, int i) {
        this.f3751a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f3751a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIUserStatementDialog.l((COUIUserStatementDialog) obj, view);
                return;
            case 1:
                xf0.a((AlbumGroupSortFragment) obj, view);
                return;
            case 2:
                s9d s9d = (s9d) obj;
                Intrinsics.checkNotNullParameter(s9d, "this$0");
                s9d.l = true;
                return;
            case 3:
                PhotoDetailsTimeCardView photoDetailsTimeCardView = (PhotoDetailsTimeCardView) obj;
                int i2 = PhotoDetailsTimeCardView.P;
                Intrinsics.checkNotNullParameter(photoDetailsTimeCardView, "this$0");
                kg8.b("PhotoDetailsTimeCardView", 3, "bindMapViewContainer onClick mapContainer " + photoDetailsTimeCardView.y);
                PhotoDetailsTimeCardView.a aVar = photoDetailsTimeCardView.y;
                if (aVar != null) {
                    aVar.onClick();
                    return;
                }
                return;
            case 4:
                SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment = (SharedAlbumAccountInviteFragment) obj;
                int i3 = SharedAlbumAccountInviteFragment.q0;
                Intrinsics.checkNotNullParameter(sharedAlbumAccountInviteFragment, "this$0");
                if (bc3.a()) {
                    Intrinsics.checkNotNullParameter("contacts", "button");
                    tt0.h("2006021007", new jhk("contacts", null, null));
                    if (!sharedAlbumAccountInviteFragment.C3()) {
                        kg8.e("SharedAlbumAccountInviteFragment", "reqContactsPermissions call", null);
                        ActivityResultLauncher<String[]> activityResultLauncher = sharedAlbumAccountInviteFragment.o0;
                        if (activityResultLauncher != null) {
                            activityResultLauncher.launch(new String[]{"android.permission.READ_CONTACTS"});
                            return;
                        }
                        return;
                    }
                    Intent intent = new Intent("oppo.intent.action.OPPO_BLACK_LIST_CONTACTS");
                    intent.putExtra("is_from_no_brand_app", true);
                    ActivityResultLauncher<Intent> activityResultLauncher2 = sharedAlbumAccountInviteFragment.p0;
                    if (activityResultLauncher2 != null) {
                        activityResultLauncher2.launch(intent);
                        return;
                    }
                    return;
                }
                return;
            default:
                SongLibraryDialog songLibraryDialog = (SongLibraryDialog) obj;
                int i4 = SongLibraryDialog.m;
                Intrinsics.checkNotNullParameter(songLibraryDialog, "this$0");
                SongLibraryDialog.a aVar2 = songLibraryDialog.l;
                if (aVar2 != null) {
                    aVar2.c(false, null, -1, null);
                }
                Intrinsics.checkNotNullParameter(songLibraryDialog, "<this>");
                if (songLibraryDialog.isAdded()) {
                    songLibraryDialog.dismissAllowingStateLoss();
                    return;
                }
                return;
        }
    }
}
