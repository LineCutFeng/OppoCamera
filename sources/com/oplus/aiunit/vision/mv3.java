package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.cloudkit.libcommon.db.track.CloudTrackEntity;
import com.oplus.aiunit.vision.au3;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorFragmentChildMusicListBinding;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter;
import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment;
import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.util.SpaceItemDecoration;
import com.oplus.tbl.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class mv3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7344a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mv3(Object obj, int i) {
        this.f7344a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Lifecycle lifecycle;
        RecyclerView recyclerView;
        int i = this.f7344a;
        Activity activity = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                ContentValues parseTrackEvent = CloudTrackEntity.parseTrackEvent((kv3) obj);
                if (parseTrackEvent != null) {
                    try {
                        tsb.b.getContentResolver().insert(xc3.b(), parseTrackEvent);
                        return;
                    } catch (Exception e) {
                        el3.b("CloudTrackUtils", "insert exception：" + e);
                        return;
                    }
                } else {
                    return;
                }
            case 1:
                i1h i1h = (i1h) obj;
                Intrinsics.checkNotNullParameter(i1h, "this$0");
                WeakReference<Context> weakReference = i1h.i;
                if (weakReference != null) {
                    context = weakReference.get();
                } else {
                    context = null;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                }
                if (activity != null) {
                    yv7 yv7 = new yv7(activity, i1h.k, new h1h(i1h), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_PDF);
                    yv7.a();
                    mp1 b = yv7.b();
                    if (b != null) {
                        wv7.c(b);
                        WeakReference<Lifecycle> weakReference2 = i1h.h;
                        if (weakReference2 != null && (lifecycle = weakReference2.get()) != null) {
                            Intrinsics.checkNotNull(lifecycle);
                            Intrinsics.checkNotNullParameter(b, "<this>");
                            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                            fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ynh ynh = (ynh) obj;
                Intrinsics.checkNotNullParameter(ynh, "this$0");
                PresentationContentViewModel presentationContentViewModel = ynh.b;
                View view = ynh.c;
                presentationContentViewModel.O = view.getWidth();
                view.getHeight();
                ynh.b.getClass();
                return;
            case 3:
                agj agj = (agj) obj;
                Intrinsics.checkNotNullParameter(agj, "this$0");
                if (agj.b) {
                    agj.b();
                    agj.c = false;
                    return;
                }
                return;
            case 4:
                int i2 = au3.c.b;
                boolean z = au3.p;
                ((au3) obj).u();
                return;
            case 5:
                fm6 fm6 = fm6.this;
                fm6.F.setText(fm6.q.getString(R$string.picture3d_auto));
                fm6.F.setCompoundDrawables(null, null, null, null);
                fm6.F.setDrawableColor(fm6.c.getColor(R$color.picture3d_mosaic_auto_mosaic_normal_background_color));
                fm6.F.invalidate();
                return;
            case 6:
                CloudSongLibFragment cloudSongLibFragment = (CloudSongLibFragment) obj;
                int i3 = CloudSongLibFragment.t;
                Intrinsics.checkNotNullParameter(cloudSongLibFragment, "this$0");
                VideoeditorFragmentChildMusicListBinding videoeditorFragmentChildMusicListBinding = cloudSongLibFragment.r;
                if (videoeditorFragmentChildMusicListBinding != null && (recyclerView = videoeditorFragmentChildMusicListBinding.b) != null) {
                    recyclerView.setLayoutManager(new LinearLayoutManager(cloudSongLibFragment.getActivity(), 1, false));
                    recyclerView.setItemAnimator(null);
                    recyclerView.setHasFixedSize(true);
                    recyclerView.addItemDecoration(new SpaceItemDecoration(cloudSongLibFragment.getResources().getDimensionPixelSize(R$dimen.videoeditor_music_list_item_space)));
                    SongLibraryAdapter songLibraryAdapter = new SongLibraryAdapter(recyclerView);
                    songLibraryAdapter.g = cloudSongLibFragment.q;
                    cloudSongLibFragment.getViewLifecycleOwner().getLifecycle().addObserver(songLibraryAdapter);
                    songLibraryAdapter.f = cloudSongLibFragment;
                    songLibraryAdapter.e = new ir3(cloudSongLibFragment, songLibraryAdapter);
                    recyclerView.setAdapter(songLibraryAdapter);
                    cloudSongLibFragment.p = songLibraryAdapter;
                    return;
                }
                return;
            case 7:
                SsMediaSource.a((SsMediaSource) obj);
                return;
            default:
                BaseProtocolTokenHandleBound.c((BaseProtocolTokenHandleBound) obj);
                return;
        }
    }
}
