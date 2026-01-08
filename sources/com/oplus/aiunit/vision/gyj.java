package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.stdmpp.pixelatesdk.ParseException;
import com.oplus.stdmpp.pixelatesdk.ParseResult;
import com.oplus.stdmpp.pixelatesdk.PicPrivacyParser;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SensitiveMosaicExecutor.kt */
/* loaded from: classes10.dex */
public final class gyj {
    public PicPrivacyParser b;
    public c6d c;
    public v5d d;
    public vla e;

    /* renamed from: a  reason: collision with root package name */
    public int f4850a = -1;
    public final Lazy f = LazyKt.lazy(c.INSTANCE);
    public final Lazy g = LazyKt.lazy(e.INSTANCE);
    public final Lazy h = LazyKt.lazy(new a(this));
    public final Lazy i = LazyKt.lazy(new b(this));
    public final Lazy j = LazyKt.lazy(new d(this));

    /* compiled from: SensitiveMosaicExecutor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<C0222a> {
        final /* synthetic */ gyj this$0;

        /* compiled from: SensitiveMosaicExecutor.kt */
        /* renamed from: com.oplus.aiunit.vision.gyj$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0222a implements PicPrivacyParser.CallBack1 {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ gyj f4851a;

            public C0222a(gyj gyj) {
                this.f4851a = gyj;
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack1
            public final void onFailure(ParseException parseException) {
                Integer num;
                String str;
                c6d c6d = this.f4851a.c;
                if (c6d != null) {
                    d6d.invoke$lambda$3((Bitmap) c6d.f2659a, (w5d) c6d.b, false, false);
                }
                StringBuilder sb = new StringBuilder("[onFailure] a exception happened, code = ");
                if (parseException != null) {
                    num = Integer.valueOf(parseException.getCode());
                } else {
                    num = null;
                }
                sb.append(num);
                sb.append(" msg = ");
                if (parseException != null) {
                    str = parseException.getMessage();
                } else {
                    str = null;
                }
                zr2.e(sb, str, "SensitiveMosaicExecutor", null);
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack1
            public final void onSuccess(boolean z) {
                c6d c6d = this.f4851a.c;
                if (c6d != null) {
                    d6d.invoke$lambda$3((Bitmap) c6d.f2659a, (w5d) c6d.b, z, false);
                }
                nl.f("[onSuccess] it's a sensitive picture? = ", z, "SensitiveMosaicExecutor", null);
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack1
            public final void onTimeout() {
                c6d c6d = this.f4851a.c;
                if (c6d != null) {
                    d6d.invoke$lambda$3((Bitmap) c6d.f2659a, (w5d) c6d.b, false, true);
                }
                kg8.e("SensitiveMosaicExecutor", "[onTimeout] auto mosaic detected is time out!", null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gyj gyj) {
            super(0);
            this.this$0 = gyj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0222a invoke() {
            return new C0222a(this.this$0);
        }
    }

    /* compiled from: SensitiveMosaicExecutor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ gyj this$0;

        /* compiled from: SensitiveMosaicExecutor.kt */
        /* loaded from: classes10.dex */
        public static final class a implements PicPrivacyParser.CallBack2 {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ gyj f4852a;

            public a(gyj gyj) {
                this.f4852a = gyj;
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
            public final void onFailure(ParseException parseException) {
                Integer num;
                String str;
                StringBuilder sb = new StringBuilder("[onRegionDetected]: onFailure code=");
                if (parseException != null) {
                    num = Integer.valueOf(parseException.getCode());
                } else {
                    num = null;
                }
                sb.append(num);
                sb.append(" message=");
                if (parseException != null) {
                    str = parseException.getMessage();
                } else {
                    str = null;
                }
                sb.append(str);
                kg8.o("SensitiveMosaicExecutor", sb.toString(), null);
                v5d v5d = this.f4852a.d;
                if (v5d != null) {
                    v5d.a(null, null);
                }
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
            public final void onSuccess(ParseResult parseResult) {
                List<SensitiveRegion> list;
                Integer num;
                Integer num2;
                Intrinsics.checkNotNullParameter(parseResult, "parseResult");
                List<SensitiveRegion> defaultRegions = parseResult.getDefaultRegions();
                gyj gyj = this.f4852a;
                if (gyj.f4850a == 1) {
                    list = null;
                } else {
                    list = parseResult.getOptionRegions();
                }
                StringBuilder sb = new StringBuilder("[onSuccess] defaultRegions.size = ");
                if (defaultRegions != null) {
                    num = Integer.valueOf(defaultRegions.size());
                } else {
                    num = null;
                }
                sb.append(num);
                sb.append(" optionRegions.size = ");
                if (list != null) {
                    num2 = Integer.valueOf(list.size());
                } else {
                    num2 = null;
                }
                yn.c(sb, num2, "SensitiveMosaicExecutor", null);
                v5d v5d = gyj.d;
                if (v5d != null) {
                    v5d.a(defaultRegions, list);
                }
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
            public final void onTimeout() {
                kg8.o("SensitiveMosaicExecutor", "[onRegionDetect]: onTimeout", null);
                v5d v5d = this.f4852a.d;
                if (v5d != null) {
                    v5d.a(null, null);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gyj gyj) {
            super(0);
            this.this$0 = gyj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: SensitiveMosaicExecutor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Long> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(bq4.g("mosaic_detect_sensitive_timeout", 1500));
        }
    }

    /* compiled from: SensitiveMosaicExecutor.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<a> {
        final /* synthetic */ gyj this$0;

        /* compiled from: SensitiveMosaicExecutor.kt */
        /* loaded from: classes10.dex */
        public static final class a implements PicPrivacyParser.InitCallBack {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ gyj f4853a;

            public a(gyj gyj) {
                this.f4853a = gyj;
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.InitCallBack
            public final void onFailure(ParseException parseException) {
                Integer num;
                String str;
                StringBuilder sb = new StringBuilder("[initAsync]: onFailure code=");
                if (parseException != null) {
                    num = Integer.valueOf(parseException.getCode());
                } else {
                    num = null;
                }
                sb.append(num);
                sb.append(" message=");
                if (parseException != null) {
                    str = parseException.getMessage();
                } else {
                    str = null;
                }
                sb.append(str);
                kg8.o("SensitiveMosaicExecutor", sb.toString(), null);
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.InitCallBack
            public final void onSuccess(PicPrivacyParser.InitResult initResult) {
                Integer num;
                Integer num2;
                int i;
                StringBuilder sb = new StringBuilder("[initAsync]: onSuccess skillVersion=");
                if (initResult != null) {
                    num = Integer.valueOf(initResult.skillVersion);
                } else {
                    num = null;
                }
                sb.append(num);
                sb.append(" serviceVersion=");
                if (initResult != null) {
                    num2 = Integer.valueOf(initResult.serviceVersion);
                } else {
                    num2 = null;
                }
                yn.c(sb, num2, "SensitiveMosaicExecutor", null);
                if (initResult != null) {
                    i = initResult.skillVersion;
                } else {
                    i = 0;
                }
                gyj gyj = this.f4853a;
                gyj.f4850a = i;
                vla vla = gyj.e;
                if (vla != null) {
                    vla.onSuccess(initResult);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(gyj gyj) {
            super(0);
            this.this$0 = gyj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: SensitiveMosaicExecutor.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Long> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(bq4.g("mosaic_parse_sensitive_region_timeout", 30000));
        }
    }
}
