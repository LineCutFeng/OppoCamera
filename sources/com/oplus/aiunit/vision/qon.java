package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.b4a;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkCameraPreviewDrawer.kt */
@SourceDebugExtension({"SMAP\nWatermarkCameraPreviewDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkCameraPreviewDrawer.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraPreviewDrawer$doWatermarkEffect$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1#2:160\n*E\n"})
/* loaded from: classes10.dex */
public final class qon extends Lambda implements Function1<b4a, Unit> {
    final /* synthetic */ yde $record;
    final /* synthetic */ c9a $this_apply;
    final /* synthetic */ pon this$0;

    /* compiled from: WatermarkCameraPreviewDrawer.kt */
    @SourceDebugExtension({"SMAP\nWatermarkCameraPreviewDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkCameraPreviewDrawer.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraPreviewDrawer$doWatermarkEffect$1$1$usageScope$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,159:1\n215#2,2:160\n*S KotlinDebug\n*F\n+ 1 WatermarkCameraPreviewDrawer.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraPreviewDrawer$doWatermarkEffect$1$1$usageScope$1\n*L\n89#1:160,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<e4a, Unit> {
        final /* synthetic */ yde $record;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yde yde) {
            super(1);
            this.$record = yde;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
            invoke(e4a);
            return Unit.INSTANCE;
        }

        public final void invoke(e4a e4a) {
            Intrinsics.checkNotNullParameter(e4a, "$this$null");
            for (Map.Entry<String, Object> entry : this.$record.a(null).entrySet()) {
                e4a.a(entry.getValue(), entry.getKey());
                e4a.a(Boolean.FALSE, "should_cached_for_user");
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qon(pon pon, yde yde, c9a c9a) {
        super(1);
        this.this$0 = pon;
        this.$record = yde;
        this.$this_apply = c9a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
        invoke(b4a);
        return Unit.INSTANCE;
    }

    public final void invoke(b4a b4a) {
        AvEffect a2;
        Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
        pon pon = this.this$0;
        Unit unit = null;
        if (pon.f == null) {
            c9a c9a = this.$this_apply;
            IAvTrack iAvTrack = pon.d;
            if (iAvTrack != null) {
                IAvAsset iAvAsset = pon.e;
                pon.f = iAvAsset != null ? c9a.a().c(iAvTrack, iAvAsset, fhm.d, "") : null;
                Unit unit2 = Unit.INSTANCE;
            }
        }
        a4a a4a = this.this$0.f;
        if (a4a != null && (a2 = AvEffect.r.a(this.$record.e())) != null) {
            a aVar = new a(this.$record);
            d4a d4a = this.this$0.g;
            if (d4a != null) {
                b4a.a.d(this.$this_apply.a(), d4a, false, aVar, 6);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.this$0.g = b4a.a.c(this.$this_apply.a(), a4a, a2, false, aVar, 12);
            }
        }
    }
}
