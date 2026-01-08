package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class o4e extends Lambda implements Function3<Long, Bitmap, rba, Unit> {
    final /* synthetic */ Continuation<vod> $it;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.vod> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o4e(Continuation<? super vod> continuation) {
        super(3);
        this.$it = continuation;
    }

    public final void invoke(long j, Bitmap bitmap, rba rba) {
        IHdrMetadataPack metadata;
        Object obj = null;
        if (bitmap == null) {
            kg8.l("OliveVM", 3, "downloadOriginalBitmap result is null", null);
            this.$it.resumeWith(Result.m99constructorimpl(new vod(null, j, null, null)));
            return;
        }
        kg8.b("OliveVM", 3, "downloadOriginalBitmap from getNoWatermarkOriginalCoverBitmap");
        Continuation<vod> continuation = this.$it;
        Bitmap f = rba != null ? rba.f() : null;
        if (!(rba == null || (metadata = rba.getMetadata()) == null)) {
            obj = metadata.getMetadata();
        }
        continuation.resumeWith(Result.m99constructorimpl(new vod(bitmap, j, f, obj)));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Bitmap bitmap, rba rba) {
        invoke(l.longValue(), bitmap, rba);
        return Unit.INSTANCE;
    }
}
