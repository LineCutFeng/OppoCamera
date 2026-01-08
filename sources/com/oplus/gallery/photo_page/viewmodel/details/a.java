package com.oplus.gallery.photo_page.viewmodel.details;

import android.app.Application;
import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.util.Calendar;
import android.os.Handler;
import android.text.format.DateUtils;
import com.oplus.aiunit.vision.ai8;
import com.oplus.aiunit.vision.ehc;
import com.oplus.aiunit.vision.eq4;
import com.oplus.aiunit.vision.evf;
import com.oplus.aiunit.vision.fvf;
import com.oplus.aiunit.vision.gvf;
import com.oplus.aiunit.vision.i21;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lf5;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sf5;
import com.oplus.aiunit.vision.uam;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.gallery.foundation.util.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.Date;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: PhotoInfoLoader.kt */
@SourceDebugExtension({"SMAP\nPhotoInfoLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoInfoLoader.kt\ncom/oplus/gallery/photo_page/viewmodel/details/PhotoInfoLoader\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,489:1\n314#2,11:490\n46#3,3:501\n46#3,3:504\n*S KotlinDebug\n*F\n+ 1 PhotoInfoLoader.kt\ncom/oplus/gallery/photo_page/viewmodel/details/PhotoInfoLoader\n*L\n333#1:490,11\n463#1:501,3\n464#1:504,3\n*E\n"})
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14598a;
    public final CoroutineScope b;
    public final qlc c;
    public final int d;
    public Function1<? super PhotoInfo, Unit> e;
    public PhotoInfo f;
    public final Lazy g = LazyKt.lazy(fvf.INSTANCE);
    public final Lazy h = LazyKt.lazy(new evf(this));
    public Job i;
    public long j;
    public int k;
    public int l;

    /* compiled from: PhotoInfoLoader.kt */
    /* renamed from: com.oplus.gallery.photo_page.viewmodel.details.a$a  reason: collision with other inner class name */
    /* loaded from: classes7.dex */
    public static final class C0880a implements lf5.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CancellableContinuation<String> f14599a;

        public C0880a(CancellableContinuationImpl cancellableContinuationImpl) {
            this.f14599a = cancellableContinuationImpl;
        }

        @Override // com.oplus.aiunit.vision.lf5.c
        public final void a(String str, eq4 eq4) {
            String str2;
            CancellableContinuation<String> cancellableContinuation = this.f14599a;
            if (cancellableContinuation.isActive()) {
                if (eq4 != null) {
                    str2 = eq4.e(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, 3, 4, false);
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "";
                }
                cancellableContinuation.resumeWith(Result.m99constructorimpl(str2));
            }
        }
    }

    /* compiled from: PhotoInfoLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.details.PhotoInfoLoader", f = "PhotoInfoLoader.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {283, 286}, m = "loadPhotoInfoFromMediaItem$photo_page_opporealmeDeviceallDomesticApilevelallRelease", n = {"this", "id", "deferredLocation", "this", "id", FFmpegMediaMetadataRetriever.METADATA_KEY_DATE, "time", "formattedDateTime"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"})
    /* loaded from: classes7.dex */
    public static final class b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, Continuation<? super b> continuation) {
            super(continuation);
            this.this$0 = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.e(null, this);
        }
    }

    /* compiled from: PhotoInfoLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.details.PhotoInfoLoader$loadPhotoInfoFromMediaItem$2", f = "PhotoInfoLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends String, ? extends String, ? extends String>>, Object> {
        final /* synthetic */ Function1<qlc, String> $formatDateAndTime;
        final /* synthetic */ Function1<qlc, String> $loadDate;
        final /* synthetic */ Function1<qlc, String> $loadTime;
        int label;
        final /* synthetic */ a this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.qlc, java.lang.String> */
        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.qlc, java.lang.String> */
        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.qlc, java.lang.String> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1<? super qlc, String> function1, a aVar, Function1<? super qlc, String> function12, Function1<? super qlc, String> function13, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$loadDate = function1;
            this.this$0 = aVar;
            this.$loadTime = function12;
            this.$formatDateAndTime = function13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$loadDate, this.this$0, this.$loadTime, this.$formatDateAndTime, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends String, ? extends String, ? extends String>> continuation) {
            return invoke(coroutineScope, (Continuation<? super Triple<String, String, String>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new Triple(this.$loadDate.invoke(this.this$0.c), this.$loadTime.invoke(this.this$0.c), this.$formatDateAndTime.invoke(this.this$0.c));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<String, String, String>> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoInfoLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.details.PhotoInfoLoader$loadPhotoInfoFromMediaItem$deferredLocation$1", f = "PhotoInfoLoader.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;
        final /* synthetic */ a this$0;

        /* compiled from: PhotoInfoLoader.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.details.PhotoInfoLoader$loadPhotoInfoFromMediaItem$deferredLocation$1$1", f = "PhotoInfoLoader.kt", i = {}, l = {ModuleType.TYPE_CALLRECORD}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.details.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0881a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
            int label;
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0881a(a aVar, Continuation<? super C0881a> continuation) {
                super(2, continuation);
                this.this$0 = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0881a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    a aVar = this.this$0;
                    qlc qlc = aVar.c;
                    this.label = 1;
                    obj = aVar.d(qlc, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                return ((C0881a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0881a aVar = new C0881a(this.this$0, null);
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(100, aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoInfoLoader.kt */
    /* loaded from: classes7.dex */
    public static final class e extends Lambda implements Function1<qlc, String> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(a aVar) {
            super(1);
            this.this$0 = aVar;
        }

        public final String invoke(qlc qlc) {
            String str;
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            if (!qlc.W() || qlc.q() <= 0) {
                kg8.K("PhotoInfoLoader", "loadPhotoInfoFromMediaItem currentMediaItem is empty or dateTakenInMs is zero: " + qlc.b, null);
                return "";
            }
            Context context = this.this$0.f14598a;
            long q = qlc.q();
            uam.k kVar = uam.f10726a;
            Date date = new Date(q);
            long currentTimeMillis = System.currentTimeMillis() - q;
            if (currentTimeMillis > 0) {
                boolean z = false;
                if (currentTimeMillis <= TextUtil.ONE_DAY) {
                    Calendar instance = Calendar.getInstance();
                    int i = instance.get(6);
                    instance.setTime(date);
                    if (i == instance.get(6)) {
                        str = String.format("%s %s", context.getString(R$string.common_today), DateUtils.formatDateTime(context, q, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "getFormatMDHMDate(...)");
                        return str;
                    }
                }
                if (currentTimeMillis <= 172800000) {
                    Calendar instance2 = Calendar.getInstance();
                    instance2.setTimeInMillis(System.currentTimeMillis() - TextUtil.ONE_DAY);
                    int i2 = instance2.get(6);
                    instance2.setTime(date);
                    if (i2 == instance2.get(6)) {
                        z = true;
                    }
                    if (z) {
                        str = String.format("%s %s", context.getString(R$string.common_yesterday), DateUtils.formatDateTime(context, q, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "getFormatMDHMDate(...)");
                        return str;
                    }
                }
            }
            str = DateUtils.formatDateTime(context, q, 17);
            Intrinsics.checkNotNullExpressionValue(str, "getFormatMDHMDate(...)");
            return str;
        }
    }

    /* compiled from: PhotoInfoLoader.kt */
    /* loaded from: classes7.dex */
    public static final class f extends Lambda implements Function1<qlc, String> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(a aVar) {
            super(1);
            this.this$0 = aVar;
        }

        public final String invoke(qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            if (!qlc.W() || qlc.q() <= 0) {
                kg8.K("PhotoInfoLoader", "loadPhotoInfoFromMediaItem currentMediaItem is empty or dateTakenInMs is zero: " + qlc.b, null);
                return "";
            }
            long q = qlc.q();
            uam.k kVar = uam.f10726a;
            if (DateUtils.isToday(q)) {
                String string = this.this$0.f14598a.getString(com.oplus.gallery.basebiz.R$string.common_today);
                Intrinsics.checkNotNull(string);
                return string;
            } else if (uam.z(qlc.q())) {
                String string2 = this.this$0.f14598a.getString(com.oplus.gallery.basebiz.R$string.common_yesterday);
                Intrinsics.checkNotNull(string2);
                return string2;
            } else {
                String formatDateTime = DateUtils.formatDateTime(this.this$0.f14598a, qlc.q(), 16);
                Intrinsics.checkNotNull(formatDateTime);
                return formatDateTime;
            }
        }
    }

    /* compiled from: PhotoInfoLoader.kt */
    /* loaded from: classes7.dex */
    public static final class g extends Lambda implements Function1<qlc, String> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(a aVar) {
            super(1);
            this.this$0 = aVar;
        }

        public final String invoke(qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            if (!qlc.W() || qlc.q() <= 0) {
                kg8.K("PhotoInfoLoader", "loadPhotoInfoFromMediaItem currentMediaItem is empty or dateTakenInMs is zero: " + qlc.b, null);
                return "";
            }
            Object value = this.this$0.h.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String format = ((DateFormat) value).format(new Date(qlc.q()));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
    }

    /* compiled from: PhotoInfoLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.details.PhotoInfoLoader", f = "PhotoInfoLoader.kt", i = {0}, l = {Constant.CODE_EXECUTE_TIMEOUT}, m = "loadPhotoInfoFromNetwork", n = {"$this$loadPhotoInfoFromNetwork"}, s = {"L$0"})
    /* loaded from: classes7.dex */
    public static final class h extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(a aVar, Continuation<? super h> continuation) {
            super(continuation);
            this.this$0 = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.f(null, this);
        }
    }

    public a(Application application, PhotoViewModel photoViewModel, qlc qlc, int i) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(photoViewModel, "coroutineScope");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        this.f14598a = application;
        this.b = photoViewModel;
        this.c = qlc;
        this.d = i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x001b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean a(com.oplus.gallery.photo_page.viewmodel.details.a r1, kotlinx.coroutines.CoroutineScope r2, com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo r3) {
        /*
            r1.getClass()
            boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r2)
            if (r0 == 0) goto L_0x0022
            r0 = 0
            if (r3 == 0) goto L_0x0018
            r1.f = r3
            kotlin.jvm.functions.Function1<? super com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo, kotlin.Unit> r1 = r1.e
            if (r1 == 0) goto L_0x0018
            r1.invoke(r3)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L_0x0019
        L_0x0018:
            r1 = r0
        L_0x0019:
            if (r1 != 0) goto L_0x0022
            java.lang.String r1 = "PhotoInfoLoader"
            java.lang.String r3 = "[postPhotoInfo] photoInfo is null."
            com.oplus.aiunit.vision.kg8.K(r1, r3, r0)
        L_0x0022:
            boolean r1 = kotlinx.coroutines.CoroutineScopeKt.isActive(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.details.a.a(com.oplus.gallery.photo_page.viewmodel.details.a, kotlinx.coroutines.CoroutineScope, com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002e, code lost:
        if (r0 != false) goto L_0x0053;
     */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int c(com.oplus.aiunit.vision.qlc r9) {
        /*
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r1 = r9.G()
            r2 = 1
            r3 = 0
            r4 = 3
            if (r1 != r4) goto L_0x0010
            r1 = r2
            goto L_0x0011
        L_0x0010:
            r1 = r3
        L_0x0011:
            r5 = 6
            if (r1 == 0) goto L_0x0031
            boolean r6 = com.oplus.aiunit.vision.jkn.d(r9)
            if (r6 == 0) goto L_0x0031
            java.lang.String r9 = "is_support_dolby_decode"
            boolean r9 = com.oplus.aiunit.vision.bq4.e(r9, r3, r5)
            java.lang.String r0 = "feature_is_support_dolby_brighten"
            boolean r0 = com.oplus.aiunit.vision.bq4.e(r0, r3, r5)
            if (r9 == 0) goto L_0x002e
            if (r0 == 0) goto L_0x002e
            r9 = 5
        L_0x002b:
            r2 = r9
            goto L_0x00a4
        L_0x002e:
            if (r0 == 0) goto L_0x00a3
            goto L_0x0053
        L_0x0031:
            if (r1 == 0) goto L_0x004b
            java.lang.String r6 = r9.J()
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 == 0) goto L_0x003f
            r6 = r3
            goto L_0x0045
        L_0x003f:
            java.lang.String r7 = "0master_video_log_"
            boolean r6 = r6.contains(r7)
        L_0x0045:
            if (r6 == 0) goto L_0x004b
            r2 = 8
            goto L_0x00a4
        L_0x004b:
            if (r1 == 0) goto L_0x0055
            boolean r6 = com.oplus.aiunit.vision.jkn.e(r9)
            if (r6 == 0) goto L_0x0055
        L_0x0053:
            r2 = 4
            goto L_0x00a4
        L_0x0055:
            if (r1 == 0) goto L_0x0058
            goto L_0x00a3
        L_0x0058:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r1 = com.oplus.aiunit.vision.vlc.r(r9)
            if (r1 == 0) goto L_0x006c
            boolean r9 = com.oplus.aiunit.vision.vlc.o(r9)
            if (r9 == 0) goto L_0x006a
            r9 = 9
            goto L_0x002b
        L_0x006a:
            r2 = r5
            goto L_0x00a4
        L_0x006c:
            com.oplus.aiunit.vision.fue r1 = r9.b
            boolean r1 = com.oplus.aiunit.vision.qf0.c(r1)
            if (r1 == 0) goto L_0x0075
            goto L_0x00a4
        L_0x0075:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            r5 = 256(0x100, double:1.265E-321)
            long r7 = r9.O(r5)
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x0089
            r1 = r2
            goto L_0x008a
        L_0x0089:
            r1 = r3
        L_0x008a:
            if (r1 == 0) goto L_0x008e
            r2 = 7
            goto L_0x00a4
        L_0x008e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = com.oplus.aiunit.vision.ps7.i()
            if (r0 == 0) goto L_0x009e
            boolean r9 = r9.a0()
            if (r9 == 0) goto L_0x009e
            goto L_0x009f
        L_0x009e:
            r2 = r3
        L_0x009f:
            if (r2 == 0) goto L_0x00a3
            r2 = r4
            goto L_0x00a4
        L_0x00a3:
            r2 = r3
        L_0x00a4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.details.a.c(com.oplus.aiunit.vision.qlc):int");
    }

    public static int g(int i, qlc qlc) {
        Integer num;
        Integer num2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Integer num3 = 0;
        if (!ehc.i(qlc.Q(), 8192) || i == 9) {
            return 0;
        }
        qlc.c v = qlc.v();
        Integer num4 = null;
        if (v != null) {
            num = ((qlc.b) v).c(TrackHelper.VALUE_SOURCE_MESSENGER_1);
        } else {
            num = null;
        }
        if (num == null) {
            kg8.K("PhotoInfoLoader", "getOrLog: isSupportUhdTag.extra.width is null.", null);
            num = null;
        }
        if (num == null) {
            num = num3;
        }
        int intValue = num.intValue();
        if (v != null) {
            num2 = ((qlc.b) v).c(TrackHelper.VALUE_SOURCE_MESSENGER_2);
        } else {
            num2 = null;
        }
        if (num2 == null) {
            kg8.K("PhotoInfoLoader", "getOrLog: isSupportUhdTag.extra.height is null.", null);
        } else {
            num4 = num2;
        }
        if (num4 != null) {
            num3 = num4;
        }
        int intValue2 = num3.intValue();
        int max = Math.max(intValue, intValue2);
        int i2 = intValue * intValue2;
        IntRange intRange = i21.c;
        int first = intRange.getFirst();
        if (max > intRange.getLast() || first > max) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            IntRange intRange2 = i21.d;
            int first2 = intRange2.getFirst();
            if (i2 > intRange2.getLast() || first2 > i2) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z4) {
                return 2;
            }
        }
        IntRange intRange3 = i21.f5323a;
        int first3 = intRange3.getFirst();
        if (max > intRange3.getLast() || first3 > max) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            IntRange intRange4 = i21.b;
            int first4 = intRange4.getFirst();
            if (i2 > intRange4.getLast() || first4 > i2) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                return 1;
            }
        }
        kg8.H("PhotoInfoLoader", 3, new gvf(intValue, intValue2));
        return 0;
    }

    public final void b() {
        Job job = this.i;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        lf5 lf5 = sf5.b;
        if (lf5 != null) {
            lf5.a();
            lf5 lf52 = sf5.b;
            lf52.b = null;
            Handler handler = lf52.e;
            if (handler != null) {
                handler.getLooper().quitSafely();
                lf52.e = null;
            }
            sf5.b = null;
        }
    }

    public final Object d(qlc qlc, Continuation<? super String> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        double[] dArr = new double[2];
        qlc.B(dArr);
        if (ai8.e(dArr)) {
            sf5.b(this.f14598a, dArr, new C0880a(cancellableContinuationImpl));
        } else if (cancellableContinuationImpl.isActive()) {
            cancellableContinuationImpl.resumeWith(Result.m99constructorimpl(""));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ff A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0100  */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(kotlinx.coroutines.CoroutineScope r24, kotlin.coroutines.Continuation<? super com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo> r25) {
        /*
        // Method dump skipped, instructions count: 363
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.details.a.e(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo r5, kotlin.coroutines.Continuation<? super com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.oplus.gallery.photo_page.viewmodel.details.a.h
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.oplus.gallery.photo_page.viewmodel.details.a$h r0 = (com.oplus.gallery.photo_page.viewmodel.details.a.h) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.gallery.photo_page.viewmodel.details.a$h r0 = new com.oplus.gallery.photo_page.viewmodel.details.a$h
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            java.lang.Object r4 = r0.L$2
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r0.L$1
            android.os.Bundle r5 = (android.os.Bundle) r5
            java.lang.Object r0 = r0.L$0
            com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo r0 = (com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L_0x0061
        L_0x0035:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x003d:
            kotlin.ResultKt.throwOnFailure(r6)
            android.os.Bundle r6 = r5.c
            java.lang.String r2 = "location"
            java.lang.String r6 = r6.getString(r2)
            if (r6 != 0) goto L_0x0067
            r0.L$0 = r5
            android.os.Bundle r6 = r5.c
            r0.L$1 = r6
            r0.L$2 = r2
            r0.label = r3
            com.oplus.aiunit.vision.qlc r3 = r4.c
            java.lang.Object r4 = r4.d(r3, r0)
            if (r4 != r1) goto L_0x005d
            return r1
        L_0x005d:
            r0 = r5
            r5 = r6
            r6 = r4
            r4 = r2
        L_0x0061:
            java.lang.String r6 = (java.lang.String) r6
            r5.putString(r4, r6)
            r5 = r0
        L_0x0067:
            com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo$InfoCompleteness r4 = com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo.InfoCompleteness.COMPLETION
            int r6 = r5.f14597a
            java.lang.String r0 = "id"
            java.lang.String r1 = r5.b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "details"
            android.os.Bundle r5 = r5.c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "infoCompleteness"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo r0 = new com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo
            r0.<init>(r6, r1, r5, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.details.a.f(com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
