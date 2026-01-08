package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.khn;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoPlayProductTracker.kt */
@SourceDebugExtension({"SMAP\nVideoPlayProductTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayProductTracker.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/VideoPlayProductTracker$trackStartRender$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
/* loaded from: classes8.dex */
public final class phn extends Lambda implements Function1<Long, Unit> {
    final /* synthetic */ Uri $key;
    final /* synthetic */ khn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public phn(khn khn, Uri uri) {
        super(1);
        this.this$0 = khn;
        this.$key = uri;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        khn.a aVar = (khn.a) this.this$0.c.get(this.$key);
        if (aVar != null) {
            aVar.d = j;
        }
    }
}
