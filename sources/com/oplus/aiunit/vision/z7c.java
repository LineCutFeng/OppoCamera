package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MapPageManager.kt */
@SourceDebugExtension({"SMAP\nMapPageManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapPageManager.kt\ncom/oplus/gallery/basebiz/mappage/MapPageManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,105:1\n29#2:106\n81#3:107\n*S KotlinDebug\n*F\n+ 1 MapPageManager.kt\ncom/oplus/gallery/basebiz/mappage/MapPageManager\n*L\n48#1:106\n48#1:107\n*E\n"})
/* loaded from: classes8.dex */
public final class z7c {

    /* renamed from: a  reason: collision with root package name */
    public IMapAbility f12872a;
    public String b = "";

    public final void a(Context context) {
        GalleryApplication galleryApplication;
        if (this.f12872a == null) {
            Context applicationContext = context.getApplicationContext();
            AutoCloseable autoCloseable = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(IMapAbility.class);
            }
            this.f12872a = (IMapAbility) autoCloseable;
        }
    }

    public final void b(ViewGroup viewGroup, IMapAbility.a aVar, LifecycleCoroutineScope lifecycleCoroutineScope) {
        boolean z;
        String S6;
        if (this.b.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            kg8.G(3, "MapPageManager", "initExplorerPageMapView last wrapperId " + this.b + ", need onDestroy last map");
            IMapAbility iMapAbility = this.f12872a;
            if (iMapAbility != null) {
                iMapAbility.o1(this.b);
            }
            this.b = str;
        }
        if (viewGroup != null) {
            IMapAbility.e eVar = new IMapAbility.e(IMapAbility.EntranceType.EXPLORER_MAP_ENTRANCE, null);
            eVar.c = false;
            eVar.f = false;
            eVar.j = lifecycleCoroutineScope;
            IMapAbility iMapAbility2 = this.f12872a;
            if (iMapAbility2 != null) {
                iMapAbility2.Y5(aVar);
            }
            IMapAbility iMapAbility3 = this.f12872a;
            if (!(iMapAbility3 == null || (S6 = iMapAbility3.S6(viewGroup, null, eVar)) == null)) {
                str = S6;
            }
            this.b = str;
        }
    }

    public final void c() {
        kg8.b("MapPageManager", 3, "onDestroy " + this + " mapWrapperId " + this.b + ", mapWrapperId cleared");
        IMapAbility iMapAbility = this.f12872a;
        if (iMapAbility != null) {
            iMapAbility.o1(this.b);
        }
        this.b = "";
    }

    public final void d() {
        StringBuilder sb = new StringBuilder("onPause ");
        sb.append(this);
        sb.append(" mapWrapperId ");
        t58.c(sb, this.b, "MapPageManager", 3);
        IMapAbility iMapAbility = this.f12872a;
        if (iMapAbility != null) {
            iMapAbility.h3(this.b);
        }
    }

    public final void e() {
        StringBuilder sb = new StringBuilder("onResume ");
        sb.append(this);
        sb.append(" mapWrapperId ");
        t58.c(sb, this.b, "MapPageManager", 3);
        IMapAbility iMapAbility = this.f12872a;
        if (iMapAbility != null) {
            iMapAbility.l1(this.b);
        }
    }
}
