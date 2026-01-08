package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.cc6;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbstractAiIDPhotoBeautySheet.kt */
@SourceDebugExtension({"SMAP\nAbstractAiIDPhotoBeautySheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractAiIDPhotoBeautySheet.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/beauty/AbstractAiIDPhotoBeautySheet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,262:1\n1#2:263\n*E\n"})
/* loaded from: classes10.dex */
public abstract class hp extends m40 {
    public BeautyEntry r;
    public LinkedHashMap s;
    public cc6 t;
    public boolean u;
    public final boolean v = bq4.e("feature_is_support_ipu_beauty", false, 4);
    public boolean w;

    /* compiled from: AbstractAiIDPhotoBeautySheet.kt */
    /* loaded from: classes10.dex */
    public static final class a implements cc6.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hp f5163a;

        public a(hp hpVar) {
            this.f5163a = hpVar;
        }

        @Override // com.oplus.aiunit.vision.cc6.a
        public final void a(BeautyEntry beautyEntry, LinkedHashMap linkedHashMap) {
            Intrinsics.checkNotNullParameter(linkedHashMap, "oneKeyMap");
            hp hpVar = this.f5163a;
            hpVar.r = beautyEntry;
            m40.d0(linkedHashMap);
            hpVar.g0(beautyEntry, linkedHashMap, 1, false);
        }
    }

    public static void f0(hp hpVar, Bitmap bitmap) {
        hpVar.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        yyl yyl = new yyl(bitmap);
        hpVar.g = yyl;
        hpVar.d.d0(yyl);
        BeautyEntry beautyEntry = hpVar.r;
        LinkedHashMap linkedHashMap = hpVar.s;
        Intrinsics.checkNotNull(linkedHashMap);
        m40.d0(linkedHashMap);
        hpVar.g0(beautyEntry, linkedHashMap, 1, false);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        Intrinsics.checkNotNullParameter(q8h, "pictureContext");
        Intrinsics.checkNotNullParameter(photoEditorView, "photoView");
        Intrinsics.checkNotNullParameter(zd6, "editorBase");
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        this.b = q8h;
        this.c = vn6;
        this.f = vn6.h;
        this.d = photoEditorView;
        this.e = zd6;
        this.f6802a = new jy8(q8h.v0(), this);
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void E(boolean z) {
        boolean z2;
        Unit unit;
        Unit unit2;
        Bitmap bitmap;
        Bitmap bitmap2;
        Unit unit3;
        Bitmap bitmap3;
        pe6 pe6;
        zd6 zd6 = this.e;
        boolean z3 = false;
        if (zd6 == null || (pe6 = zd6.h) == null || !(!pe6.t)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            this.w = z;
            HashMap hashMap = null;
            if (z) {
                y40 c0 = c0();
                if (c0 == null || c0.h == null) {
                    unit3 = null;
                } else {
                    PhotoEditorView photoEditorView = this.d;
                    y40 c02 = c0();
                    if (c02 != null) {
                        bitmap3 = c02.f10082a;
                    } else {
                        bitmap3 = null;
                    }
                    photoEditorView.d0(new yyl(bitmap3));
                    unit3 = Unit.INSTANCE;
                }
                if (unit3 == null) {
                    BeautyEntry beautyEntry = this.r;
                    cc6 cc6 = this.t;
                    if (cc6 != null) {
                        hashMap = cc6.R;
                    }
                    Intrinsics.checkNotNull(hashMap);
                    m40.d0(hashMap);
                    g0(beautyEntry, hashMap, 1, false);
                    return;
                }
                return;
            }
            y40 c03 = c0();
            if (c03 == null || (bitmap2 = c03.h) == null) {
                unit = null;
            } else {
                this.d.d0(new yyl(bitmap2));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                y40 c04 = c0();
                if (c04 == null || (bitmap = c04.f10082a) == null) {
                    unit2 = null;
                } else {
                    f0(this, bitmap);
                    unit2 = Unit.INSTANCE;
                }
                if (unit2 == null) {
                    StringBuilder sb = new StringBuilder("[onCompare] imagePack is null: ");
                    if (c0() == null) {
                        z3 = true;
                    }
                    sb.append(z3);
                    sb.append(", bitmap: null");
                    kg8.K("AbstractAiIDPhotoBeautySheet", sb.toString(), null);
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:48:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x015b  */
    @Override // com.oplus.aiunit.vision.ljk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F() {
        /*
        // Method dump skipped, instructions count: 366
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hp.F():void");
    }

    @Override // com.oplus.aiunit.vision.ljk
    public void H(re8.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "jc");
        if (!this.v) {
            this.u = true;
        }
        s(cVar);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public int L(zd6.b bVar) {
        y40 y40;
        boolean z;
        Intrinsics.checkNotNullParameter(bVar, "listener");
        kg8.e("AbstractAiIDPhotoBeautySheet", "onSave, mIsSaving = " + this.j + ", this = " + this, null);
        boolean z2 = true;
        if (this.j) {
            return 1;
        }
        this.j = true;
        y40 c0 = c0();
        Intrinsics.checkNotNull(c0);
        if (c0.f != null) {
            y40 c02 = c0();
            Intrinsics.checkNotNull(c02);
            q6f q6f = c02.f;
            Intrinsics.checkNotNull(q6f);
            Map<BeautyEntry, Integer> map = q6f.b;
            if (map == null || map.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                y40 c03 = c0();
                Intrinsics.checkNotNull(c03);
                q6f q6f2 = c03.f;
                Intrinsics.checkNotNull(q6f2);
                Map<BeautyEntry, Integer> map2 = q6f2.b;
                Intrinsics.checkNotNull(map2);
                for (BeautyEntry beautyEntry : map2.keySet()) {
                    if (beautyEntry.e()) {
                        break;
                    }
                }
            }
        }
        z2 = false;
        y40 c04 = c0();
        if (c04 != null) {
            Bitmap bitmap = c04.f10082a;
            rug rug = c04.d;
            p6f p6f = c04.e;
            cc6 cc6 = this.t;
            Intrinsics.checkNotNull(cc6);
            LinkedHashMap linkedHashMap = cc6.C;
            linkedHashMap.clear();
            for (Map.Entry entry : cc6.B.entrySet()) {
                BeautyEntry beautyEntry2 = (BeautyEntry) entry.getValue();
                if (beautyEntry2 != null && (cc6.V.b() != BeautyFeatureType.LOCAL || beautyEntry2.j > 0)) {
                    linkedHashMap.put(beautyEntry2, Integer.valueOf(beautyEntry2.k));
                }
            }
            y40 = new y40(bitmap, rug, p6f, new q6f(cc6.A, linkedHashMap, cc6.a0), c04.g, c04.h);
        } else {
            y40 = null;
        }
        if (y40 != null) {
            this.c.b.f11340a = y40;
        }
        if (z() || z2) {
            T(bVar);
            return 0;
        }
        kg8.K("AbstractAiIDPhotoBeautySheet", "onSave, texture is no changed!", null);
        q(bVar, false);
        return 3;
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
        Intrinsics.checkNotNullParameter(bVar, "listener");
        q(bVar, true);
        return 0;
    }

    public abstract void g0(BeautyEntry beautyEntry, HashMap hashMap, int i, boolean z);

    public abstract void h0();

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
        Unit unit;
        Unit unit2;
        Bitmap bitmap;
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(cVar, "jc");
        boolean z = true;
        if (this.u) {
            y40 c0 = c0();
            g50 g50 = null;
            if (c0 == null || (bitmap2 = c0.h) == null) {
                unit = null;
            } else {
                yyl yyl = new yyl(bitmap2);
                this.g = yyl;
                this.d.d0(yyl);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                y40 c02 = c0();
                if (c02 == null || (bitmap = c02.f10082a) == null) {
                    unit2 = null;
                } else {
                    f0(this, bitmap);
                    unit2 = Unit.INSTANCE;
                }
                if (unit2 == null) {
                    StringBuilder sb = new StringBuilder("[generateTexture] imagePack is null: ");
                    if (c0() != null) {
                        z = false;
                    }
                    sb.append(z);
                    sb.append(", bitmap: null");
                    kg8.K("AbstractAiIDPhotoBeautySheet", sb.toString(), null);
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
            g50.b(photoEditorView, c0(), false);
            return;
        }
        this.u = true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        boolean z;
        boolean z2;
        Map mutableMap;
        if (this.r != null) {
            LinkedHashMap linkedHashMap = this.s;
            if (linkedHashMap == null || linkedHashMap.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                BeautyEntry beautyEntry = this.r;
                if (beautyEntry == null || !beautyEntry.d()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    return true;
                }
                LinkedHashMap linkedHashMap2 = this.s;
                if (!(linkedHashMap2 == null || (mutableMap = MapsKt.toMutableMap(linkedHashMap2)) == null)) {
                    for (BeautyEntry beautyEntry2 : mutableMap.keySet()) {
                        if (beautyEntry2.d()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void e0() {
    }
}
