package com.oplus.gallery.business_lib.videoedit;

import android.content.Context;
import android.os.SystemClock;
import androidx.collection.LruCache;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.drc;
import com.oplus.aiunit.vision.erc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.rpc;
import com.oplus.gallery.business_lib.videoedit.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamVideoEditSpecEngine.kt */
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function1<NvsStreamingContext, Boolean> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $path;
    final /* synthetic */ b this$0;

    /* compiled from: MeicamVideoEditSpecEngine.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $gop;
        final /* synthetic */ b.a $info;
        final /* synthetic */ boolean $isGopSizeSupported;
        final /* synthetic */ boolean $softDecodeSupported;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, int i, b.a aVar, boolean z, boolean z2) {
            super(0);
            this.$time = j;
            this.$gop = i;
            this.$info = aVar;
            this.$softDecodeSupported = z;
            this.$isGopSizeSupported = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[checkVideoSupported] time cost: ");
            mu7.b(System.currentTimeMillis(), this.$time, sb, ", gop: ");
            sb.append(this.$gop);
            sb.append(", width: ");
            sb.append(this.$info.f13723a.getWidth());
            sb.append(", height: ");
            sb.append(this.$info.f13723a.getHeight());
            sb.append(", softDecoded: ");
            sb.append(this.$softDecodeSupported);
            sb.append(", isGopSizeValid = ");
            sb.append(this.$isGopSizeSupported);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, String str, Context context) {
        super(1);
        this.this$0 = bVar;
        this.$path = str;
        this.$context = context;
    }

    public final Boolean invoke(NvsStreamingContext nvsStreamingContext) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        long currentTimeMillis = System.currentTimeMillis();
        b.a d = b.d(this.this$0, nvsStreamingContext, this.$path);
        if (d == null) {
            d61.b(currentTimeMillis, new StringBuilder("[checkVideoSupported] NvsFileInfo is null, timeConsuming: "), "MeicamVideoEditSpecEngine", 3);
            return Boolean.FALSE;
        }
        Boolean bool = this.this$0.f13722a.get(this.$path);
        boolean z2 = false;
        if (bool == null) {
            b bVar = this.this$0;
            String str = this.$path;
            Context context = this.$context;
            bVar.getClass();
            Intrinsics.checkNotNullParameter(str, "path");
            Intrinsics.checkNotNullParameter(context, "context");
            Boolean bool2 = bVar.f13722a.get(str);
            if (bool2 != null) {
                z = bool2.booleanValue();
            } else {
                Boolean bool3 = (Boolean) rpc.f9565a.c(context, new drc(str, bVar));
                z = bool3 != null ? bool3.booleanValue() : false;
            }
            bool = Boolean.valueOf(z);
        }
        boolean booleanValue = bool.booleanValue();
        b bVar2 = this.this$0;
        String str2 = this.$path;
        LruCache<String, Integer> lruCache = bVar2.c;
        Integer num = lruCache.get(str2);
        if (num == null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int detectVideoFileKeyframeInterval = nvsStreamingContext.detectVideoFileKeyframeInterval(str2);
            kg8.c("MeicamVideoEditSpecEngine", 3, new erc(detectVideoFileKeyframeInterval, elapsedRealtime));
            lruCache.put(str2, Integer.valueOf(detectVideoFileKeyframeInterval));
            i = detectVideoFileKeyframeInterval;
        } else {
            i = num.intValue();
        }
        boolean z3 = i <= 300;
        kg8.c("MeicamVideoEditSpecEngine", 3, new a(currentTimeMillis, i, d, booleanValue, z3));
        if (booleanValue && z3) {
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }
}
