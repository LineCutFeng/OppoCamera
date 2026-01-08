package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.aiunit.vision.gbj;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;
import com.oplus.decoder.Image;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.screennail.PreviewScreenNail;
import com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorPhotoDataAdapter.java */
/* loaded from: classes10.dex */
public final class vn6 {

    /* renamed from: a  reason: collision with root package name */
    public final ewn f11337a;
    public final q8h c;
    public qlc e;
    public final tu2 g;
    public final rtl h;
    public final boolean m;
    public final g b = new g();
    public Uri d = null;
    public String f = null;
    public final LinkedList i = new LinkedList();
    public final LinkedList j = new LinkedList();
    public boolean k = false;
    public boolean l = false;
    public String n = null;

    /* compiled from: EditorPhotoDataAdapter.java */
    /* loaded from: classes10.dex */
    public class a implements na1.c<yyl> {
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.na1.c
        public final void a(yyl yyl) {
            yyl yyl2 = yyl;
            kg8.e("EditorPhotoDataAdapter", "[onDone]", null);
            vn6 vn6 = vn6.this;
            synchronized (vn6) {
                for (e eVar : vn6.i) {
                    eVar.c(yyl2);
                }
            }
        }
    }

    /* compiled from: EditorPhotoDataAdapter.java */
    /* loaded from: classes10.dex */
    public class b implements gbj.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ zd6.b f11339a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(zd6.b bVar) {
            this.f11339a = bVar;
        }

        @Override // com.oplus.aiunit.vision.gbj.a
        public final void a(int i) {
            zd6.b bVar = this.f11339a;
            if (bVar != null) {
                bVar.a(i);
            }
        }

