package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.cobox.codec.frameprovider.impl.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class lb1 extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lb1(int i, a aVar) {
        super(0);
        this.$index = i;
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int i = this.$index;
        String[] strArr = this.this$0.j;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("codecNames");
            strArr = null;
        }
        Uri uri = this.this$0.e.f5416a;
        StringBuilder a2 = be8.a("[enqueueEos] queue EOS failed when obtain input buffer block, index=", i, ", codecNames=");
        a2.append(strArr);
        a2.append(", uri=");
        a2.append(uri);
        return a2.toString();
    }
}
