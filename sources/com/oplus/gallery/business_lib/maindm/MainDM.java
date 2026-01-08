package com.oplus.gallery.business_lib.maindm;

import android.graphics.Rect;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.ria;
import com.oplus.gallery.business_lib.api.IMainDM;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/maindm/MainDM;", "Lcom/oplus/gallery/business_lib/api/IMainDM;", "<init>", "()V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MainDM implements IMainDM {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, ria> f13571a = new HashMap<>();

    @Override // com.oplus.gallery.business_lib.api.IMainDM
    public final void a(int i, String str) {
        ria ria = this.f13571a.get(str);
        if (ria != null) {
            ria.B1(i);
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IMainDM
    public final void b(String str, ria ria) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(ria, "positionController");
        this.f13571a.put(str, ria);
    }

    @Override // com.oplus.gallery.business_lib.api.IMainDM
    public final Rect c(int i, String str, boolean z) {
        Rect n1;
        ria ria = this.f13571a.get(str);
        if (ria == null || (n1 = ria.n1(i, z)) == null) {
            return new Rect();
        }
        return n1;
    }

    @Override // com.oplus.gallery.business_lib.api.IMainDM
    public final int d(fue fue, String str) {
        ria ria = this.f13571a.get(str);
        if (ria != null) {
            return ria.A(fue);
        }
        return -1;
    }

    @Override // com.oplus.gallery.business_lib.api.IMainDM
    public final void e(int i, String str, boolean z) {
        ria ria = this.f13571a.get(str);
        if (ria != null) {
            ria.G(i, z);
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IMainDM
    public final void f(int i, String str) {
        ria ria = this.f13571a.get(str);
        if (ria != null) {
            ria.w0(i);
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IMainDM
    public final void g(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.f13571a.remove(str);
    }
}
