package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainTabAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class a4c extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ MainTabAlbumSetFragment this$0;

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doAddNewAction] Invalid add new index!";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a4c(MainTabAlbumSetFragment mainTabAlbumSetFragment, TrackCallerEntry trackCallerEntry) {
        super(1);
        this.this$0 = mainTabAlbumSetFragment;
        this.$trackCallerEntry = trackCallerEntry;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        if (i == 0) {
            MainTabAlbumSetFragment mainTabAlbumSetFragment = this.this$0;
            TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
            int i2 = MainTabAlbumSetFragment.I0;
            mainTabAlbumSetFragment.getClass();
            by4 by4 = new by4();
            FragmentActivity activity = mainTabAlbumSetFragment.getActivity();
            by4.d = new WeakReference<>(activity instanceof BaseActivity ? (BaseActivity) activity : null);
            by4.f8198a = trackCallerEntry;
            jxc.f(26, by4.a(), d4c.INSTANCE, 8);
        } else if (i != 1) {
            kg8.H("MainTabAlbumSetFragment", 3, a.INSTANCE);
        } else {
            MainTabAlbumSetFragment mainTabAlbumSetFragment2 = this.this$0;
            TrackCallerEntry trackCallerEntry2 = this.$trackCallerEntry;
            int i3 = MainTabAlbumSetFragment.I0;
            mainTabAlbumSetFragment2.getClass();
            yw4 yw4 = new yw4();
            yw4.e(mainTabAlbumSetFragment2);
            yw4.f8198a = trackCallerEntry2;
            jxc.f(24, yw4.a(), c4c.INSTANCE, 8);
        }
    }
}
