package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.z8a;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.beauty.ipu.BeautyExtendDataFinder;
import com.oplus.gallery.photoeditor.editingvvm.beauty.ipu.FaceBeautyBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IpuBeautyProcessor.kt */
@SourceDebugExtension({"SMAP\nIpuBeautyProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IpuBeautyProcessor.kt\ncom/oplus/gallery/pictureeditorpage/base/processor/ipubeauty/IpuBeautyProcessor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,369:1\n29#2:370\n29#2:373\n29#2:389\n81#3:371\n81#3:374\n81#3:390\n1#4:372\n45#5,4:375\n45#5,4:381\n45#5,4:385\n1855#6,2:379\n*S KotlinDebug\n*F\n+ 1 IpuBeautyProcessor.kt\ncom/oplus/gallery/pictureeditorpage/base/processor/ipubeauty/IpuBeautyProcessor\n*L\n119#1:370\n150#1:373\n347#1:389\n119#1:371\n150#1:374\n347#1:390\n160#1:375,4\n178#1:381,4\n295#1:385,4\n163#1:379,2\n*E\n"})
/* loaded from: classes10.dex */
public final class s9b extends lzl {
    public final m9b j;
    public c9a k;
    public IAvAsset l;
    public IAvTrack m;
    public a4a n;
    public d4a o;
    public boolean p;
    public com.oplus.gallery.framework.abilities.editing.sink.a q;
    public Function2<? super Bitmap, ? super Boolean, Unit> r;
    public final ArrayList i = new ArrayList();
    public String s = "";

    /* compiled from: IpuBeautyProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "closeRemoveSession, removeSink.";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: byte[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s9b(rtl rtl, Uri uri, String str, r40 r40) {
        super(rtl);
        String str2;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        com.oplus.gallery.framework.abilities.editing.effect.a aVar;
        ArrayList<AvEffect.n> arrayList;
        Object obj;
        Object obj2;
        z3a b;
        Intrinsics.checkNotNullParameter(rtl, "loader");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(r40, "loadIpuBeautyList");
        StringBuilder sb = new StringBuilder("createSession. uri = ");
        sb.append(uri);
        sb.append(", path = ");
        byte[] bArr = 0;
        if (str != null) {
            str2 = hma.l(str);
        } else {
            str2 = null;
        }
        zr2.e(sb, str2, "IpuBeautyProcessor", null);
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
            autoCloseable = galleryApplication.a(z8a.class);
        } else {
            autoCloseable = null;
        }
        z8a z8a = (z8a) autoCloseable;
        if (z8a != null) {
            try {
                c9a a2 = z8a.a.a(z8a, new l9b(), null, t9b.INSTANCE, 5);
                List<com.oplus.gallery.framework.abilities.editing.effect.a> a3 = ((r96) a2).p.a(false, false);
                if (a3 == null) {
                    kg8.K("getAvEffectInfo", "getOrLog:  is null.", null);
                    a3 = null;
                }
                if (a3 != null) {
                    Iterator<T> it = a3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (Intrinsics.areEqual(((com.oplus.gallery.framework.abilities.editing.effect.a) obj).c(), AvEffect.o.f14117a)) {
                            break;
                        }
                    }
                    aVar = (com.oplus.gallery.framework.abilities.editing.effect.a) obj;
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    arrayList = aVar.d();
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    for (AvEffect.n nVar : arrayList) {
                        kg8.i("IpuBeautyProcessor", new u9b(nVar), 2);
                    }
                    for (AvEffect.n nVar2 : arrayList) {
                        ArrayList arrayList2 = this.i;
                        Object c = ydb.c(nVar2.d, FaceBeautyBean.class);
                        Intrinsics.checkNotNullExpressionValue(c, "fromJson(...)");
                        arrayList2.add(c);
                    }
                }
                r96 r96 = (r96) a2;
                this.m = r96.a().n("EditingTrack", IAvTrack.AvTrackType.VIDEO);
                this.l = r96.a().k(uri, str, IAvAsset.AvAssetType.VIDEO);
                this.k = a2;
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        IAvAsset iAvAsset = this.l;
        if (iAvAsset == null || (b = iAvAsset.b()) == null) {
            obj2 = null;
        } else {
            obj2 = b.c(MetadataType.EXTENDED, BeautyExtendDataFinder.EXTENSION_KEY_BEAUTY_INFO);
        }
        m9b beautyExtendData = BeautyExtendDataFinder.INSTANCE.getBeautyExtendData(obj2 instanceof byte[] ? (byte[]) obj2 : bArr);
        this.j = beautyExtendData;
        r40.invoke((r40) this.i, (ArrayList) beautyExtendData);
    }

    public static final List k(s9b s9b, String str) {
        List<com.oplus.gallery.framework.abilities.editing.effect.a> list;
        Object obj;
        eh1 n0;
        c9a c9a = s9b.k;
        if (c9a == null || (n0 = c9a.n0()) == null) {
            list = null;
        } else {
            list = n0.a(false, false);
        }
        if (list == null) {
            kg8.K("getEffectArguments", "getOrLog:  is null.", null);
            list = null;
        }
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((com.oplus.gallery.framework.abilities.editing.effect.a) obj).c().b(), str)) {
                break;
            }
        }
        com.oplus.gallery.framework.abilities.editing.effect.a aVar = (com.oplus.gallery.framework.abilities.editing.effect.a) obj;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.lzl
    public final boolean b(int i, int i2) {
        return true;
    }

    public final void l() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        c9a c9a = this.k;
        if (c9a != null) {
            com.oplus.gallery.framework.abilities.editing.sink.a aVar = this.q;
            if (aVar != null) {
                c9a.X().f12982a.d(IAvSink.AvSinkType.BITMAP, aVar);
                kg8.i("IpuBeautyProcessor", a.INSTANCE, 2);
            }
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
                autoCloseable = galleryApplication.a(z8a.class);
            } else {
                autoCloseable = null;
            }
            z8a z8a = (z8a) autoCloseable;
            if (z8a != null) {
                z8a.r2(c9a.m());
            }
        }
        this.q = null;
        this.k = null;
    }

    @Override // com.oplus.aiunit.vision.lzl
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.lzl
    public final void e() {
    }
}
