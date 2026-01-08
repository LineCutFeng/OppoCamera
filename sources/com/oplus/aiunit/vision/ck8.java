package com.oplus.aiunit.vision;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.model.LatLng;
import com.oplus.aiunit.vision.e6c;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ck8 implements n2l.a, BaiduMap.SnapshotReadyCallback, yda {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f2827a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ck8(Object obj, Object obj2) {
        this.f2827a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        dk8 dk8 = (dk8) this.f2827a;
        Activity activity = (Activity) this.b;
        Intrinsics.checkNotNullParameter(dk8, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        dk8.getClass();
        dk8.i(activity);
    }

    @Override // com.oplus.aiunit.vision.yda
    public final void i() {
        CpuFrequencyManager.Action action = muc.k;
        kg8.I("MemoriesManager", "loadThumbnail: crash file = " + que.b.a(((MediaInfo) this.f2827a).mPath) + " , options = " + g42.a((BitmapFactory.Options) this.b));
    }

    @Override // com.baidu.mapapi.map.BaiduMap.SnapshotReadyCallback
    public final void onSnapshotReady(Bitmap bitmap) {
        e6c.p.a((e6c) this.f2827a, (LatLng) this.b, bitmap);
    }
}
