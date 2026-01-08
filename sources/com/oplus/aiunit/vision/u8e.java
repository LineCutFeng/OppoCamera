package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.gallery.openabilitypage.watermark.operator.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveWatermarkOperator.kt */
@SourceDebugExtension({"SMAP\nOliveWatermarkOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/OliveWatermarkOperator$removeWatermarkTargetVideoNormal$6\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,729:1\n1#2:730\n*E\n"})
/* loaded from: classes9.dex */
public final class u8e extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref.BooleanRef $isExportCoverSuccess;
    final /* synthetic */ Uri $srcUri;
    final /* synthetic */ Uri $tmpPictureDstUri;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u8e(Ref.BooleanRef booleanRef, Uri uri, a aVar, Uri uri2) {
        super(0);
        this.$isExportCoverSuccess = booleanRef;
        this.$srcUri = uri;
        this.this$0 = aVar;
        this.$tmpPictureDstUri = uri2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable] */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        boolean z;
        Ref.BooleanRef booleanRef = this.$isExportCoverSuccess;
        Uri uri = this.$srcUri;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        ParcelFileDescriptor d = oc7.d(context, uri, "r", "OliveWatermarkOperator");
        if (d != null) {
            try {
                ((m9h) this.this$0.f14306a.getValue()).getClass();
                Bitmap c = m9h.c(d);
                if (c != null) {
                    a aVar = this.this$0;
                    Uri uri2 = this.$srcUri;
                    Uri uri3 = this.$tmpPictureDstUri;
                    ((yrn) aVar.c.getValue()).getClass();
                    z = yrn.b(uri2, c, uri3).a();
                    c.recycle();
                    booleanRef.element = z;
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        z = false;
        booleanRef.element = z;
    }
}
