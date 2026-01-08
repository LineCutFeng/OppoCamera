package com.oplus.aiunit.vision;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.android.providers.downloads.Downloads;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.video.business.music.BaseMusicFragment;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter;
import com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocalAudioFragment.kt */
/* loaded from: classes11.dex */
public final class avb implements SongLibraryAdapter.a<BaseMusicItem> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SongLibraryAdapter f2107a;
    public final /* synthetic */ LocalAudioFragment b;

    public avb(SongLibraryAdapter songLibraryAdapter, LocalAudioFragment localAudioFragment) {
        this.f2107a = songLibraryAdapter;
        this.b = localAudioFragment;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter.a
    public final void a(View view, int i, BaseMusicItem baseMusicItem) {
        Intrinsics.checkNotNullParameter(baseMusicItem, Downloads.Impl.COLUMN_APP_DATA);
        if (!e8k.g() && view != null) {
            LocalAudioFragment localAudioFragment = this.b;
            localAudioFragment.w = i;
            FragmentActivity activity = localAudioFragment.getActivity();
            if (activity != null) {
                a1l a1l = localAudioFragment.q;
                if (a1l != null) {
                    a1l.c();
                }
                COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(localAudioFragment.getActivity());
                ArrayList arrayList = new ArrayList();
                PopupListItem.Builder builder = new PopupListItem.Builder();
                builder.setTitleColorList(ColorStateList.valueOf(ContextCompat.getColor(activity, R$color.color_E5FFFFFF)));
                PopupListItem.Builder title = builder.setTitle(localAudioFragment.getString(R$string.base_rename));
                int i2 = R$id.id_more;
                title.setGroupId(i2);
                arrayList.add(builder.build());
                builder.setTitle(localAudioFragment.getString(com.oplus.gallery.videoeditorpage.R$string.videoeditor_delete)).setGroupId(i2);
                arrayList.add(builder.build());
                cOUIPopupListWindow.setItemList(arrayList);
                cOUIPopupListWindow.setOnItemClickListener(localAudioFragment);
                localAudioFragment.v = cOUIPopupListWindow;
                cOUIPopupListWindow.setAnchorView(view);
                COUIPopupListWindow cOUIPopupListWindow2 = localAudioFragment.v;
                if (cOUIPopupListWindow2 != null) {
                    cOUIPopupListWindow2.show();
                }
            }
            mq.b("onMoreClick position:", i, "LocalAudioFragment", 3);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter.a
    public final void b(int i, BaseMusicItem baseMusicItem) {
        String str;
        a1l a1l;
        Intrinsics.checkNotNullParameter(baseMusicItem, Downloads.Impl.COLUMN_APP_DATA);
        this.f2107a.z(i);
        LocalAudioFragment localAudioFragment = this.b;
        BaseMusicItem baseMusicItem2 = localAudioFragment.p;
        if (baseMusicItem2 != null) {
            str = baseMusicItem2.getFilePath();
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, baseMusicItem.getFilePath()) || (a1l = localAudioFragment.q) == null) {
            a1l a1l2 = localAudioFragment.q;
            if (a1l2 != null) {
                a1l2.g();
            }
            localAudioFragment.q = null;
            String filePath = baseMusicItem.getFilePath();
            kg8.b("LocalAudioFragment", 3, "[applySong], path= " + filePath + ", isUserAction= true");
            FragmentActivity requireActivity = localAudioFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            a1l a1l3 = new a1l(requireActivity);
            LocalAudioFragment.c.a aVar = (LocalAudioFragment.c.a) localAudioFragment.n.getValue();
            Intrinsics.checkNotNullParameter(aVar, "listener");
            a1l3.d = aVar;
            if (filePath != null) {
                Intrinsics.checkNotNullParameter(filePath, "path");
                qi8.b("SongPlayer.setDataSource", new z0l(filePath, a1l3));
                a1l3.f();
                if (nt.c()) {
                    a1l3.d();
                }
            }
            localAudioFragment.q = a1l3;
        } else if (a1l.b()) {
            a1l.c();
        } else {
            a1l.d();
        }
        localAudioFragment.p = baseMusicItem;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter.a
    public final void c(int i, BaseMusicItem baseMusicItem) {
        Intrinsics.checkNotNullParameter(baseMusicItem, Downloads.Impl.COLUMN_APP_DATA);
        kg8.b("LocalAudioFragment", 3, yge.a(new StringBuilder("onBtnClick,categoryId="), this.f2107a.g, ",pos=", i));
        int i2 = LocalAudioFragment.z;
        LocalAudioFragment localAudioFragment = this.b;
        BaseMusicFragment.b<BaseMusicItem> bVar = localAudioFragment.g;
        if (bVar != null) {
            bVar.R(baseMusicItem, localAudioFragment.i, localAudioFragment.r);
        }
    }
}
