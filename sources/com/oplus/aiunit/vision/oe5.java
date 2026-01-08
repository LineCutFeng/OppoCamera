package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.photo_page.ui.section.details.widget.MapContainerLayout;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DetailMapPageManager.kt */
@SourceDebugExtension({"SMAP\nDetailMapPageManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailMapPageManager.kt\ncom/oplus/gallery/basebiz/mappage/DetailMapPageManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,324:1\n29#2:325\n81#3:326\n*S KotlinDebug\n*F\n+ 1 DetailMapPageManager.kt\ncom/oplus/gallery/basebiz/mappage/DetailMapPageManager\n*L\n90#1:325\n90#1:326\n*E\n"})
/* loaded from: classes8.dex */
public final class oe5 {
    public int b;
    public IMapAbility c;
    public View d;
    public qlc e;
    public ViewGroup f;
    public IMapAbility.j g;

    /* renamed from: a  reason: collision with root package name */
    public String f8008a = "";
    public final boolean h = d7c.a();
    public final Lazy i = LazyKt.lazy(a.INSTANCE);

    /* compiled from: DetailMapPageManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 4));
        }
    }

    public final void a(MapContainerLayout mapContainerLayout) {
        kg8.b("DetailMapPageManager", 3, "attach this " + this + " viewGroup " + mapContainerLayout + ", mapView " + this.d + ", viewGroup " + mapContainerLayout + ", mapContainer " + this.f);
        this.f = mapContainerLayout;
        if (this.d != null) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (mapContainerLayout != null) {
                mapContainerLayout.addView(this.d, 0, layoutParams);
            }
        }
    }

    public final void b() {
        IMapAbility iMapAbility;
        IMapAbility.j jVar = this.g;
        Unit unit = null;
        if (!(jVar == null || (iMapAbility = this.c) == null)) {
            iMapAbility.P7(jVar);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.b("DetailMapPageManager", 3, "cancelLastMarkLoader lastMarkerRequest is null  " + this.g);
        }
    }

    public final void c() {
        ViewParent viewParent;
        StringBuilder sb = new StringBuilder("detach this ");
        sb.append(this);
        sb.append(", mapView ");
        sb.append(this.d);
        sb.append(", parent ");
        View view = this.d;
        if (view != null) {
            viewParent = view.getParent();
        } else {
            viewParent = null;
        }
        sb.append(viewParent);
        sb.append(", mapContainer ");
        sb.append(this.f);
        kg8.b("DetailMapPageManager", 3, sb.toString());
        View view2 = this.d;
        if (view2 != null && (view2.getParent() instanceof ViewGroup)) {
            ViewParent parent = view2.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeAllViews();
        }
    }

    public final void d() {
        kg8.b("DetailMapPageManager", 3, "onDestroy " + this + " mapWrapperId " + this.f8008a + ", mapWrapperId cleared");
        IMapAbility iMapAbility = this.c;
        if (iMapAbility != null) {
            iMapAbility.o1(this.f8008a);
        }
        b();
        this.f8008a = "";
        this.f = null;
        this.b = 3;
    }

    public final void e(Context context, qlc qlc, PhotoDetailsTimeCardView.e eVar) {
        if (qlc instanceof qwb) {
            qwb qwb = (qwb) qlc;
            IMapAbility.MarkerType markerType = IMapAbility.MarkerType.SMALL;
            Intrinsics.checkNotNullParameter(qwb, "mediaItem");
            Intrinsics.checkNotNullParameter(markerType, "markerType");
            Intrinsics.checkNotNullParameter(eVar, Constants.METHOD_CALLBACK);
            String uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
            IMapAbility.j jVar = new IMapAbility.j(context, qwb, markerType, uuid, eVar);
            IMapAbility iMapAbility = this.c;
            if (iMapAbility != null) {
                iMapAbility.B5(jVar);
            }
            this.g = jVar;
        }
    }

    public final String toString() {
        fue fue;
        StringBuilder sb = new StringBuilder();
        sb.append("hash@: " + System.identityHashCode(this) + ", ");
        sb.append("mapWrapperId: " + this.f8008a + ", ");
        sb.append("mStatus: " + this.b + ", ");
        StringBuilder sb2 = new StringBuilder("mediaItem: ");
        qlc qlc = this.e;
        if (qlc != null) {
            fue = qlc.b;
        } else {
            fue = null;
        }
        sb2.append(fue);
        sb2.append(", ");
        sb.append(sb2.toString());
        sb.append("mapVeiw: " + this.d);
        String sb3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        return sb3;
    }
}
