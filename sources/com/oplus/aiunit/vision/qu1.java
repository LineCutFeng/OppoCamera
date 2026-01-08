package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseRemoteModelLoader.kt */
@SourceDebugExtension({"SMAP\nBaseRemoteModelLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseRemoteModelLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/BaseRemoteModelLoader\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,174:1\n37#2,2:175\n29#3:177\n81#4:178\n*S KotlinDebug\n*F\n+ 1 BaseRemoteModelLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/BaseRemoteModelLoader\n*L\n110#1:175,2\n145#1:177\n145#1:178\n*E\n"})
/* loaded from: classes10.dex */
public abstract class qu1 implements sja {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9166a;
    public boolean b;
    public Integer c;

    /* compiled from: BaseRemoteModelLoader.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f9167a;
        public final int b;

        public a(int i, int i2) {
            this.f9167a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f9167a == (aVar = (a) obj).f9167a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f9167a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VersionCount(version=");
            sb.append(this.f9167a);
            sb.append(", count=");
            return kj1.a(sb, this.b, ')');
        }
    }

    public qu1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9166a = context;
    }

    @Override // com.oplus.aiunit.vision.sja
    public final boolean b() {
        kg8.e("BaseRemoteModelLoader", "isUpgradable: localVersion = " + m().e() + " , cloudVersion = " + k(), null);
        if (m().e() < k()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.sja
    public final boolean e() {
        kg8.b("BaseRemoteModelLoader", 3, "isFirstInstall: localVersion = " + m().e());
        if (m().e() <= 0) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r2v0 int), ('_' char), (wrap: int : 0x0022: ARITH  (r0v3 int A[REMOVE]) = (wrap: int : 0x0020: IGET  (r0v2 int A[REMOVE]) = (r0v0 com.oplus.aiunit.vision.qu1$a) com.oplus.aiunit.vision.qu1.a.b int) + (1 int))] */
    @Override // com.oplus.aiunit.vision.sja
    public void f() {
        String str;
        a p = p();
        int k = k();
        int i = p.f9167a;
        if (k != i) {
            str = xj2.b(k, "_1");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append('_');
            sb.append(p.b + 1);
            str = sb.toString();
        }
        r(str);
    }

    @Override // com.oplus.aiunit.vision.sja
    public final void g(com.oplus.gallery.photoeditor.editingvvm.component.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        kg8.e("BaseRemoteModelLoader", "download", null);
        tpi.b(this.f9166a, new ru1(this, aVar), true, "BaseRemoteModelLoader");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.oplus.aiunit.vision.sja
    public final void h() {
        GalleryApplication galleryApplication;
        Object obj;
        Throwable th = null;
        kg8.e("BaseRemoteModelLoader", "cancelDownload", th);
        Integer num = this.c;
        if (num != null) {
            int intValue = num.intValue();
            Context applicationContext = this.f9166a.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(IDownloadAbility.class);
            } else {
                obj = th;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) obj;
            if (iDownloadAbility != null) {
                try {
                    iDownloadAbility.Q5(intValue);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(iDownloadAbility, th2);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.sja
    public boolean isReady() {
        if (this.b) {
            return q(l());
        }
        this.b = m().o();
        k3c.a(new StringBuilder("isReady: result = "), this.b, "BaseRemoteModelLoader", null);
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.sja
    public boolean j() {
        a p = p();
        StringBuilder sb = new StringBuilder("isExceedRefuseUpgradeLimit: cloudVersion = ");
        sb.append(k());
        sb.append(" , version = ");
        int i = p.f9167a;
        sb.append(i);
        sb.append(" , count = ");
        int i2 = p.b;
        sb.append(i2);
        sb.append(", limit = ");
        sb.append(i());
        kg8.e("BaseRemoteModelLoader", sb.toString(), null);
        if (k() != i) {
            i2 = 0;
        }
        if (i2 > i()) {
            return true;
        }
        return false;
    }

    public final int k() {
        qpi qpi = m().e;
        if (qpi != null) {
            return qpi.b;
        }
        return -1;
    }

    public abstract String l();

    public abstract y1d m();

    public abstract hm4 n();

    public abstract String o();

    public final a p() {
        boolean z;
        String o = o();
        a aVar = new a(0, 0);
        if (o.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return aVar;
        }
        String[] strArr = (String[]) yj3.b("_", o, 0).toArray(new String[0]);
        if (strArr.length > 1) {
            return new a(Integer.parseInt(strArr[0]), Integer.parseInt(strArr[1]));
        }
        return aVar;
    }

    public abstract boolean q(String str);

    public abstract void r(String str);
}
