package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.bf6;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BorderSheet.kt */
@SourceDebugExtension({"SMAP\nBorderSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BorderSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/border/BorderSheet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
/* loaded from: classes10.dex */
public final class n92 extends ljk implements bf6.a {
    public a r;
    public Bitmap s;
    public boolean t;

    /* compiled from: BorderSheet.kt */
    /* loaded from: classes10.dex */
    public interface a {
        Bitmap a(Bitmap bitmap);
    }

    /* compiled from: BorderSheet.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<yyl, Bitmap, Unit> {
        final /* synthetic */ zd6.b $listener;
        final /* synthetic */ n92 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(n92 n92, zd6.b bVar) {
            super(2);
            this.this$0 = n92;
            this.$listener = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(yyl yyl, Bitmap bitmap) {
            invoke(yyl, bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(yyl yyl, Bitmap bitmap) {
            this.this$0.c.b.f = new yyl(bitmap);
            zd6 zd6 = this.this$0.e;
            Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.border.EditorBorderState");
            cf6 cf6 = ((bf6) zd6).q;
            if (cf6 != null) {
                v0m.b(new uo4(cf6, 6));
            }
            n92 n92 = this.this$0;
            n92.Z(n92.c.b.f, bitmap);
            this.this$0.q(this.$listener, true);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        super.A(q8h, photoEditorView, zd6, vn6);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void F() {
        super.F();
        Bitmap w = w(true);
        if (w != null) {
            zd6 zd6 = this.e;
            Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.border.EditorBorderState");
            bf6 bf6 = (bf6) zd6;
            bf6.getClass();
            Intrinsics.checkNotNullParameter(this, "listener");
            bf6.s = this;
            Context t = t();
            Intrinsics.checkNotNullExpressionValue(t, "getContext(...)");
            i92 i92 = new i92(t, w);
            Intrinsics.checkNotNullParameter(i92, "config");
            bf6.p = i92;
            bf6.T();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void K() {
        super.K();
        Bitmap bitmap = this.s;
        if (bitmap != null) {
            yyl yyl = new yyl(bitmap);
            this.c.b.f = yyl;
            this.d.d0(yyl);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        vx4 vx4;
        if (bVar != null) {
            bVar.onPrepared();
        }
        vn6 vn6 = this.c;
        Intrinsics.checkNotNullExpressionValue(vn6, "mAdapter");
        myn myn = this.k;
        Intrinsics.checkNotNullExpressionValue(myn, "mWatermarkProcessor");
        pu puVar = new pu(vn6, myn, new b(this, bVar));
        rtl rtl = this.f;
        a aVar = this.r;
        if (aVar != null) {
            vx4 = new vx4(this.s, aVar);
        } else {
            vx4 = null;
        }
        rtl.b(vx4, puVar);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.bf6.a
    public final void f(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.s = bitmap;
        yyl yyl = new yyl(bitmap);
        this.c.b.f = yyl;
        this.d.d0(yyl);
    }

    @Override // com.oplus.aiunit.vision.bf6.a
    public final void h() {
        this.t = true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
