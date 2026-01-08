package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ula;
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
public final class fyj implements ula {
    public PicPrivacyParser b;
    public tla c;
    public ui7 d;
    public ula.a e;

    /* renamed from: a  reason: collision with root package name */
    public int f4341a = -1;
    public final Lazy f = LazyKt.lazy(c.INSTANCE);
    public final Lazy g = LazyKt.lazy(e.INSTANCE);
    public final Lazy h = LazyKt.lazy(new a(this));
    public final Lazy i = LazyKt.lazy(new b(this));
    public final Lazy j = LazyKt.lazy(new d(this));

    /* compiled from: SensitiveMosaicExecutor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<C0196a> {
        final /* synthetic */ fyj this$0;

        /* compiled from: SensitiveMosaicExecutor.kt */
        /* renamed from: com.oplus.aiunit.vision.fyj$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0196a implements PicPrivacyParser.CallBack1 {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ fyj f4342a;

            public C0196a(fyj fyj) {
                this.f4342a = fyj;
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack1
            public final void onFailure(ParseException parseException) {
                Integer num;
                String str;
                tla tla = this.f4342a.c;
                if (tla != null) {
                    tla.a(false, false);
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
                tla tla = this.f4342a.c;
                if (tla != null) {
                    tla.a(z, false);
                }
                nl.f("[onSuccess] it's a sensitive picture? = ", z, "SensitiveMosaicExecutor", null);
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack1
            public final void onTimeout() {
                tla tla = this.f4342a.c;
                if (tla != null) {
                    tla.a(false, true);
                }
                kg8.e("SensitiveMosaicExecutor", "[onTimeout] auto mosaic detected is time out!", null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fyj fyj) {
            super(0);
            this.this$0 = fyj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0196a invoke() {
            return new C0196a(this.this$0);
        }
    }

    /* compiled from: SensitiveMosaicExecutor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ fyj this$0;

        /* compiled from: SensitiveMosaicExecutor.kt */
        /* loaded from: classes10.dex */
        public static final class a implements PicPrivacyParser.CallBack2 {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ fyj f4343a;

            public a(fyj fyj) {
                this.f4343a = fyj;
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
                ui7 ui7 = this.f4343a.d;
                if (ui7 != null) {
                    ui7.a(null, null);
                }
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
            public final void onSuccess(ParseResult parseResult) {
                List<SensitiveRegion> list;
                Integer num;
                Integer num2;
                Intrinsics.checkNotNullParameter(parseResult, "parseResult");
                List<SensitiveRegion> defaultRegions = parseResult.getDefaultRegions();
                fyj fyj = this.f4343a;
                if (fyj.f4341a == 1) {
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
                ui7 ui7 = fyj.d;
                if (ui7 != null) {
                    ui7.a(defaultRegions, list);
                }
            }

            @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
            public final void onTimeout() {
                kg8.o("SensitiveMosaicExecutor", "[onRegionDetect]: onTimeout", null);
                ui7 ui7 = this.f4343a.d;
                if (ui7 != null) {
                    ui7.a(null, null);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(fyj fyj) {
            super(0);
            this.this$0 = fyj;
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
        final /* synthetic */ fyj this$0;

        /* compiled from: SensitiveMosaicExecutor.kt */
        /* loaded from: classes10.dex */
        public static final class a implements PicPrivacyParser.InitCallBack {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ fyj f4344a;

            public a(fyj fyj) {
                this.f4344a = fyj;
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
                fyj fyj = this.f4344a;
                fyj.f4341a = i;
                ula.a aVar = fyj.e;
                if (aVar != null) {
                    aVar.onSuccess(initResult);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(fyj fyj) {
            super(0);
            this.this$0 = fyj;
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

    public final int a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int support = PicPrivacyParser.getSupport(context.getApplicationContext());
        sum.a("[getSupport]:sensitiveMosaicExecutor getSupport is ", support, "SensitiveMosaicExecutor", null);
        return support;
    }

    public final void b(Context context, Bitmap bitmap, tla tla) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = tla;
        PicPrivacyParser picPrivacyParser = new PicPrivacyParser();
        if (bitmap != null) {
            picPrivacyParser.isSensitiveAsync(context, bitmap, "photo", "photo", ((Number) this.f.getValue()).longValue(), (PicPrivacyParser.CallBack1) this.h.getValue());
        }
        this.b = picPrivacyParser;
    }
}
