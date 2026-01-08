package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.dka;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.dataloader.GifContentType;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.k;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifContentFactory.kt */
@SourceDebugExtension({"SMAP\nGifContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifContentFactory.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/dataloader/AsyncGifContentFactory\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,499:1\n29#2:500\n81#3:501\n1#4:502\n1855#5,2:503\n1855#5,2:505\n1855#5,2:507\n*S KotlinDebug\n*F\n+ 1 GifContentFactory.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/dataloader/AsyncGifContentFactory\n*L\n259#1:500\n259#1:501\n301#1:503,2\n358#1:505,2\n375#1:507,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ga1 implements y09 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4487a;
    public final iwh b;
    public final CoroutineScope c;
    public final LinkedHashMap d = new LinkedHashMap();

    /* compiled from: GifContentFactory.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f4488a;
        public final long b;
        public final int c;
        public final GifContentType d;

        /* compiled from: GifContentFactory.kt */
        /* renamed from: com.oplus.aiunit.vision.ga1$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0201a {
            public static a a(String str, long j, int i, GifContentType gifContentType, int i2) {
                if ((i2 & 1) != 0) {
                    str = "";
                }
                if ((i2 & 2) != 0) {
                    j = -1;
                }
                Intrinsics.checkNotNullParameter(str, "path");
                Intrinsics.checkNotNullParameter(gifContentType, "contentType");
                return new a(str, j, i, gifContentType);
            }
        }

        static {
            new C0201a();
        }

        public a(String str, long j, int i, GifContentType gifContentType) {
            Intrinsics.checkNotNullParameter(str, "path");
            Intrinsics.checkNotNullParameter(gifContentType, "contentType");
            this.f4488a = str;
            this.b = j;
            this.c = i;
            this.d = gifContentType;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f4488a, aVar.f4488a) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.d.hashCode() + l65.a(this.c, u8b.a(this.b, this.f4488a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            return "GifLoaderKey(path=" + this.f4488a + ", timeMs=" + this.b + ", sizeType=" + this.c + ", contentType=" + this.d + ')';
        }
    }

    /* compiled from: GifContentFactory.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f4489a;
        public final long b;
        public final int c;
        public final long d;
        public final qlc e;
        public final b19<?> f;
        public final List<dxi> g;
        public final List<d32> h;
        public sxi i;
        public Bitmap j;

        public b() {
            throw null;
        }

        public b(String str, long j, int i, long j2, qlc qlc, b19 b19, int i2) {
            str = (i2 & 1) != 0 ? "" : str;
            j = (i2 & 2) != 0 ? -1 : j;
            ArrayList arrayList = (i2 & 64) != 0 ? new ArrayList() : null;
            ArrayList arrayList2 = (i2 & 128) != 0 ? new ArrayList() : null;
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
            Intrinsics.checkNotNullParameter(b19, "contentLoader");
            Intrinsics.checkNotNullParameter(arrayList, "resourceCallbacks");
            Intrinsics.checkNotNullParameter(arrayList2, "bitmapCallbacks");
            this.f4489a = str;
            this.b = j;
            this.c = i;
            this.d = j2;
            this.e = qlc;
            this.f = b19;
            this.g = arrayList;
            this.h = arrayList2;
            this.i = null;
            this.j = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f4489a, bVar.f4489a) && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && Intrinsics.areEqual(this.e, bVar.e) && Intrinsics.areEqual(this.f, bVar.f) && Intrinsics.areEqual(this.g, bVar.g) && Intrinsics.areEqual(this.h, bVar.h) && Intrinsics.areEqual(this.i, bVar.i) && Intrinsics.areEqual(this.j, bVar.j)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = u8b.a(this.d, l65.a(this.c, u8b.a(this.b, this.f4489a.hashCode() * 31, 31), 31), 31);
            int a3 = ra3.a(this.h, ra3.a(this.g, (this.f.hashCode() + ((this.e.hashCode() + a2) * 31)) * 31, 31), 31);
            sxi sxi = this.i;
            int i2 = 0;
            if (sxi == null) {
                i = 0;
            } else {
                i = sxi.hashCode();
            }
            int i3 = (a3 + i) * 31;
            Bitmap bitmap = this.j;
            if (bitmap != null) {
                i2 = bitmap.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("GifLoaderRecord(id=");
            sb.append(this.f4489a);
            sb.append(", timeMs=");
            sb.append(this.b);
            sb.append(", sizeType=");
            sb.append(this.c);
            sb.append(", dataVersion=");
            sb.append(this.d);
            sb.append(", item=");
            sb.append(this.e);
            sb.append(", contentLoader=");
            sb.append(this.f);
            sb.append(", resourceCallbacks=");
            sb.append(this.g);
            sb.append(", bitmapCallbacks=");
            sb.append(this.h);
            sb.append(", resourceKey=");
            sb.append(this.i);
            sb.append(", bitmap=");
            return lg2.b(sb, this.j, ')');
        }
    }

    /* compiled from: GifContentFactory.kt */
    @SourceDebugExtension({"SMAP\nGifContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifContentFactory.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/dataloader/AsyncGifContentFactory$LoaderBitmapListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,499:1\n1#2:500\n*E\n"})
    /* loaded from: classes10.dex */
    public final class c implements Function1<Bitmap, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final a f4490a;
        public b b;
        public final /* synthetic */ ga1 c;

        public c(ga1 ga1, a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "loaderKey");
            this.c = ga1;
            this.f4490a = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            ga1 ga1 = this.c;
            b bVar = (b) ga1.d.get(this.f4490a);
            b bVar2 = this.b;
            if (bVar != bVar2) {
                kg8.i("AsyncGifContentFactory", new ha1(this, bVar), 2);
                b bVar3 = this.b;
                if (bVar3 != null) {
                    bVar3.j = null;
                }
                if (bVar3 != null) {
                    ga1.d(ga1, bVar3, null);
                }
            } else if (bVar2 != null) {
                ga1.d(ga1, bVar2, bitmap2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: GifContentFactory.kt */
    @SourceDebugExtension({"SMAP\nGifContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifContentFactory.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/dataloader/AsyncGifContentFactory$LoaderListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,499:1\n1#2:500\n*E\n"})
    /* loaded from: classes10.dex */
    public final class d implements Function1<sxi, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final a f4491a;
        public b b;
        public final /* synthetic */ ga1 c;

        public d(ga1 ga1, a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "loaderKey");
            this.c = ga1;
            this.f4491a = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(sxi sxi) {
            sxi sxi2 = sxi;
            ga1 ga1 = this.c;
            b bVar = (b) ga1.d.get(this.f4491a);
            b bVar2 = this.b;
            if (bVar != bVar2) {
                kg8.i("AsyncGifContentFactory", new ia1(this, bVar), 2);
                b bVar3 = this.b;
                if (bVar3 != null) {
                    bVar3.i = null;
                }
                if (bVar3 != null) {
                    ga1.e(ga1, bVar3, null);
                }
            } else if (bVar2 != null) {
                ga1.e(ga1, bVar2, sxi2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: GifContentFactory.kt */
    /* loaded from: classes10.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final qlc f4492a;
        public final long b;
        public final t3e c;

        public e(qlc qlc, long j, t3e t3e) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            this.f4492a = qlc;
            this.b = j;
            this.c = t3e;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.areEqual(this.f4492a, eVar.f4492a) && this.b == eVar.b && Intrinsics.areEqual(this.c, eVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = u8b.a(this.b, this.f4492a.hashCode() * 31, 31);
            t3e t3e = this.c;
            if (t3e == null) {
                i = 0;
            } else {
                i = t3e.hashCode();
            }
            return a2 + i;
        }

        public final String toString() {
            return "OliveParserParam(mediaItem=" + this.f4492a + ", timeMs=" + this.b + ", oliveThumbnailParser=" + this.c + ')';
        }
    }

    /* compiled from: GifContentFactory.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release]";
        }
    }

    public ga1(Application application, iwh iwh, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        this.f4487a = application;
        this.b = iwh;
        this.c = coroutineScope;
    }

    public static final void d(ga1 ga1, b bVar, Bitmap bitmap) {
        ga1.getClass();
        bVar.j = bitmap;
        List<d32> list = bVar.h;
        List<d32> list2 = CollectionsKt.toList(list);
        list.clear();
        for (d32 d32 : list2) {
            kg8.i("AsyncGifContentFactory", new ja1(bVar), 2);
            d32.a(bitmap);
        }
    }

    public static final void e(ga1 ga1, b bVar, sxi sxi) {
        ga1.getClass();
        bVar.i = sxi;
        List<dxi> list = bVar.g;
        List<dxi> list2 = CollectionsKt.toList(list);
        list.clear();
        for (dxi dxi : list2) {
            kg8.i("AsyncGifContentFactory", new ka1(bVar), 2);
            dxi.a(sxi);
        }
    }

    @Override // com.oplus.aiunit.vision.y09
    public final void a(qlc qlc, long j, int i, GifContentType gifContentType, t3e t3e, GifSynthesisViewModel.q qVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(gifContentType, "contentType");
        Intrinsics.checkNotNullParameter(qVar, "bitmapCallback");
        a a2 = a.C0201a.a(null, j, i, gifContentType, 1);
        LinkedHashMap linkedHashMap = this.d;
        b bVar = (b) linkedHashMap.get(a2);
        if (bVar != null) {
            b19<?> b19 = bVar.f;
            boolean z2 = true;
            if (b19.e == 4) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                qVar.a(bVar.j);
                return;
            }
            if (b19.e > 1) {
                z2 = false;
            }
            if (z2) {
                bVar.h.add(qVar);
                return;
            }
        }
        long j2 = qlc.f13572a;
        c cVar = new c(this, a2);
        if (i == 2) {
            n19 n19 = new n19(new e(qlc, j, t3e), this.b, this.c, cVar);
            b bVar2 = new b(null, j, i, j2, qlc, n19, 961);
            bVar2.h.add(qVar);
            cVar.b = bVar2;
            linkedHashMap.put(a2, bVar2);
            kg8.c("AsyncGifContentFactory", 5, new la1(j));
            n19.c();
            return;
        }
        throw new IllegalArgumentException(bic.a("Unknown sizeType: ", i));
    }

    @Override // com.oplus.aiunit.vision.y09
    public final void b(qlc qlc, int i, GifContentType gifContentType, k kVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(gifContentType, "contentType");
        Intrinsics.checkNotNullParameter(kVar, "resourceCallback");
        String fue = qlc.b.toString();
        Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
        a a2 = a.C0201a.a(fue, 0, i, gifContentType, 2);
        LinkedHashMap linkedHashMap = this.d;
        b bVar = (b) linkedHashMap.get(a2);
        if (bVar != null) {
            b19<?> b19 = bVar.f;
            boolean z2 = true;
            if (b19.e == 4) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kVar.a(bVar.i);
                return;
            }
            if (b19.e > 1) {
                z2 = false;
            }
            if (z2) {
                bVar.g.add(kVar);
                return;
            }
        }
        long j = qlc.f13572a;
        d dVar = new d(this, a2);
        if (i == 2) {
            n69 n69 = new n69(this.f4487a, qlc, this.b, this.c, dVar);
            b bVar2 = new b(fue, 0, i, j, qlc, n69, 962);
            bVar2.g.add(kVar);
            dVar.b = bVar2;
            linkedHashMap.put(a2, bVar2);
            kg8.i("AsyncGifContentFactory", new ma1(qlc), 2);
            n69.c();
            return;
        }
        throw new IllegalArgumentException(bic.a("Unknown sizeType: ", i));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, android.graphics.Bitmap, com.oplus.aiunit.vision.k5a] */
    @Override // com.oplus.aiunit.vision.y09
    public final Bitmap c(sxi sxi, rxi rxi) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(sxi, "resourceKey");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Context applicationContext = this.f4487a.getApplicationContext();
        th = 0;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(dka.class);
        } else {
            autoCloseable = th;
        }
        dka dka = (dka) autoCloseable;
        if (dka == null) {
            return th;
        }
        try {
            pxa a2 = dka.a.a(dka, sxi, rxi, th, 12);
            if (a2 != null) {
                return (Bitmap) a2.f8733a;
            }
            return th;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(dka, th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.y09
    public final void release() {
        b19<?> b19;
        kg8.i("AsyncGifContentFactory", f.INSTANCE, 2);
        for (b bVar : this.d.values()) {
            if (!(bVar == null || (b19 = bVar.f) == null)) {
                synchronized (b19) {
                    int i = b19.e;
                    if (i == 0) {
                        synchronized (b19) {
                            b19.e = 3;
                            Unit unit = Unit.INSTANCE;
                            kg8.e("GifContentLoader", "[cancelLoad] Init -> Canceled", null);
                        }
                    } else if (i == 1) {
                        o5o o5o = b19.f;
                        if (o5o == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("workingFuture");
                            o5o = null;
                        }
                        if (o5o.cancel(true)) {
                            if (b19.f == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("workingFuture");
                            }
                            b19.b();
                        }
                    } else if (!(i == 2 || i == 3 || i == 4)) {
                        throw new IllegalStateException("[cancelLoad] Unknown loadState " + b19.e);
                    }
                }
            }
            if (bVar != null) {
                bVar.i = null;
            }
            if (bVar != null) {
                bVar.j = null;
            }
        }
        this.d.clear();
    }
}
