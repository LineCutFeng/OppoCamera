package com.oplus.aiunit.vision;

import android.net.Uri;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.solutions.LayoutOrientation;
import com.oplus.gallery.cobox.solutions.SolutionType;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SummarySolution.kt */
/* loaded from: classes8.dex */
public final class ugl implements szk {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f10803a;
    public final String b;
    public final Uri c;
    public final SolutionType d;
    public final Uri e;
    public final int f;
    public final Set<y61> g;
    public final LayoutOrientation h;
    public final tgl i = new tgl();

    public ugl(int i, Uri uri, Uri uri2, Uri uri3, LayoutOrientation layoutOrientation, SolutionType solutionType, String str, Set set) {
        Intrinsics.checkNotNullParameter(uri, EventType.ResidenceFenceExtra.TYPE_HOME);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(uri2, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(solutionType, "type");
        Intrinsics.checkNotNullParameter(uri3, "thumbnail");
        Intrinsics.checkNotNullParameter(set, "aspectRatios");
        Intrinsics.checkNotNullParameter(layoutOrientation, "orientation");
        this.f10803a = uri;
        this.b = str;
        this.c = uri2;
        this.d = solutionType;
        this.e = uri3;
        this.f = i;
        this.g = set;
        this.h = layoutOrientation;
    }

    @Override // com.oplus.aiunit.vision.szk
    public final Uri a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.szk
    public final Uri b() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.szk
    public final Set<y61> c() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.szk
    public final int d() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.szk
    public final String getId() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.szk
    public final SolutionType getType() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.szk
    public final hfj i() {
        return this.i;
    }

    public final String toString() {
        return "SummarySolution[id:" + this.b + ", type:" + this.d + ", capacity:" + this.f + ", orientation:" + this.h + ", src:" + this.c + ", thumb:" + this.e + ", aspectRatios:" + this.g + "]";
    }
}
