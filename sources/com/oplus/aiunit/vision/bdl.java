package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.httpdns.IpInfo;

/* compiled from: StrategyInterceptor.kt */
/* loaded from: classes6.dex */
public final class bdl extends Lambda implements Function1<String, Integer> {
    final /* synthetic */ cdl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bdl(cdl cdl) {
        super(1);
        this.this$0 = cdl;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(String str) {
        return Integer.valueOf(invoke(str));
    }

    public final int invoke(String str) {
        d0a d0a;
        Float f;
        Intrinsics.checkNotNullParameter(str, IpInfo.COLUMN_IP);
        kha kha = this.this$0.c;
        kha.getClass();
        Intrinsics.checkNotNullParameter(str, GalleryOpenProvider.COLUMN_ADDRESS);
        if ((str.length() == 0) || (d0a = kha.b) == null) {
            return 0;
        }
        Intrinsics.checkNotNullParameter(str, IpInfo.COLUMN_IP);
        Pair<String, String> a2 = d0a.a(str);
        LinkedHashMap linkedHashMap = d0a.d;
        return (int) ((!linkedHashMap.containsKey(a2) || (f = (Float) linkedHashMap.get(a2)) == null) ? 0.0f : f.floatValue());
    }
}
