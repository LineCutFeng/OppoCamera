package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import com.oplus.stdmpp.pixelatesdk.PicPrivacyParser;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MosaicSensitiveDetector.kt */
@SourceDebugExtension({"SMAP\nMosaicSensitiveDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicSensitiveDetector.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/detection/MosaicSensitiveDetector$onSensitiveDetectorInitialized$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,509:1\n1#2:510\n*E\n"})
/* loaded from: classes10.dex */
public final class d6d extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ w5d this$0;

    /* compiled from: MosaicSensitiveDetector.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSensitiveDetectorInitialized] no preview Bitmap";
        }
    }

    /* compiled from: MosaicSensitiveDetector.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSensitive;
        final /* synthetic */ boolean $isTimeOut;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, boolean z2) {
            super(0);
            this.$isSensitive = z;
            this.$isTimeOut = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSensitiveDetectorInitialized] invalidSensitive, isSensitive=" + this.$isSensitive + ", isTimeOut=" + this.$isTimeOut;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d6d(w5d w5d) {
        super(1);
        this.this$0 = w5d;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$3(Bitmap bitmap, w5d w5d, boolean z, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(w5d, "this$0");
        if (!z || z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            kg8.c("MosaicSensitiveDetector", 3, new b(z, z2));
            bitmap.recycle();
            w5d.e(MosaicStatus.SensitiveDetection.h.f14837a);
            return;
        }
        Size size = new Size(bitmap.getWidth(), bitmap.getHeight());
        bitmap.recycle();
        gyj gyj = w5d.g;
        gyj.d = new v5d(size, w5d);
        PicPrivacyParser picPrivacyParser = gyj.b;
        if (picPrivacyParser != null) {
            picPrivacyParser.parseSensitiveRegionsAsync(((Number) gyj.g.getValue()).longValue(), (PicPrivacyParser.CallBack2) gyj.i.getValue());
        } else {
            kg8.o("SensitiveMosaicExecutor", "[parseSensitiveRegionAsync] need init picture privacy parser", null);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        if (bitmap == null) {
            w5d w5d = this.this$0;
            kg8.H("MosaicSensitiveDetector", 3, a.INSTANCE);
            w5d.e(MosaicStatus.SensitiveDetection.e.f14834a);
            return;
        }
        w5d w5d2 = this.this$0;
        gyj gyj = w5d2.g;
        Context context = w5d2.f11565a;
        c6d c6d = new c6d(bitmap, w5d2);
        gyj.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        gyj.c = c6d;
        PicPrivacyParser picPrivacyParser = new PicPrivacyParser();
        picPrivacyParser.isSensitiveAsync(context, bitmap, "photo", "photo", ((Number) gyj.f.getValue()).longValue(), (PicPrivacyParser.CallBack1) gyj.h.getValue());
        gyj.b = picPrivacyParser;
    }
}
