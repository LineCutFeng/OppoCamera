package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.codec.language.Soundex;

/* compiled from: SyncInfoIgnoreStrategy.kt */
@SourceDebugExtension({"SMAP\nSyncInfoIgnoreStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncInfoIgnoreStrategy.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncInfoIgnoreStrategy\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n29#2:114\n81#3:115\n1#4:116\n*S KotlinDebug\n*F\n+ 1 SyncInfoIgnoreStrategy.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/SyncInfoIgnoreStrategy\n*L\n62#1:114\n62#1:115\n*E\n"})
/* loaded from: classes9.dex */
public final class pml {
    public static final Lazy<Long> b = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final String f8571a;

    /* compiled from: SyncInfoIgnoreStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Long> {
        public static final a INSTANCE = new a();

        /* compiled from: SyncInfoIgnoreStrategy.kt */
        /* renamed from: com.oplus.aiunit.vision.pml$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0390a extends Lambda implements Function0<String> {
            final /* synthetic */ Object $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0390a(Object obj) {
                super(0);
                this.$it = obj;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "multipleIgnoreEffectiveTimeInMs init, time is " + this.$it;
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            long j;
            Object c = po3.c(po3.f8587a, "cloud_tips_strategy", "multiple_ignore_effective_time_in_day", "", 8);
            if ((c instanceof String) && !TextUtils.isEmpty((CharSequence) c)) {
                kg8.c("SyncInfoIgnoreStrategy", 3, new C0390a(c));
                Long longOrNull = StringsKt.toLongOrNull((String) c);
                if (longOrNull != null) {
                    j = longOrNull.longValue() * TextUtil.ONE_DAY;
                    return Long.valueOf(RangesKt.coerceAtLeast(j, 604800000L));
                }
            }
            j = 2592000000L;
            return Long.valueOf(RangesKt.coerceAtLeast(j, 604800000L));
        }
    }

    /* compiled from: SyncInfoIgnoreStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getLastIgnoreTime, fail : " + this.$it;
        }
    }

    /* compiled from: SyncInfoIgnoreStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ pml this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, pml pml) {
            super(0);
            this.$it = z;
            this.this$0 = pml;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "needIgnoreSyncInfo, " + this.$it + ", config id = " + this.this$0.f8571a;
        }
    }

    public pml(String str) {
        Intrinsics.checkNotNullParameter(str, "configID");
        this.f8571a = str;
    }

    public final long[] a() {
        String i = bq4.i(this.f8571a, null);
        if (i != null) {
            List list = StringsKt__StringsKt.split$default(i, new String[]{"-"}, false, 0, 6, (Object) null);
            try {
                Result.Companion companion = Result.Companion;
                return list.size() == 1 ? new long[]{1, Long.parseLong((String) list.get(0))} : new long[]{Long.parseLong((String) list.get(0)), Long.parseLong((String) list.get(1))};
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c2 = vp1.c(th);
                if (c2 != null) {
                    kg8.s("SyncInfoIgnoreStrategy", 3, null, new b(c2), 4);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Throwable] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: long : 0x0017: ARITH  (r2v2 long A[REMOVE]) = (r2v1 long) + (1 long)), (wrap: char : ?: SGET   org.apache.commons.codec.language.Soundex.SILENT_MARKER char), (r0v0 long)] */
    public final void b() {
        long j;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        long currentTimeMillis = System.currentTimeMillis();
        long[] a2 = a();
        if (a2 == null) {
            j = 0;
        } else {
            j = a2[0];
        }
        StringBuilder sb = new StringBuilder();
        sb.append(j + 1);
        sb.append(Soundex.SILENT_MARKER);
        sb.append(currentTimeMillis);
        String sb2 = sb.toString();
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(yla.class);
        } else {
            autoCloseable = th;
        }
        yla yla = (yla) autoCloseable;
        if (yla != null) {
            try {
                yla.I3(this.f8571a, sb2);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(yla, th);
                }
            }
        }
    }

    public final boolean c() {
        long currentTimeMillis = System.currentTimeMillis();
        long[] a2 = a();
        boolean z = false;
        if (a2 != null) {
            long j = a2[0];
            if ((j > 2 || currentTimeMillis - a2[1] <= 604800000) && (j != 3 || currentTimeMillis - a2[1] <= b.getValue().longValue())) {
                z = true;
            }
        }
        kg8.D("SyncInfoIgnoreStrategy", new c(z, this));
        return z;
    }
}
