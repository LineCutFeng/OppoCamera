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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionProxyImpl.kt */
@SourceDebugExtension({"SMAP\nAiCompositionProxyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionProxyImpl$callAiCompositionAlgo$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,670:1\n1#2:671\n*E\n"})
/* loaded from: classes10.dex */
public final class rx extends Lambda implements Function1<b4a, Unit> {
    final /* synthetic */ sy $aiCompositionRecord;
    final /* synthetic */ c9a $this_apply;
    final /* synthetic */ Ref.ObjectRef<d4a> $usage;
    final /* synthetic */ px this$0;

    /* compiled from: AiCompositionProxyImpl.kt */
    @SourceDebugExtension({"SMAP\nAiCompositionProxyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionProxyImpl$callAiCompositionAlgo$2$1$usageScope$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,670:1\n215#2,2:671\n*S KotlinDebug\n*F\n+ 1 AiCompositionProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionProxyImpl$callAiCompositionAlgo$2$1$usageScope$1\n*L\n345#1:671,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<e4a, Unit> {
        final /* synthetic */ sy $aiCompositionRecord;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(sy syVar) {
            super(1);
            this.$aiCompositionRecord = syVar;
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
            for (Map.Entry<String, Object> entry : this.$aiCompositionRecord.a(null).entrySet()) {
                e4a.a(entry.getValue(), entry.getKey());
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rx(px pxVar, sy syVar, Ref.ObjectRef<d4a> objectRef, c9a c9a) {
        super(1);
        this.this$0 = pxVar;
        this.$aiCompositionRecord = syVar;
        this.$usage = objectRef;
        this.$this_apply = c9a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
        invoke(b4a);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [com.oplus.aiunit.vision.d4a, T] */
    public final void invoke(b4a b4a) {
        AvEffect a2;
        Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
        px pxVar = this.this$0;
        if (pxVar.o == null) {
            c9a c9a = this.$this_apply;
            IAvTrack iAvTrack = pxVar.m;
            if (iAvTrack != null) {
                IAvAsset iAvAsset = pxVar.n;
                pxVar.o = iAvAsset != null ? c9a.a().c(iAvTrack, iAvAsset, fhm.d, "") : null;
                Unit unit = Unit.INSTANCE;
            }
        }
        a4a a4a = this.this$0.o;
        if (a4a != null && (a2 = AvEffect.r.a(this.$aiCompositionRecord.e())) != null) {
            this.$usage.element = b4a.a.c(this.$this_apply.a(), a4a, a2, false, new a(this.$aiCompositionRecord), 12);
        }
    }
}
