package com.oplus.aiunit.vision;

import android.content.Context;
import android.hardware.DataSpace;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.io.InputStream;
import kotlin.Result;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DefaultDynamicRangeTransformDataProvider.kt */
@SourceDebugExtension({"SMAP\nDefaultDynamicRangeTransformDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultDynamicRangeTransformDataProvider.kt\ncom/oplus/gallery/cobox/hdr/impl/DefaultDynamicRangeTransformDataProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n1#2:70\n*E\n"})
/* loaded from: classes8.dex */
public final class ba5 implements h06 {
    public byte[] b;
    public final Object c = new Object();

    @Override // com.oplus.aiunit.vision.h06
    public final byte[] a(Context context, qu quVar) {
        Integer num;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("", "mediaPath");
        Intrinsics.checkNotNullParameter(quVar, TtmlNode.TAG_METADATA);
        Object a2 = quVar.a("livephoto-micro-video-dataspace");
        Object obj = null;
        if (a2 instanceof Integer) {
            num = (Integer) a2;
        } else {
            num = null;
        }
        if (num == null) {
            return null;
        }
        if (DataSpace.getTransfer(num.intValue()) == 33554432) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        synchronized (this.c) {
            byte[] bArr = this.b;
            if (bArr != null) {
                return bArr;
            }
            Result.Companion companion = Result.Companion;
            InputStream open = context.getAssets().open("collage/hdr_default.gamma");
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            byte[] readBytes = ByteStreamsKt.readBytes(open);
            CloseableKt.closeFinally(open, null);
            Object r5 = Result.m99constructorimpl(readBytes);
            Throwable r0 = Result.m102exceptionOrNullimpl(r5);
            if (r0 != null) {
                cj.c("DefaultHdrTransformDataProvider", r0, aa5.INSTANCE);
            }
            if (!Result.m105isFailureimpl(r5)) {
                obj = r5;
            }
            byte[] bArr2 = (byte[]) obj;
            this.b = bArr2;
            return bArr2;
        }
    }
}
