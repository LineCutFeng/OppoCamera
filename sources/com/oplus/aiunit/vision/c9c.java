package com.oplus.aiunit.vision;

import android.graphics.Point;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.mappage.MapViewFragment;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MapViewFragment.kt */
/* loaded from: classes9.dex */
public final class c9c implements IMapAbility.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MapViewFragment f2689a;

    public c9c(MapViewFragment mapViewFragment) {
        this.f2689a = mapViewFragment;
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.k
    public final void a(ArrayList<fue> arrayList, Point point) {
        Intrinsics.checkNotNullParameter(arrayList, "items");
        Intrinsics.checkNotNullParameter(point, "point");
        kg8.b("MapViewFragment", 3, "onPick items " + arrayList.size() + ", point " + point);
        MapViewFragment mapViewFragment = this.f2689a;
        int i = mapViewFragment.d0;
        mapViewFragment.d0 = i + 1;
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mapViewFragment), Dispatchers.getIO(), null, new b9c(mapViewFragment, arrayList, i, null), 2, null);
    }
}
