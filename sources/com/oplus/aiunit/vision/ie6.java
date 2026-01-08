package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.jq5;
import com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorBaseSuperTextUIController.kt */
/* loaded from: classes10.dex */
public abstract class ie6 extends zm6 {
    public final q8h C;
    public final ViewGroup D;
    public mq5 E;

    /* compiled from: EditorBaseSuperTextUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<DocType, Unit> {
        final /* synthetic */ ie6 this$0;

        /* compiled from: EditorBaseSuperTextUIController.kt */
        /* renamed from: com.oplus.aiunit.vision.ie6$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0254a extends Lambda implements Function0<Unit> {
            final /* synthetic */ rtb $docConvertingDialogHelper;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0254a(rtb rtb) {
                super(0);
                this.$docConvertingDialogHelper = rtb;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$docConvertingDialogHelper.e(0);
            }
        }

        /* compiled from: EditorBaseSuperTextUIController.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ rtb $docConvertingDialogHelper;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(rtb rtb) {
                super(0);
                this.$docConvertingDialogHelper = rtb;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$docConvertingDialogHelper.a(0);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ie6 ie6) {
            super(1);
            this.this$0 = ie6;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DocType docType) {
            invoke(docType);
            return Unit.INSTANCE;
        }

        public final void invoke(DocType docType) {
            pil a0;
            Bitmap bitmap;
            Intrinsics.checkNotNullParameter(docType, "it");
            rtb rtb = new rtb(this.this$0.c, docType.getLoadingTitleId());
            zd6 zd6 = this.this$0.p;
            he6 he6 = zd6 instanceof he6 ? (he6) zd6 : null;
            if (he6 != null) {
                C0254a aVar = new C0254a(rtb);
                b bVar = new b(rtb);
                Intrinsics.checkNotNullParameter(docType, "docType");
                Intrinsics.checkNotNullParameter(aVar, "onConvertStart");
                Intrinsics.checkNotNullParameter(bVar, "onConvertFinish");
                ljk ljk = he6.g;
                nw1 nw1 = ljk instanceof nw1 ? (nw1) ljk : null;
                if (nw1 == null || (a0 = nw1.a0()) == null || (bitmap = a0.d.f2823a) == null) {
                    kg8.K("EditorBaseSuperTextState", "convertDocument, can not get bitmap", null);
                } else {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(he6.u, Dispatchers.getIO(), null, new fe6(aVar, he6, bitmap, docType, new ge6(bVar, he6, docType), null), 2, null);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ie6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
        this.C = q8h;
        this.D = viewGroup;
    }

    public abstract View A0();

    public final void B0() {
        q8h q8h = this.C;
        if (q8h.r0().isFinishing() || q8h.r0().isDestroyed()) {
            kg8.o("EditorBaseSuperTextUIController", "[showDocConvertDialog] fail, because activity is finishing or destroyed", null);
            return;
        }
        if (this.E == null) {
            this.E = new mq5(q8h.r0());
            Unit unit = Unit.INSTANCE;
        }
        mq5 mq5 = this.E;
        if (mq5 != null) {
            mq5.f7282a = new a(this);
        }
        mq5 mq52 = this.E;
        if (mq52 != null) {
            View A0 = A0();
            kq5 kq5 = mq52.c;
            if (kq5 != null) {
                kq5.g = A0;
                vnb vnb = ((jq5.a) kq5.h.getValue()).f5998a;
                if (vnb != null) {
                    an1.n(vnb);
                }
            }
            mq52.d.b(mq52.b);
        }
    }
}
