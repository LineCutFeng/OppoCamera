package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* compiled from: TrackRecordManager.kt */
/* loaded from: classes11.dex */
public final class onm implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pnm f8132a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function5 e;

    /* compiled from: TrackRecordManager.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function2<Long, Integer, Unit> {
        final /* synthetic */ Ref.LongRef $eventTime;
        final /* synthetic */ Ref.IntRef $eventTimeType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.LongRef longRef, Ref.IntRef intRef) {
            super(2);
            this.$eventTime = longRef;
            this.$eventTimeType = intRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
            invoke(l.longValue(), num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j, int i) {
            this.$eventTime.element = j;
            this.$eventTimeType.element = i;
        }
    }

    public onm(pnm pnm, JSONObject jSONObject, String str, String str2, olm olm) {
        this.f8132a = pnm;
        this.b = jSONObject;
        this.c = str;
        this.d = str2;
        this.e = olm;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:129:0x03d3, code lost:
        if (r3 == null) goto L_0x03df;
     */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x040a  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x0463  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0465  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0468  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0517  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x0537  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x05e1  */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x0688  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01a4 A[Catch: JSONException -> 0x020d, TryCatch #5 {JSONException -> 0x020d, blocks: (B:36:0x0169, B:39:0x0171, B:41:0x017b, B:47:0x0189, B:51:0x0192, B:53:0x0198, B:59:0x01a4, B:61:0x01aa, B:64:0x01b9, B:69:0x01e9, B:72:0x01f5, B:73:0x01f9, B:74:0x01fe, B:76:0x0201, B:78:0x0207, B:79:0x020c), top: B:206:0x0169 }] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0201 A[Catch: JSONException -> 0x020d, TryCatch #5 {JSONException -> 0x020d, blocks: (B:36:0x0169, B:39:0x0171, B:41:0x017b, B:47:0x0189, B:51:0x0192, B:53:0x0198, B:59:0x01a4, B:61:0x01aa, B:64:0x01b9, B:69:0x01e9, B:72:0x01f5, B:73:0x01f9, B:74:0x01fe, B:76:0x0201, B:78:0x0207, B:79:0x020c), top: B:206:0x0169 }] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x025a  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x025f  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x027f  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0294  */
    @Override // java.lang.Runnable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
        // Method dump skipped, instructions count: 1695
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.onm.run():void");
    }
}
