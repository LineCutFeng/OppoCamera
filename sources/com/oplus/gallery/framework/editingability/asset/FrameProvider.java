package com.oplus.gallery.framework.editingability.asset;

import android.app.Application;
import android.graphics.BitmapFactory;
import com.oplus.aiunit.vision.a95;
import com.oplus.aiunit.vision.b95;
import com.oplus.aiunit.vision.i8a;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.q9a;
import com.oplus.aiunit.vision.s64;
import com.oplus.aiunit.vision.sg1;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.xg1;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FrameProvider.kt */
@SourceDebugExtension({"SMAP\nFrameProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameProvider.kt\ncom/oplus/gallery/framework/editingability/asset/FrameProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,249:1\n1#2:250\n*E\n"})
/* loaded from: classes9.dex */
public final class FrameProvider {

    /* renamed from: a  reason: collision with root package name */
    public final Application f14249a;
    public final sg1 b;
    public final xg1 c;
    public a e;
    public final Lazy d = LazyKt.lazy(new c(this));
    public boolean f = true;

    /* compiled from: FrameProvider.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/editingability/asset/FrameProvider$DecodeResult;", "", "(Ljava/lang/String;I)V", "ERROR_NOT_START_YET", "ERROR_ASSET_INACCESSIBLE", "ERROR_NO_MATCHED_DEMUXER", "ERROR_DECODE_ERROR", IndexProtocol.INDEX_STATE_OK, "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class DecodeResult extends Enum<DecodeResult> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DecodeResult[] $VALUES;
        public static final DecodeResult ERROR_NOT_START_YET = new DecodeResult("ERROR_NOT_START_YET", 0);
        public static final DecodeResult ERROR_ASSET_INACCESSIBLE = new DecodeResult("ERROR_ASSET_INACCESSIBLE", 1);
        public static final DecodeResult ERROR_NO_MATCHED_DEMUXER = new DecodeResult("ERROR_NO_MATCHED_DEMUXER", 2);
        public static final DecodeResult ERROR_DECODE_ERROR = new DecodeResult("ERROR_DECODE_ERROR", 3);
        public static final DecodeResult OK = new DecodeResult(IndexProtocol.INDEX_STATE_OK, 4);

        private static final /* synthetic */ DecodeResult[] $values() {
            return new DecodeResult[]{ERROR_NOT_START_YET, ERROR_ASSET_INACCESSIBLE, ERROR_NO_MATCHED_DEMUXER, ERROR_DECODE_ERROR, OK};
        }

        static {
            DecodeResult[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private DecodeResult(String str, int i) {
        }

        public static EnumEntries<DecodeResult> getEntries() {
            return $ENTRIES;
        }

        public static DecodeResult valueOf(String str) {
            return (DecodeResult) Enum.valueOf(DecodeResult.class, str);
        }

        public static DecodeResult[] values() {
            return (DecodeResult[]) $VALUES.clone();
        }
    }

    /* compiled from: FrameProvider.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final q9a<InputStream, Object> f14250a;
        public final i8a<? super b95, a95> b;
        public final q9a<InputStream, Object> c;
        public i8a<? super b95, a95> d;
        public final q9a<InputStream, Object> e;
        public final i8a<? super b95, a95> f;

        public a() {
            this(null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14250a, aVar.f14250a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6 = 0;
            q9a<InputStream, Object> q9a = this.f14250a;
            if (q9a == null) {
                i = 0;
            } else {
                i = q9a.hashCode();
            }
            int i7 = i * 31;
            i8a<? super b95, a95> i8a = this.b;
            if (i8a == null) {
                i2 = 0;
            } else {
                i2 = i8a.hashCode();
            }
            int i8 = (i7 + i2) * 31;
            q9a<InputStream, Object> q9a2 = this.c;
            if (q9a2 == null) {
                i3 = 0;
            } else {
                i3 = q9a2.hashCode();
            }
            int i9 = (i8 + i3) * 31;
            i8a<? super b95, a95> i8a2 = this.d;
            if (i8a2 == null) {
                i4 = 0;
            } else {
                i4 = i8a2.hashCode();
            }
            int i10 = (i9 + i4) * 31;
            q9a<InputStream, Object> q9a3 = this.e;
            if (q9a3 == null) {
                i5 = 0;
            } else {
                i5 = q9a3.hashCode();
            }
            int i11 = (i10 + i5) * 31;
            i8a<? super b95, a95> i8a3 = this.f;
            if (i8a3 != null) {
                i6 = i8a3.hashCode();
            }
            return i11 + i6;
        }

        public final String toString() {
            return "CodecRuntimeContext(audioEncoder=" + this.f14250a + ", audioDecoder=" + this.b + ", videoEncoder=" + this.c + ", videoDecoder=" + this.d + ", subtitleEncoder=" + this.e + ", subtitleDecoder=" + this.f + ')';
        }

        public a(Object obj) {
            this.f14250a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
        }
    }

    /* compiled from: FrameProvider.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14251a = false;
        public final BitmapFactory.Options b = null;
        public final int c;
        public final int d;

        public b(int i, int i2) {
            this.c = i;
            this.d = i2;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f14251a == (bVar = (b) obj).f14251a && Intrinsics.areEqual(this.b, bVar.b) && this.c == bVar.c && this.d == bVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = Boolean.hashCode(this.f14251a) * 31;
            BitmapFactory.Options options = this.b;
            if (options == null) {
                i = 0;
            } else {
                i = options.hashCode();
            }
            return Integer.hashCode(this.d) + l65.a(this.c, (hashCode + i) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FrameGetOptions(isHighQuality=");
            sb.append(this.f14251a);
            sb.append(", bitmapOps=");
            sb.append(this.b);
            sb.append(", width=");
            sb.append(this.c);
            sb.append(", height=");
            return kj1.a(sb, this.d, ')');
        }
    }

    /* compiled from: FrameProvider.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ FrameProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(FrameProvider frameProvider) {
            super(0);
            this.this$0 = frameProvider;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(t0d.j(this.this$0.b.d()));
        }
    }

    public FrameProvider(Application application, sg1 sg1, xg1 xg1) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(sg1, "asset");
        Intrinsics.checkNotNullParameter(xg1, "codecManager");
        this.f14249a = application;
        this.b = sg1;
        this.c = xg1;
    }

    public final void a() {
        i8a<? super b95, a95> i8a;
        a aVar = this.e;
        if (!(aVar == null || (i8a = aVar.d) == null)) {
            xg1 xg1 = this.c;
            s64 s64 = (s64) xg1.b.getValue();
            synchronized (s64) {
                if (s64.d.size() > s64.c) {
                    s64.e(i8a);
                } else {
                    s64.d(i8a);
                }
            }
            s64 s642 = (s64) xg1.c.getValue();
            synchronized (s642) {
                if (s642.d.size() > s642.c) {
                    s642.e(i8a);
                } else {
                    s642.d(i8a);
                }
            }
            aVar.d = null;
        }
        this.e = null;
    }
}