        @Override // com.oplus.aiunit.vision.gbj.a
        public final void b(Uri uri, fue fue, fue fue2, String str, Bitmap bitmap) {
            WatermarkPattern watermarkPattern;
            boolean z;
            nwn nwn;
            zd6.b bVar = this.f11339a;
            if (bVar != null) {
                bVar.b(uri, fue, fue2, bitmap);
            }
            vn6 vn6 = vn6.this;
            sua sua = vn6.b.f11340a;
            if (sua instanceof isn) {
                jsn jsn = ((isn) sua).e;
                if (jsn == null || (nwn = jsn.b) == null) {
                    watermarkPattern = null;
                } else {
                    watermarkPattern = nwn.f7819a;
                }
                if (watermarkPattern == WatermarkPattern.PATTERN_PRIVACY) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Context applicationContext = vn6.c.v0().getApplicationContext();
                    if (applicationContext == null) {
                        kg8.K("EditorPhotoDataAdapter", "updatePrivacyWatermarkState, context is null", null);
                        return;
                    }
                    aqa aqa = (aqa) ((GalleryApplication) applicationContext).a(aqa.class);
                    if (aqa == null) {
                        kg8.K("EditorPhotoDataAdapter", "updatePrivacyWatermarkState, watermarkAbility is null", null);
                        return;
                    }
                    u3i u3 = aqa.u3();
                    if (u3 == null) {
                        kg8.K("EditorPhotoDataAdapter", "updatePrivacyWatermarkState, privacyWatermarkAbility is null", null);
                        return;
                    }
                    qlc g = fwb.g(uri);
                    if (g == null) {
                        kg8.K("EditorPhotoDataAdapter", "updatePrivacyWatermarkState, mediaItem is null", null);
                        return;
                    }
                    u3.k(g);
                    yfa.b(aqa);
                }
            }
        }
    }

    /* compiled from: EditorPhotoDataAdapter.java */
    /* loaded from: classes10.dex */
    public interface c {
        void a();

        void b();
    }

    /* compiled from: EditorPhotoDataAdapter.java */
    /* loaded from: classes10.dex */
    public interface d extends e {
        void a(yyl yyl);

        void b(PreviewScreenNail previewScreenNail);

        void d(yyl yyl);
    }

    /* compiled from: EditorPhotoDataAdapter.java */
    /* loaded from: classes10.dex */
    public interface e {
        void c(yyl yyl);
    }

    /* compiled from: EditorPhotoDataAdapter.java */
    /* loaded from: classes10.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public sua f11340a;
        public PreviewScreenNail b;
        public HashMap<EditCacheType, h16> c;
        public HashMap<EditCacheType, h16> d;
        public yyl e;
        public yyl f;

        public final void a(EditCacheType editCacheType, h16 h16) {
            if (this.d == null) {
                this.d = new HashMap<>();
            }
            this.d.put(editCacheType, h16);
        }

        public final void b(EditCacheType editCacheType, h16 h16) {
            if (this.c == null) {
                this.c = new HashMap<>();
            }
            if (!this.c.containsKey(editCacheType)) {
                this.c.put(editCacheType, h16);
                return;
            }
            kg8.n("EditorPhotoDataAdapter", "addPreExtendResource has same key " + editCacheType);
        }

        public final h16 c(EditCacheType editCacheType) {
            HashMap<EditCacheType, h16> hashMap = this.d;
            if (hashMap == null) {
                return null;
            }
            return hashMap.get(editCacheType);
        }
    }

    public vn6(q8h q8h, boolean z) {
        this.c = null;
        this.g = null;
        this.h = null;
        this.m = false;
        this.c = q8h;
        this.h = new rtl(q8h);
        this.g = new tu2(q8h.v0(), hashCode(), z);
        this.f11337a = new ewn(q8h.v0(), z);
        this.m = z;
    }

    public final synchronized void a(d dVar) {
        this.i.add(dVar);
    }

    public final boolean b() {
        tu2 tu2 = this.g;
        if (!tu2.b.b()) {
            return false;
        }
        for (Map.Entry entry : tu2.c.entrySet()) {
            if (!((eia) entry.getValue()).b()) {
                return false;
            }
        }
        return true;
    }

    public final void c() {
        this.g.a();
        ewn ewn = this.f11337a;
        ewn.d.a();
        Bitmap bitmap = ewn.c;
        if (bitmap != null) {
            bitmap.recycle();
        }
        ewn.e.clear();
    }

    public final yyl d() {
        g gVar = this.b;
        yyl yyl = gVar.f;
        if (yyl == null) {
            yyl yyl2 = gVar.e;
            if (yyl2 != null) {
                yyl yyl3 = new yyl(yyl2);
                gVar.f = yyl3;
                return yyl3;
            }
            kg8.I("EditorPhotoDataAdapter", "copyPreEffectTextureAsPostEffectTexture, can not find valid Texture!");
        }
        return yyl;
    }

    public final void e() {
        String e2 = this.g.b.b.e();
        if (!TextUtils.isEmpty(e2)) {
            tt7 tt7 = new tt7(e2);
            if (tt7.e() && tt7.q()) {
                pv7.q(tt7);
            }
        }
    }

    public final yyl f(re8.c cVar, int i) {
        g gVar = this.b;
        yyl yyl = gVar.f;
        if (yyl != null) {
            return yyl;
        }
        hv4 hv4 = new hv4(gVar.e, i);
        if (!hv4.a(cVar)) {
            return yyl;
        }
        yyl c2 = hv4.b(cVar);
        gVar.f = c2;
        return c2;
    }

    public final Bitmap g() {
        g4j k;
        Bitmap bitmap = this.g.d;
        if ((bitmap == null || bitmap.isRecycled()) && (k = k()) != null) {
            return k.c;
        }
        return bitmap;
    }

    public final MediaObject h() {
        qlc qlc = this.e;
        if (qlc != null) {
            return qlc;
        }
        Uri uri = this.d;
        if (uri != null) {
            return j45.g(j45.c(uri, null));
        }
        return null;
    }

    public final boolean i(EditCacheType editCacheType) {
        tu2 tu2 = this.g;
        tu2.getClass();
        Intrinsics.checkNotNullParameter(editCacheType, "key");
        xl7 xl7 = (xl7) tu2.c.get(editCacheType);
        if (xl7 != null) {
            return xl7.k();
        }
        return false;
    }

    public final Bitmap j() {
        Bitmap bitmap;
        Bitmap bitmap2;
        pzl pzl = this.g.b;
        synchronized (pzl) {
            String e2 = pzl.b.e();
            bitmap = null;
            if (!TextUtils.isEmpty(e2)) {
                tt7 tt7 = new tt7(e2);
                if (tt7.e() && tt7.q()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                        if (!pzl.c) {
                            bitmap2 = BitmapFactory.decodeFile(e2);
                        } else if (pzl.d >= pzl.f8759a.size()) {
                            kg8.n("TextureStack", "loadTmpFile, mNeedAlphaChannel=true, mPtr=" + pzl.d + ">=mStack.size()");
                            kg8.d("TextureStack", "loadTmpFile, time: " + (System.currentTimeMillis() - currentTimeMillis));
                        } else {
                            dzl dzl = pzl.f8759a.get(pzl.d);
                            if (dzl == null) {
                                kg8.n("TextureStack", "loadTmpFile, mNeedAlphaChannel=true, entry==null.");
                                kg8.d("TextureStack", "loadTmpFile, time: " + (System.currentTimeMillis() - currentTimeMillis));
                            } else {
                                bitmap2 = Bitmap.createBitmap(dzl.e, dzl.f, Bitmap.Config.ARGB_8888);
                                if (!Image.readBitmapFromStream(bitmap2, e2)) {
                                    bitmap2 = null;
                                }
                            }
                        }
                        if (bitmap2 != null) {
                            bitmap2 = w85.l(bitmap2);
                        }
                        bitmap = bitmap2;
                        StringBuilder sb = new StringBuilder("loadTmpFile, time: ");
                        kg8 kg8 = kg8.f6299a;
                        sb.append(System.currentTimeMillis() - currentTimeMillis);
                        kg8.d("TextureStack", sb.toString());
                    } catch (IllegalArgumentException e3) {
                        kg8.M("TextureStack", e3);
                        kg8.d("TextureStack", "loadTmpFile, time: " + (System.currentTimeMillis() - currentTimeMillis));
                    }
                }
            }
        }
        return bitmap;
    }

    public final g4j k() {
        return this.g.d();
    }

    public final g4j l() {
        tu2 tu2 = this.g;
        g4j l = tu2.b.e();
        if (l != null) {
            tu2.b(l.c);
            tu2.c(l, pu2.INSTANCE);
            tu2.e = l;
        } else {
            l = null;
        }
        if (l == null || l.c == null) {
            return null;
        }
        r(l);
        LinkedHashMap linkedHashMap = l.g;
        HashMap<EditCacheType, h16> hashMap = this.b.d;
        if (hashMap != null) {
            hashMap.values().forEach(new tn6());
            hashMap.clear();
            hashMap.putAll(linkedHashMap);
        }
        return l;
    }

    public final synchronized void m(d dVar) {
        this.i.remove(dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0146  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean n(com.oplus.aiunit.vision.zd6.b r19) {
        /*
        // Method dump skipped, instructions count: 352
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vn6.n(com.oplus.aiunit.vision.zd6$b):boolean");
    }

    public final boolean o(pil pil, zd6.b bVar, gbj.a aVar) {
        if (this.h.c(new o97(pil, this.f, this.c.v0(), this.d, this.n, aVar), new na1.c(bVar) { // from class: com.oplus.aiunit.vision.un6
            public final /* synthetic */ boolean b = false;
            public final /* synthetic */ zd6.b c;

            {
                this.c = r2;
            }

            @Override // com.oplus.aiunit.vision.na1.c
            public final void a(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                boolean z = this.b;
                vn6 vn6 = vn6.this;
                if (z) {
                    vn6.c();
                } else {
                    vn6.getClass();
                }
                zd6.b bVar2 = this.c;
                if (bVar2 != null) {
                    bVar2.c(true);
                }
            }
        }) != null) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:19:0x0015 */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [long] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p(android.graphics.Bitmap r8) {
        /*
            r7 = this;
            java.lang.String r0 = "saveTmpFile, time: "
            java.lang.String r1 = "TextureStack"
            com.oplus.aiunit.vision.tu2 r7 = r7.g
            com.oplus.aiunit.vision.pzl r7 = r7.b
            com.oplus.aiunit.vision.ex7 r2 = r7.b
            java.lang.String r2 = r2.e()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L_0x0015
            goto L_0x0046
        L_0x0015:
            long r3 = java.lang.System.currentTimeMillis()
            boolean r7 = r7.c     // Catch: Exception -> 0x002e, all -> 0x002c
            if (r7 != 0) goto L_0x0021
            com.oplus.decoder.Image.saveBitmapAsBmp(r8, r2)     // Catch: Exception -> 0x002e, all -> 0x002c
            goto L_0x0024
        L_0x0021:
            com.oplus.decoder.Image.saveBitmapAsStream(r8, r2)     // Catch: Exception -> 0x002e, all -> 0x002c
        L_0x0024:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            com.oplus.aiunit.vision.kg8 r8 = com.oplus.aiunit.vision.kg8.f6299a
            goto L_0x0037
        L_0x002c:
            r7 = move-exception
            goto L_0x0047
        L_0x002e:
            r7 = move-exception
            com.oplus.aiunit.vision.kg8.M(r1, r7)     // Catch: all -> 0x002c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
        L_0x0037:
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            r7.append(r5)
            java.lang.String r7 = r7.toString()
            com.oplus.aiunit.vision.kg8.d(r1, r7)
        L_0x0046:
            return
        L_0x0047:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r0)
            com.oplus.aiunit.vision.kg8 r0 = com.oplus.aiunit.vision.kg8.f6299a
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            r8.append(r5)
            java.lang.String r8 = r8.toString()
            com.oplus.aiunit.vision.kg8.d(r1, r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vn6.p(android.graphics.Bitmap):void");
    }

    public final g4j q() {
        tu2 tu2 = this.g;
        g4j n = tu2.b.a();
        if (n != null) {
            tu2.b(n.c);
            tu2.c(n, ru2.INSTANCE);
            tu2.e = n;
        } else {
            n = null;
        }
        if (n == null || n.c == null) {
            return null;
        }
        r(n);
        LinkedHashMap linkedHashMap = n.g;
        HashMap<EditCacheType, h16> hashMap = this.b.d;
        if (hashMap != null) {
            hashMap.values().forEach(new tn6());
            hashMap.clear();
            hashMap.putAll(linkedHashMap);
        }
        return n;
    }

    public final void r(g4j g4j) {
        yyl yyl = new yyl(g4j.c);
        g gVar = this.b;
        yyl yyl2 = gVar.e;
        yyl yyl3 = gVar.f;
        gVar.e = yyl;
        gVar.f = null;
        synchronized (this) {
            for (d dVar : this.i) {
                dVar.d(yyl);
            }
        }
        if (yyl2 != null) {
            yyl2.i();
        }
        if (yyl3 != null) {
            yyl3.i();
        }
    }

    public final void s(yyl yyl) {
        kg8.A("EditorPhotoDataAdapter", "[uploadTexture] texture = " + yyl);
        v6n v6n = new v6n(yyl);
        qi8.d("EditorPhotoDataAdapter.uploadTexture");
        this.h.b(v6n, new a());
        qi8.g();
    }

    /* compiled from: EditorPhotoDataAdapter.java */
    /* loaded from: classes10.dex */
    public static class f implements d {
        @Override // com.oplus.aiunit.vision.vn6.d
        public void a(yyl yyl) {
        }

        @Override // com.oplus.aiunit.vision.vn6.d
        public void b(PreviewScreenNail previewScreenNail) {
        }

        @Override // com.oplus.aiunit.vision.vn6.e
        public void c(yyl yyl) {
        }

        @Override // com.oplus.aiunit.vision.vn6.d
        public void d(yyl yyl) {
        }
    }
}
