package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.j2l;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbsScanner.kt */
@SourceDebugExtension({"SMAP\nAbsScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsScanner.kt\ncom/oplus/gallery/framework/abilities/scan/scan/AbsScanner\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,151:1\n29#2:152\n29#2:154\n81#3:153\n81#3:155\n*S KotlinDebug\n*F\n+ 1 AbsScanner.kt\ncom/oplus/gallery/framework/abilities/scan/scan/AbsScanner\n*L\n62#1:152\n132#1:154\n62#1:153\n132#1:155\n*E\n"})
/* loaded from: classes9.dex */
public abstract class io<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5570a;
    public T b;
    public int c;
    public int d = -1;

    /* compiled from: AbsScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getThumbnail. Can't get thumbnail. path=" + que.b.a(this.$mediaItem.w());
        }
    }

    public io(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5570a = context;
    }

    public static ArrayList e(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "items");
        ArrayList arrayList2 = new ArrayList();
        int size = ((arrayList.size() - 1) / 50) + 1;
        int i = 0;
        while (i < size) {
            int i2 = i * 50;
            i++;
            arrayList2.add(arrayList.subList(i2, Math.min(i * 50, arrayList.size())));
        }
        return arrayList2;
    }

    public abstract T b(String str);

    public abstract rxj c();

    public abstract b3d d();

    public abstract String f();

    public final Bitmap g(qlc qlc) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Bitmap bitmap;
        sxi b;
        pxa a2;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(dka.class);
        } else {
            autoCloseable = null;
        }
        dka dka = (dka) autoCloseable;
        if (dka == null || (b = txi.b(qlc)) == null || (a2 = dka.a.a(dka, b, new rxi(1, 0, 0, null, null, j2l.c.b, 30), null, 12)) == null) {
            bitmap = null;
        } else {
            bitmap = (Bitmap) a2.f8733a;
        }
        if (bitmap != null) {
            return w52.C(bitmap, vlc.g(qlc), true);
        }
        kg8.P(f(), null, new a(qlc), 2);
        return null;
    }

    public final synchronized boolean h() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        if (this.b == null) {
            this.d = Math.max(c().c(), c().e());
            Context applicationContext = this.f5570a.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(IDownloadAbility.class);
            } else {
                autoCloseable = null;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
            if (iDownloadAbility != null) {
                iDownloadAbility.N0(d(), null);
                AutoCloseableKt.closeFinally(iDownloadAbility, null);
            }
            String f = new tt7(c().d(), c().s()).f();
            if (f == null || !c().o()) {
                return false;
            }
            try {
                this.b = b(f);
                int e = c().e();
                int i = this.d;
                if (i != e) {
                    i(e, i);
                    c().q(this.d);
                }
                a();
            } catch (Exception e2) {
                kg8.o(f(), "initialize", e2);
                return false;
            }
        }
        this.c++;
        return true;
    }

    public void i(int i, int i2) {
        String f = f();
        kg8.e(f, "modelUpdate, " + c().f12360a + " model upgrade", null);
    }

    public final synchronized void j() {
        int i = this.c - 1;
        this.c = i;
        if (i < 0) {
            this.c = 0;
        }
        if (this.c == 0) {
            k();
        }
    }

    public abstract void k();

    public void a() {
    }
}
