package com.oplus.gallery.framework.abilities.caching.xqip;

import com.oplus.aiunit.vision.av2;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n7o;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.z1a;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheJob.kt */
/* loaded from: classes9.dex */
public final class XqipCacheJob {

    /* renamed from: a  reason: collision with root package name */
    public final String f14078a;
    public final av2 b;
    public LoadingStatus c = LoadingStatus.PREPARED;
    public final a d;

    /* compiled from: XqipCacheJob.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheJob$LoadingStatus;", "", "(Ljava/lang/String;I)V", "PREPARED", "LOADING", "STOPPED", "COMPLETED", "FAILED", "cachingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class LoadingStatus extends Enum<LoadingStatus> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LoadingStatus[] $VALUES;
        public static final LoadingStatus PREPARED = new LoadingStatus("PREPARED", 0);
        public static final LoadingStatus LOADING = new LoadingStatus("LOADING", 1);
        public static final LoadingStatus STOPPED = new LoadingStatus("STOPPED", 2);
        public static final LoadingStatus COMPLETED = new LoadingStatus("COMPLETED", 3);
        public static final LoadingStatus FAILED = new LoadingStatus("FAILED", 4);

        private static final /* synthetic */ LoadingStatus[] $values() {
            return new LoadingStatus[]{PREPARED, LOADING, STOPPED, COMPLETED, FAILED};
        }

        static {
            LoadingStatus[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private LoadingStatus(String str, int i) {
        }

        public static EnumEntries<LoadingStatus> getEntries() {
            return $ENTRIES;
        }

        public static LoadingStatus valueOf(String str) {
            return (LoadingStatus) Enum.valueOf(LoadingStatus.class, str);
        }

        public static LoadingStatus[] values() {
            return (LoadingStatus[]) $VALUES.clone();
        }
    }

    /* compiled from: XqipCacheJob.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ XqipCacheJob this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(XqipCacheJob xqipCacheJob) {
            super(0);
            this.this$0 = xqipCacheJob;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "start xqipCacheToken=" + this.this$0.f14078a + ", cachePrepareOptions=" + this.this$0.b;
        }
    }

    /* compiled from: XqipCacheJob.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ XqipCacheJob this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(XqipCacheJob xqipCacheJob) {
            super(0);
            this.this$0 = xqipCacheJob;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "start fail. unknown storageType=" + this.this$0.b.d;
        }
    }

    /* compiled from: XqipCacheJob.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ XqipCacheJob this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(XqipCacheJob xqipCacheJob) {
            super(0);
            this.this$0 = xqipCacheJob;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "stop xqipCacheToken=" + this.this$0.f14078a + ", cachePrepareOptions=" + this.this$0.b;
        }
    }

    public XqipCacheJob(String str, av2 av2, n7o n7o, z1a z1a, yca yca) {
        a aVar;
        Intrinsics.checkNotNullParameter(str, "xqipCacheToken");
        Intrinsics.checkNotNullParameter(av2, "cachePrepareOptions");
        Intrinsics.checkNotNullParameter(n7o, "xqipCache");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        this.f14078a = str;
        this.b = av2;
        if (e8k.b(av2.d)) {
            aVar = new o(av2, n7o, z1a, yca);
        } else if (Intrinsics.areEqual(str, "XQIP-ALL-MEM")) {
            aVar = new d(av2, n7o, z1a, yca);
        } else {
            aVar = new p(av2, n7o, z1a, yca);
        }
        this.d = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001e, code lost:
        if (r0 == null) goto L_0x0020;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r3 = this;
            com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob$a r0 = new com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob$a
            r0.<init>(r3)
            java.lang.String r1 = "XqipCacheJob"
            r2 = 2
            com.oplus.aiunit.vision.kg8.i(r1, r0, r2)
            com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob$LoadingStatus r0 = com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob.LoadingStatus.LOADING
            r3.c = r0
            com.oplus.gallery.framework.abilities.caching.xqip.a r0 = r3.d
            if (r0 == 0) goto L_0x0020
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x001c
            com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob$LoadingStatus r0 = com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob.LoadingStatus.COMPLETED
            goto L_0x001e
        L_0x001c:
            com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob$LoadingStatus r0 = com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob.LoadingStatus.FAILED
        L_0x001e:
            if (r0 != 0) goto L_0x002a
        L_0x0020:
            com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob$b r0 = new com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob$b
            r0.<init>(r3)
            com.oplus.aiunit.vision.kg8.i(r1, r0, r2)
            com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob$LoadingStatus r0 = com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob.LoadingStatus.FAILED
        L_0x002a:
            r3.c = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob.a():void");
    }

    public final void b() {
        kg8.i("XqipCacheJob", new c(this), 2);
        a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
        if (this.c != LoadingStatus.FAILED) {
            this.c = LoadingStatus.STOPPED;
        }
    }
}
