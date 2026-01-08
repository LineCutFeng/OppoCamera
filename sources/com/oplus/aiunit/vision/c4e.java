package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.b;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveVM.kt */
@SourceDebugExtension({"SMAP\nOliveVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM$applyEffectsToExportedImage$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2607:1\n1#2:2608\n*E\n"})
/* loaded from: classes10.dex */
public final class c4e extends Lambda implements Function2<Bitmap, rba, Unit> {
    final /* synthetic */ Ref.ObjectRef<b> $defaultBitmapWithHdrSink;
    final /* synthetic */ l0e $oliveRecord;
    final /* synthetic */ r52 $overlayGainMapTexture;
    final /* synthetic */ r52 $overlayTexture;
    final /* synthetic */ Function3<Bitmap, Bitmap, Object, Unit> $resultCallback;
    final /* synthetic */ h this$0;

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[applyEffectsToExportedImage], effectBmpSink bitmap wh=");
            zgl.a(this.$bitmap, sb, FileHighlighter.PARAMS_DIVIDER);
            sb.append(this.$bitmap.getHeight());
            return sb.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function3<? super android.graphics.Bitmap, ? super android.graphics.Bitmap, java.lang.Object, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c4e(Function3<? super Bitmap, ? super Bitmap, Object, Unit> function3, h hVar, l0e l0e, Ref.ObjectRef<b> objectRef, r52 r52, r52 r522) {
        super(2);
        this.$resultCallback = function3;
        this.this$0 = hVar;
        this.$oliveRecord = l0e;
        this.$defaultBitmapWithHdrSink = objectRef;
        this.$overlayTexture = r52;
        this.$overlayGainMapTexture = r522;
    }

    public static final void invoke$lambda$1(r52 r52, r52 r522) {
        Intrinsics.checkNotNullParameter(r52, "$overlayTexture");
        r52.recycle();
        if (r522 != null) {
            r522.recycle();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
        invoke(bitmap, rba);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, rba rba) {
        IHdrMetadataPack metadata;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("OliveVM", 3, new a(bitmap));
        Function3<Bitmap, Bitmap, Object, Unit> function3 = this.$resultCallback;
        Object obj = null;
        Bitmap f = rba != null ? rba.f() : null;
        if (!(rba == null || (metadata = rba.getMetadata()) == null)) {
            obj = metadata.getMetadata();
        }
        function3.invoke(bitmap, f, obj);
        a0k.H(this.this$0.f9810a.b, this.$oliveRecord, false, false, 10);
        b bVar = this.$defaultBitmapWithHdrSink.element;
        if (bVar != null) {
            this.this$0.f9810a.b.K(IAvSink.AvSinkType.BITMAP, bVar);
        }
        this.this$0.f9810a.B(new xnh(2, this.$overlayTexture, this.$overlayGainMapTexture));
    }
}
