package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.vn6;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextSheet.kt */
@SourceDebugExtension({"SMAP\nSuperTextSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/recognize/SuperTextSheet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
/* loaded from: classes10.dex */
public final class pjl extends nw1 {
    public final a s = new a(this);

    /* compiled from: SuperTextSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a extends vn6.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ pjl f8535a;

        public a(pjl pjl) {
            this.f8535a = pjl;
        }

        @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.d
        public final void d(yyl yyl) {
            Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            kg8.e("SuperTextSheet", "onPreEffectTextureChanged: text photo decoding has finished.", null);
            t3c.a().post(new yye(this.f8535a, 4));
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        super.A(q8h, photoEditorView, zd6, vn6);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void F() {
        super.F();
        vn6 vn6 = this.c;
        if (vn6 != null) {
            vn6.a(this.s);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void G() {
        vn6 vn6 = this.c;
        if (vn6 != null) {
            vn6.m(this.s);
            vn6.c();
        }
        super.G();
    }

    public final oil e0() {
        qlc qlc;
        boolean z;
        MediaObject h = this.c.h();
        if (h instanceof qlc) {
            qlc = (qlc) h;
        } else {
            qlc = null;
        }
        if (qlc != null) {
            if (qlc.w() != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                qlc = null;
            }
            if (qlc != null) {
                return new oil(qlc);
            }
        }
        kg8.K("SuperTextSheet", "[getSuperTextImageInfo], mediaItem == null", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
