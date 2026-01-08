package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.jci;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsAiIDPhotoPresentationSheet.kt */
/* loaded from: classes10.dex */
public abstract class ok extends m40 {
    public Handler r;
    public rug s;
    public p6f t;
    public q6f u;
    public vy4 v;
    public boolean w;
    public boolean x;
    public tz1 y;

    /* compiled from: AbsAiIDPhotoPresentationSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a implements re8.a<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final ok f8091a;

        public a(ok okVar) {
            Intrinsics.checkNotNullParameter(okVar, "sheet");
            this.f8091a = okVar;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean a(re8.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "jc");
            return true;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final Object b(re8.c cVar) {
            p9b p9b;
            jci.a aVar;
            Intrinsics.checkNotNullParameter(cVar, "jc");
            if (cVar.b) {
                return null;
            }
            tz1 tz1 = this.f8091a.y;
            if (tz1 != null) {
                tz1.d();
            }
            p40 b0 = this.f8091a.b0();
            if (!(b0 == null || (p9b = b0.e) == null || (aVar = p9b.c) == null)) {
                aVar.cancel();
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean onRelease() {
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        n4a n4a;
        Bitmap bitmap;
        this.b = q8h;
        this.c = vn6;
        Intrinsics.checkNotNull(vn6);
        this.f = vn6.h;
        this.d = photoEditorView;
        this.e = zd6;
        this.f6802a = new jy8(this.b.v0(), this);
        Handler handler = new Handler(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.r = handler;
        boolean z = false;
        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
            n4a = new q8j();
        } else {
            n4a = new g5j();
        }
        if (n4a.b() == BeautyFeatureType.LOCAL) {
            if (bq4.f("beauty_component_version", -1) != -1) {
                z = true;
            }
            if (z) {
                tz1 tz1 = new tz1(this.f);
                tz1.c();
                y40 c0 = c0();
                if (c0 != null) {
                    bitmap = c0.f10082a;
                } else {
                    bitmap = null;
                }
                tz1.e(bitmap);
                this.y = tz1;
            }
        }
        y40 c02 = c0();
        if (c02 != null) {
            this.s = c02.d;
            this.t = c02.e;
            this.u = c02.f;
            this.v = c02.g;
        }
        g0();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        this.w = true;
        super.D();
    }

    @Override // com.oplus.aiunit.vision.m40, com.oplus.aiunit.vision.ljk
    public final void G() {
        super.G();
        this.f.a(new a(this));
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void H(re8.c cVar) {
        a02 a02;
        tz1 tz1;
        sz1 b;
        p40 b0 = b0();
        if (b0 != null) {
            lzl a2 = b0.a();
            if (a2 instanceof a02) {
                a02 = (a02) a2;
            } else {
                a02 = null;
            }
            if (!(a02 == null || (tz1 = this.y) == null || (b = tz1.b()) == null)) {
                b.f();
            }
            lzl a3 = b0.a();
            if (a3 != null) {
                a3.c(null, 0, 0);
            }
        }
        s(cVar);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void J() {
        lzl a2;
        this.p = null;
        p40 b0 = b0();
        if (b0 != null && (a2 = b0.a()) != null) {
            a2.f();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        Bitmap bitmap;
        if (this.j) {
            return 1;
        }
        this.j = true;
        boolean z = z();
        Bitmap bitmap2 = null;
        kg8.e(x(), "onSave: hasModified = " + z, null);
        y40 c0 = c0();
        if (c0 != null) {
            bitmap = c0.f10082a;
        } else {
            bitmap = null;
        }
        rug rug = this.s;
        p6f p6f = this.t;
        q6f q6f = this.u;
        vy4 vy4 = this.v;
        y40 c02 = c0();
        if (c02 != null) {
            bitmap2 = c02.h;
        }
        this.c.b.f11340a = new y40(bitmap, rug, p6f, q6f, vy4, bitmap2);
        if (!z) {
            q(bVar, false);
            return 3;
        }
        T(bVar);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void O() {
        lzl a2;
        V();
        p40 b0 = b0();
        if (b0 != null && (a2 = b0.a()) != null) {
            a2.j();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void P(boolean z) {
        yyl yyl = this.g;
        if (yyl != null) {
            if (!z) {
                yyl.k(true);
            } else {
                yyl.j();
            }
            PhotoEditorView photoEditorView = this.d;
            if (photoEditorView != null) {
                photoEditorView.t();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        q(bVar, true);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void W() {
        this.e.J(false);
    }

    public final y40 e0(rug rug, p6f p6f, vy4 vy4) {
        Bitmap bitmap;
        q6f q6f;
        y40 c0 = c0();
        if (c0 != null) {
            bitmap = c0.f10082a;
        } else {
            bitmap = null;
        }
        y40 c02 = c0();
        if (c02 != null) {
            q6f = c02.f;
        } else {
            q6f = null;
        }
        return new y40(bitmap, rug, p6f, q6f, vy4);
    }

    public final Handler f0() {
        Handler handler = this.r;
        if (handler != null) {
            return handler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiHandler");
        return null;
    }

    public abstract void g0();

    @Override // com.oplus.aiunit.vision.ljk, com.oplus.aiunit.vision.kae
    public final void k(yyl yyl) {
        super.k(yyl);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
        Unit unit;
        n4a n4a;
        lzl lzl;
        a02 a02;
        sz1 sz1;
        BeautyEntry beautyEntry;
        Map<BeautyEntry, Integer> map;
        Map<BeautyEntry, Integer> map2;
        p40 b0;
        s9b s9b;
        boolean z;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(cVar, "jc");
        if (this.x) {
            y40 c0 = c0();
            g50 g50 = null;
            if (c0 == null || (bitmap = c0.f10082a) == null) {
                unit = null;
            } else {
                a0(bitmap);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                String x = x();
                StringBuilder sb = new StringBuilder("[recover] imagePack is null: ");
                if (c0() == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(", bitmap: null");
                kg8.K(x, sb.toString(), null);
            }
            q6f q6f = this.u;
            if (q6f != null) {
                Map<BeautyEntry, Integer> map3 = q6f.b;
                Intrinsics.checkNotNull(map3);
                m40.d0(map3);
                y40 c02 = c0();
                Intrinsics.checkNotNull(c02);
                this.g = new yyl(c02.f10082a);
                if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
                    n4a = new q8j();
                } else {
                    n4a = new g5j();
                }
                if (n4a.b() == BeautyFeatureType.IPU) {
                    q6f q6f2 = this.u;
                    if (!(q6f2 == null || (map2 = q6f2.b) == null || q6f2.f8831a == null || (b0 = b0()) == null)) {
                        lzl a2 = b0.a();
                        if (a2 instanceof s9b) {
                            s9b = (s9b) a2;
                        } else {
                            s9b = null;
                        }
                        if (s9b != null) {
                            pk pkVar = new pk(this);
                            Intrinsics.checkNotNullParameter(map2, "beautyConfigMap");
                            s9b.r = pkVar;
                            s9b.i(new y9b(s9b, false, true, map2));
                        }
                    }
                } else {
                    p40 b02 = b0();
                    if (b02 != null) {
                        lzl = b02.a();
                    } else {
                        lzl = null;
                    }
                    if (lzl instanceof a02) {
                        a02 = (a02) lzl;
                    } else {
                        a02 = null;
                    }
                    if (a02 != null) {
                        tz1 tz1 = this.y;
                        if (tz1 != null) {
                            sz1 = tz1.b();
                        } else {
                            sz1 = null;
                        }
                        yyl yyl = this.g;
                        q6f q6f3 = this.u;
                        if (q6f3 != null) {
                            beautyEntry = q6f3.f8831a;
                        } else {
                            beautyEntry = null;
                        }
                        if (q6f3 != null) {
                            map = q6f3.b;
                        } else {
                            map = null;
                        }
                        a02.k(sz1, yyl, beautyEntry, map, this);
                    }
                }
            }
            zd6 zd6 = this.e;
            Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoBaseState");
            g50 g502 = ((yb6) zd6).q;
            if (g502 != null) {
                g50 = g502;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoPreviewManager");
            }
            PhotoEditorView photoEditorView = this.d;
            Intrinsics.checkNotNullExpressionValue(photoEditorView, "mPhotoView");
            g50.b(photoEditorView, e0(this.s, this.t, this.v), false);
            return;
        }
        this.x = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0067 A[ADDED_TO_REGION] */
    @Override // com.oplus.aiunit.vision.ljk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean z() {
        /*
            r7 = this;
            com.oplus.aiunit.vision.y40 r0 = r7.c0()
            r1 = 0
            if (r0 == 0) goto L_0x000a
            com.oplus.aiunit.vision.rug r0 = r0.d
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.oplus.aiunit.vision.rug r2 = r7.s
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0044
            java.lang.String r5 = r0.f9636a
            java.lang.String r6 = r2.f9636a
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L_0x0047
            int r5 = r0.b
            int r6 = r2.b
            if (r5 != r6) goto L_0x0047
            int r5 = r0.c
            int r6 = r2.c
            if (r5 != r6) goto L_0x0047
            int r5 = r0.d
            int r6 = r2.d
            if (r5 != r6) goto L_0x0047
            int r5 = r0.e
            int r6 = r2.e
            if (r5 != r6) goto L_0x0047
            boolean r5 = r0.f
            boolean r6 = r2.f
            if (r5 != r6) goto L_0x0047
            int r0 = r0.g
            int r2 = r2.g
            if (r0 != r2) goto L_0x0047
            r0 = r4
            goto L_0x0048
        L_0x0044:
            r0.getClass()
        L_0x0047:
            r0 = r3
        L_0x0048:
            r0 = r0 ^ r4
            com.oplus.aiunit.vision.y40 r2 = r7.c0()
            if (r2 == 0) goto L_0x0051
            com.oplus.aiunit.vision.p6f r1 = r2.e
        L_0x0051:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.oplus.aiunit.vision.p6f r7 = r7.t
            if (r7 == 0) goto L_0x0060
            int r1 = r1.f8358a
            int r7 = r7.f8358a
            if (r1 != r7) goto L_0x0063
            r7 = r4
            goto L_0x0064
        L_0x0060:
            r1.getClass()
        L_0x0063:
            r7 = r3
        L_0x0064:
            r7 = r7 ^ r4
            if (r0 != 0) goto L_0x0069
            if (r7 == 0) goto L_0x006a
        L_0x0069:
            r3 = r4
        L_0x006a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ok.z():boolean");
    }
}
