package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.window.area.WindowAreaControllerImpl;
import androidx.window.area.WindowAreaSession;
import com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter;
import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v3o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11091a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v3o(int i, Object obj, Object obj2) {
        this.f11091a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11091a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                WindowAreaControllerImpl.RearDisplaySessionConsumer.onSessionStarted$lambda$1$lambda$0((WindowAreaControllerImpl.RearDisplaySessionConsumer) obj2, (WindowAreaSession) obj);
                return;
            case 1:
                PhotoGoogleLensSection photoGoogleLensSection = (PhotoGoogleLensSection) obj2;
                View view = (View) obj;
                Intrinsics.checkNotNullParameter(photoGoogleLensSection, "this$0");
                Intrinsics.checkNotNullParameter(view, "$this_apply");
                View view2 = photoGoogleLensSection.d;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                photoGoogleLensSection.c0(view, true);
                return;
            default:
                RecyclerView recyclerView = (RecyclerView) obj2;
                SongLibraryAdapter songLibraryAdapter = (SongLibraryAdapter) obj;
                int i2 = CloudSongLibFragment.t;
                Intrinsics.checkNotNullParameter(recyclerView, "$musicList");
                Intrinsics.checkNotNullParameter(songLibraryAdapter, "$adapter");
                if (!recyclerView.isComputingLayout()) {
                    ij8.b(new StringBuilder("[updatePlayState],"), songLibraryAdapter.h, "CloudSongLibFragment", 3);
                    songLibraryAdapter.notifyItemChanged(songLibraryAdapter.h);
                    return;
                }
                return;
        }
    }
}
