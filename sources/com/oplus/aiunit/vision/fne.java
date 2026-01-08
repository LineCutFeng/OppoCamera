package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.ArrayMap;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OutputVM.kt */
@SourceDebugExtension({"SMAP\nOutputVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutputVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/OutputVM$notifySaveFile$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1347:1\n1#2:1348\n*E\n"})
/* loaded from: classes10.dex */
public final class fne extends Lambda implements Function3<Bitmap, rba, Integer, Unit> {
    final /* synthetic */ Ref.IntRef $requestCode;
    final /* synthetic */ gme this$0;

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Ref.IntRef $requestCode;
        final /* synthetic */ int $responseCode;
        final /* synthetic */ gme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, int i, Bitmap bitmap, gme gme) {
            super(0);
            this.$requestCode = intRef;
            this.$responseCode = i;
            this.$bitmap = bitmap;
            this.this$0 = gme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[notifySaveFile] contentEditSink onFrameReceived, requestCode:");
            sb.append(this.$requestCode.element);
            sb.append(" responseCode:");
            sb.append(this.$responseCode);
            sb.append(" bitmap:");
            zgl.a(this.$bitmap, sb, '*');
            rpb.a(this.$bitmap, sb, " , finalSaveData = ");
            sb.append(this.this$0.j);
            sb.append(" .");
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fne(Ref.IntRef intRef, gme gme) {
        super(3);
        this.$requestCode = intRef;
        this.this$0 = gme;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba, Integer num) {
        invoke(bitmap, rba, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, rba rba, int i) {
        ArrayMap<String, Object> arrayMap;
        ArrayMap<String, Object> arrayMap2;
        ArrayMap<String, Object> arrayMap3;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("OutputVM", 3, new a(this.$requestCode, i, bitmap, this.this$0));
        if (this.$requestCode.element == i) {
            gme gme = this.this$0;
            d dVar = gme.i;
            if (dVar != null) {
                gme.f9810a.b.K(IAvSink.AvSinkType.OUTPUT, dVar);
            }
            laj laj = this.this$0.j;
            if (!(laj == null || (arrayMap3 = laj.f6685a) == null)) {
                arrayMap3.put("KEY_HDR_IMAGE_CONTENT_FOR_CONTENT_EDIT", rba);
            }
            laj laj2 = this.this$0.j;
            if (!(laj2 == null || (arrayMap2 = laj2.f6685a) == null)) {
                arrayMap2.put("KEY_CONTENT_EDIT_BITMAP", bitmap);
            }
            laj laj3 = this.this$0.j;
            if (!(laj3 == null || (arrayMap = laj3.f6685a) == null)) {
                Object t = this.this$0.f9810a.b.t(MetadataType.EXTENDED, "hdr.transform.data");
                arrayMap.put("key_hdr_transform_metadata", t instanceof byte[] ? (byte[]) t : null);
            }
            laj laj4 = this.this$0.j;
            if (laj4 != null) {
                gme.p(this.this$0, laj4);
            }
            xpa xpa = this.this$0.c;
            if (xpa != null) {
                Boolean bool = Boolean.FALSE;
                Unit unit = (Unit) han.d(xpa, "OperatingVM/CollectContentEdit", bool, bool);
                return;
            }
            return;
        }
        w52.r(bitmap);
    }
}
