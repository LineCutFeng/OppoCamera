package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.UIMsg;
import com.oplus.aiunit.vision.hb8;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FrameProviderManagerImpl.kt */
@SourceDebugExtension({"SMAP\nFrameProviderManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameProviderManagerImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/FrameProviderManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,266:1\n1855#2,2:267\n*S KotlinDebug\n*F\n+ 1 FrameProviderManagerImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/FrameProviderManagerImpl\n*L\n161#1:267,2\n*E\n"})
/* loaded from: classes8.dex */
public final class cb8 implements bb8 {
    public static final k38 h = new k38(960, (int) UIMsg.MsgDefine.MSG_NETWORK_CHANNEL);
    public static final k38 i = new k38((int) VideoUtils.VIDEO_RESOLUTION_1920, (int) VideoUtils.VIDEO_RESOLUTION_1080);

    /* renamed from: a  reason: collision with root package name */
    public final ly3 f2705a;
    public final xj9 b;
    public final Executor c;
    public final i06 d;
    public final ArrayList e = new ArrayList();
    public final Object f = new Object();
    public boolean g;

    /* compiled from: FrameProviderManagerImpl.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a LOW = new a("LOW", 0);
        public static final a MEDIUM = new a("MEDIUM", 1);
        public static final a HIGH = new a("HIGH", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{LOW, MEDIUM, HIGH};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: FrameProviderManagerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final wa8 f2706a;
        public final a b;

        public b(xa8 xa8, a aVar) {
            Intrinsics.checkNotNullParameter(xa8, "frameProvider");
            Intrinsics.checkNotNullParameter(aVar, "codecMemoryLevel");
            this.f2706a = xa8;
            this.b = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f2706a, bVar.f2706a) && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f2706a.hashCode() * 31);
        }

        public final String toString() {
            return "FrameProviderRecord(frameProvider=" + this.f2706a + ", codecMemoryLevel=" + this.b + ")";
        }
    }

    /* compiled from: FrameProviderManagerImpl.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2707a;

        static {
            int[] iArr = new int[ContentType.values().length];
            try {
                iArr[ContentType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ContentType.AUDIO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ContentType.WATERMARK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f2707a = iArr;
        }
    }

    /* compiled from: FrameProviderManagerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] already released";
        }
    }

    /* compiled from: FrameProviderManagerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] stop frameProvider failed";
        }
    }

    /* compiled from: FrameProviderManagerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] release frameProvider failed";
        }
    }

    /* compiled from: FrameProviderManagerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[obtainFrameProvider] ignore, released";
        }
    }

    static {
        new k38(3840, 2160);
    }

    public cb8(ly3 ly3, xj9 xj9, Executor executor, i06 i06) {
        Intrinsics.checkNotNullParameter(ly3, "context");
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(executor, "gxExecutor");
        Intrinsics.checkNotNullParameter(i06, "dynamicRangeTransformer");
        this.f2705a = ly3;
        this.b = xj9;
        this.c = executor;
        this.d = i06;
        new LinkedHashMap();
    }

    public static a a(ib8 ib8) {
        int i2 = c.f2707a[ib8.d.ordinal()];
        if (i2 == 1) {
            return a.MEDIUM;
        }
        if (i2 == 2) {
            hb8 hb8 = ib8.e;
            Intrinsics.checkNotNull(hb8, "null cannot be cast to non-null type com.oplus.gallery.cobox.codec.frameprovider.FrameProviderOutputSpec.VideoOutputSpec");
            long c2 = c(((hb8.c) hb8).f5001a);
            if (c2 <= c(h)) {
                return a.LOW;
            }
            if (c2 <= c(i)) {
                return a.MEDIUM;
            }
            return a.HIGH;
        } else if (i2 != 3) {
            return a.LOW;
        } else {
            return a.LOW;
        }
    }

    public static long c(k38 k38) {
        if (Float.isNaN(k38.b()) || Float.isNaN(k38.a())) {
            return 0;
        }
        return ((long) k38.b()) * ((long) k38.a());
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c3  */
    @Override // com.oplus.aiunit.vision.bb8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object W4(com.oplus.aiunit.vision.ib8 r5) {
        /*
        // Method dump skipped, instructions count: 246
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cb8.W4(com.oplus.aiunit.vision.ib8):java.lang.Object");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        xa8 xa8;
        Unit unit;
        synchronized (this.f) {
            if (this.g) {
                cj.g("FrameProviderManagerImpl", null, d.INSTANCE);
                return;
            }
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                Result.Companion companion = Result.Companion;
                wa8 wa8 = bVar.f2706a;
                if (wa8 instanceof xa8) {
                    xa8 = (xa8) wa8;
                } else {
                    xa8 = null;
                }
                if (xa8 != null) {
                    if (!xa8.stop()) {
                        cj.d("FrameProviderManagerImpl", null, e.INSTANCE, 2);
                    }
                    xa8.release();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Throwable r3 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(unit));
                if (r3 != null) {
                    cj.c("FrameProviderManagerImpl", r3, f.INSTANCE);
                }
            }
            this.e.clear();
            this.g = true;
            Unit unit2 = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.bb8
    public final void k5(xa8 xa8) {
        Intrinsics.checkNotNullParameter(xa8, "frameProvider");
        synchronized (this.f) {
            if (this.g) {
                cj.g("FrameProviderManagerImpl", null, db8.INSTANCE);
                return;
            }
            CollectionsKt.removeAll((List) this.e, (Function1) new eb8(xa8));
            if (!xa8.stop()) {
                cj.d("FrameProviderManagerImpl", null, fb8.INSTANCE, 2);
            }
            xa8.release();
            if (Unit.INSTANCE == null) {
                cj.d("FrameProviderManagerImpl", null, gb8.INSTANCE, 2);
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
