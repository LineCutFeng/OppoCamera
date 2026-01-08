package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.list.COUIListView;
import com.oplus.gallery.videoeditorpage.memories.business.music.MusicTrimFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class k1m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6128a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k1m(int i, int i2, Object obj) {
        this.f6128a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View childAt;
        int bottom;
        int i = this.f6128a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                r1m r1m = (r1m) obj;
                Intrinsics.checkNotNullParameter(r1m, "this$0");
                r1m.F(i2);
                return;
            default:
                MusicTrimFragment musicTrimFragment = (MusicTrimFragment) obj;
                COUIListView cOUIListView = musicTrimFragment.w;
                if (cOUIListView != null && (childAt = cOUIListView.getChildAt(i2 - cOUIListView.getFirstVisiblePosition())) != null && (bottom = childAt.getBottom() - musicTrimFragment.w.getBottom()) > 0) {
                    musicTrimFragment.w.smoothScrollBy(bottom, 100);
                    return;
                }
                return;
        }
    }
}
