package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsStreamingContext;
import com.oplus.gallery.business_lib.videoedit.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamVideoEditSpecEngine.kt */
/* loaded from: classes8.dex */
public final class drc extends Lambda implements Function1<NvsStreamingContext, Boolean> {
    final /* synthetic */ String $path;
    final /* synthetic */ b this$0;

    /* compiled from: MeicamVideoEditSpecEngine.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $supportSoftDecode;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, long j) {
            super(0);
            this.$supportSoftDecode = z;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[checkVideoSoftSupported] mSupportSoftDecode = ");
            sb.append(this.$supportSoftDecode);
            sb.append(", timeConsuming = ");
            return gg8.a(System.currentTimeMillis(), this.$time, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public drc(String str, b bVar) {
        super(1);
        this.$path = str;
        this.this$0 = bVar;
    }

    public final Boolean invoke(NvsStreamingContext nvsStreamingContext) {
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        long currentTimeMillis = System.currentTimeMillis();
        boolean canDecodeVideoStreamBySoftware = nvsStreamingContext.canDecodeVideoStreamBySoftware(this.$path);
        this.this$0.f13722a.put(this.$path, Boolean.valueOf(canDecodeVideoStreamBySoftware));
        kg8.c("MeicamVideoEditSpecEngine", 3, new a(canDecodeVideoStreamBySoftware, currentTimeMillis));
        return Boolean.valueOf(canDecodeVideoStreamBySoftware);
    }
}
