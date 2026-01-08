package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.ic2;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter;
import com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class zb2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12918a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zb2(int i, Object obj, Object obj2) {
        this.f12918a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12918a;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ic2 ic2 = (ic2) obj2;
                Ref.FloatRef floatRef = (Ref.FloatRef) obj;
                Intrinsics.checkNotNullParameter(ic2, "this$0");
                Intrinsics.checkNotNullParameter(floatRef, "$pickedTabInStartValue");
                ic2.a aVar = ic2.p;
                if (aVar != null) {
                    aVar.c();
                }
                Function0<Boolean> function0 = ic2.o;
                if (function0 != null) {
                    z = function0.invoke().booleanValue();
                }
                ic2.l = z;
                ic2.d(ic2.n, true);
                ic2.c(ic2.n, 1.0f);
                float f = floatRef.element;
                COUISpringAnimation cOUISpringAnimation = ic2.i;
                cOUISpringAnimation.setStartValue(f);
                cOUISpringAnimation.animateToFinalPosition(1.0f);
                return;
            case 1:
                ynh ynh = (ynh) obj2;
                PhotoPager photoPager = (PhotoPager) obj;
                Intrinsics.checkNotNullParameter(ynh, "this$0");
                Intrinsics.checkNotNullParameter(photoPager, "$it");
                ynh.b(photoPager.getCurrentSelection(), false);
                return;
            default:
                RecyclerView recyclerView = (RecyclerView) obj2;
                SongLibraryAdapter songLibraryAdapter = (SongLibraryAdapter) obj;
                int i2 = LocalAudioFragment.z;
                Intrinsics.checkNotNullParameter(recyclerView, "$musicList");
                Intrinsics.checkNotNullParameter(songLibraryAdapter, "$adapter");
                if (!recyclerView.isComputingLayout()) {
                    ij8.b(new StringBuilder("[updatePlayState],"), songLibraryAdapter.h, "LocalAudioFragment", 3);
                    songLibraryAdapter.notifyItemChanged(songLibraryAdapter.h);
                    return;
                }
                return;
        }
    }
}
