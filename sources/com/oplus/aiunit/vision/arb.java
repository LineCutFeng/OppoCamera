package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.cutoutEffect.Sprite;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LnSEffectImpl.kt */
@SourceDebugExtension({"SMAP\nLnSEffectImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSEffectImpl.kt\ncom/oplus/gallery/photo_page/ui/section/liftandshift/LnSEffectImpl$preDrag$callback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1082:1\n1864#2,3:1083\n*S KotlinDebug\n*F\n+ 1 LnSEffectImpl.kt\ncom/oplus/gallery/photo_page/ui/section/liftandshift/LnSEffectImpl$preDrag$callback$1\n*L\n834#1:1083,3\n*E\n"})
/* loaded from: classes9.dex */
public final class arb extends Lambda implements Function0<Unit> {
    final /* synthetic */ hu5 $endListener;
    final /* synthetic */ rqb this$0;

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ rqb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rqb rqb) {
            super(0);
            this.this$0 = rqb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[preDrag] onEnd return gestureState=" + this.this$0.q;
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[preDrag] onEnd";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public arb(hu5 hu5, rqb rqb) {
        super(0);
        this.$endListener = hu5;
        this.this$0 = rqb;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(rqb rqb) {
        Intrinsics.checkNotNullParameter(rqb, "this$0");
        if (rqb.q != fqb.PRE_DRAG) {
            kg8.P("LnSEffectImpl_Domestic", null, new a(rqb), 2);
            return;
        }
        ArrayList<Sprite> arrayList = rqb.b;
        if (arrayList != null) {
            int i = 0;
            for (Object obj : arrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Sprite sprite = (Sprite) obj;
                if (rqb.f.contains(Integer.valueOf(i))) {
                    sprite.f13285a = Sprite.a(0.0f);
                    sprite.i = false;
                    sprite.e();
                }
                i = i2;
            }
        }
        kg8.i("LnSEffectImpl_Domestic", b.INSTANCE, 2);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        hu5 hu5 = this.$endListener;
        i4b i4b = new i4b(this.this$0);
        pxf pxf = (pxf) hu5;
        pxf.getClass();
        int i = PhotoLnSSection.F;
        PhotoLnSSection photoLnSSection = pxf.f8734a;
        Intrinsics.checkNotNullParameter(photoLnSSection, "this$0");
        tkb tkb = pxf.b;
        Intrinsics.checkNotNullParameter(tkb, "$launchParams");
        PointF pointF = pxf.c;
        Intrinsics.checkNotNullParameter(pointF, "$touchPoint");
        Intrinsics.checkNotNullParameter(i4b, "dragOpts");
        photoLnSSection.c0(new szf(photoLnSSection, tkb, pointF, i4b));
    }
}
