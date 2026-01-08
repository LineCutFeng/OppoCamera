package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.oll;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSyncAlbumActivity;
import com.oplus.gallery.videoeditorpage.widget.BottomActionBar;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.input.UncheckedFilterReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class rok implements ListenerSet.Event, fel.a, oll.b, z9e, BottomActionBar.b, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f9561a;

    public /* synthetic */ rok(Object obj) {
        this.f9561a = obj;
    }

    @Override // com.oplus.aiunit.vision.oll.b
    public final void a() {
        CloudSyncAlbumActivity.LocalAlbumListFragment localAlbumListFragment = (CloudSyncAlbumActivity.LocalAlbumListFragment) this.f9561a;
        Intrinsics.checkNotNullParameter(localAlbumListFragment, "this$0");
        localAlbumListFragment.s.sendEmptyMessage(4);
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        Context context = (Context) this.f9561a;
        int i = mwe.f7357a;
        Intrinsics.checkNotNullParameter(context, "$context");
        new a7l.a((Object) context, new Bundle(), new pkh("router://setting/third_party_info_sharing"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return ((UncheckedFilterReader.Builder) this.f9561a).lambda$get$0();
    }

    @Override // com.oplus.aiunit.vision.z9e
    public final void i(boolean z) {
        mp mpVar = (mp) this.f9561a;
        mpVar.getClass();
        kg8.e("AbstractBeautySheet", "onFaceDetected, hasFace: " + z, null);
        mpVar.a0(mpVar.r, mpVar.s);
        mpVar.e.E(z);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onMediaMetadataChanged((MediaMetadata) this.f9561a);
    }
}
