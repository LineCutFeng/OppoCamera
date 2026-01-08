package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.media3.common.util.NetworkTypeObserver;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetTabFragment;
import com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.widget.EditorPipEditRectView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ajd implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1954a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ajd(int i, Object obj, Object obj2) {
        this.f1954a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1954a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                NetworkTypeObserver.a((NetworkTypeObserver) obj2, (NetworkTypeObserver.Listener) obj);
                return;
            case 1:
                MyAlbumSetTabFragment myAlbumSetTabFragment = (MyAlbumSetTabFragment) obj;
                int i2 = MyAlbumSetTabFragment.p0;
                Intrinsics.checkNotNullParameter(myAlbumSetTabFragment, "this$0");
                ((COUIViewPager2) obj2).setCurrentItem(myAlbumSetTabFragment.h0, false);
                return;
            case 2:
                ProgressCapsuleStateView.a((ProgressCapsuleStateView) obj2, (String) obj);
                return;
            default:
                EditorPipEditRectView editorPipEditRectView = (EditorPipEditRectView) obj2;
                ((EditorPreviewView.a) editorPipEditRectView.n).a((PointF) obj);
                editorPipEditRectView.C = null;
                return;
        }
    }
}
