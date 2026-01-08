package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IpuBeautyProcessor.kt */
@SourceDebugExtension({"SMAP\nIpuBeautyProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IpuBeautyProcessor.kt\ncom/oplus/gallery/pictureeditorpage/base/processor/ipubeauty/IpuBeautyProcessor$addEffect$effectUsageScope$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,369:1\n766#2:370\n857#2,2:371\n1855#2:373\n1856#2:376\n215#3,2:374\n*S KotlinDebug\n*F\n+ 1 IpuBeautyProcessor.kt\ncom/oplus/gallery/pictureeditorpage/base/processor/ipubeauty/IpuBeautyProcessor$addEffect$effectUsageScope$1\n*L\n274#1:370\n274#1:371,2\n274#1:373\n274#1:376\n275#1:374,2\n*E\n"})
/* loaded from: classes10.dex */
public final class q9b extends Lambda implements Function1<e4a, Unit> {
    final /* synthetic */ yde $record;
    final /* synthetic */ s9b this$0;

    /* compiled from: IpuBeautyProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;
        final /* synthetic */ Object $value;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object obj) {
            super(0);
            this.$key = str;
            this.$value = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "addSingleEffect: setArg key = " + this.$key + ", value = " + this.$value;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q9b(yde yde, s9b s9b) {
        super(1);
        this.$record = yde;
        this.this$0 = s9b;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
        invoke(e4a);
        return Unit.INSTANCE;
    }

    public final void invoke(e4a e4a) {
        Intrinsics.checkNotNullParameter(e4a, "$this$null");
        yde yde = this.$record;
        ArrayList<yde> arrayList = new ArrayList();
        for (Object obj : this.$record.m()) {
            if (Intrinsics.areEqual(((yde) obj).e(), yde.e())) {
                arrayList.add(obj);
            }
        }
        s9b s9b = this.this$0;
        yde yde2 = this.$record;
        for (yde yde3 : arrayList) {
            for (Map.Entry<String, Object> entry : yde3.a(s9b.k(s9b, yde2.e())).entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                kg8.c("IpuBeautyProcessor", 3, new a(key, value));
                e4a.a(value, key);
            }
        }
    }
}
