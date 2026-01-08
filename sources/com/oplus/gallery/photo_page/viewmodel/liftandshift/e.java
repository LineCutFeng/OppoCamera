package com.oplus.gallery.photo_page.viewmodel.liftandshift;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mpb;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.u0g;
import com.oplus.aiunit.vision.umb;
import com.oplus.gallery.foundation.liftandshift.common.ThumbImageType;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function0<a> {
    final /* synthetic */ b this$0;

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends LnSOperator {
        public final /* synthetic */ b d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, mpb mpb, umb umb) {
            super(mpb, umb);
            this.d = bVar;
        }

        @Override // com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator
        public final boolean a(Bitmap bitmap, qlc qlc) {
            boolean z;
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Lazy<String> lazy = b.D;
            b bVar = this.d;
            bVar.getClass();
            if (bitmap.getWidth() < 120 || bitmap.getHeight() < 48) {
                kg8.H("PhotoLnSViewModel", 3, u0g.INSTANCE);
                return false;
            }
            qlc q = bVar.q();
            if (q == null || qlc.F() != q.F()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                kg8.G(3, "PhotoLnSViewModel", "[canResBeLnsDetected] photo has changed after load bitmap");
                return false;
            } else if (CoroutineScopeKt.isActive(bVar)) {
                return true;
            } else {
                kg8.l("PhotoLnSViewModel", 3, "[canResBeLnsDetected] job is canceled, so return", null);
                return false;
            }
        }

        @Override // com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator
        public final Size e(ThumbImageType thumbImageType, Size size) {
            Intrinsics.checkNotNullParameter(thumbImageType, "type");
            Intrinsics.checkNotNullParameter(size, "originBitmapSize");
            Lazy<String> lazy = b.D;
            return this.d.u(thumbImageType, size);
        }

        @Override // com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator
        public final void g() {
            Lazy<String> lazy = b.D;
            this.d.m("liftAndShift detect timeout");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a invoke() {
        b bVar = this.this$0;
        Lazy<String> lazy = b.D;
        umb r = this.this$0.r();
        return new a(this.this$0, (mpb) bVar.z.getValue(), r);
    }
}
