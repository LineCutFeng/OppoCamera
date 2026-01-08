package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import com.oplus.gallery.openabilitypage.watermark.operator.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: OliveWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class h8e extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref.ObjectRef<Bundle> $coverBundle;
    final /* synthetic */ Uri $srcUri;
    final /* synthetic */ Uri $tmpPictureDstUri;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h8e(Ref.ObjectRef<Bundle> objectRef, a aVar, Uri uri, Uri uri2) {
        super(0);
        this.$coverBundle = objectRef;
        this.this$0 = aVar;
        this.$srcUri = uri;
        this.$tmpPictureDstUri = uri2;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [android.os.Bundle, T] */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$coverBundle.element = this.this$0.e(this.$srcUri, this.$tmpPictureDstUri);
    }
}
