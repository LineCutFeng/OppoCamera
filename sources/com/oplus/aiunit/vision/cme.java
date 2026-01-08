package com.oplus.aiunit.vision;

import android.app.Activity;
import android.net.Uri;
import com.oplus.gallery.framework.abilities.transform.MediaType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;

/* compiled from: OutUriConvert.kt */
@SourceDebugExtension({"SMAP\nOutUriConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutUriConvert.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/OutUriConvert\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,184:1\n314#2,11:185\n*S KotlinDebug\n*F\n+ 1 OutUriConvert.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/OutUriConvert\n*L\n84#1:185,11\n*E\n"})
/* loaded from: classes8.dex */
public abstract class cme<Original, Result> implements s7a<Original, Result> {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f2900a;
    public final qqm b;

    /* compiled from: OutUriConvert.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.OutUriConvert", f = "OutUriConvert.kt", i = {0, 0}, l = {185}, m = "convertHeifAndHdr", n = {"this", "heifAndHdrMap"}, s = {"L$0", "L$1"})
    /* loaded from: classes8.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ cme<Original, Result> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cme<Original, Result> cme, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = cme;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.a(null, this);
        }
    }

    /* compiled from: OutUriConvert.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<Map<fue, ? extends Uri>, Map<String, Pair<? extends String, ? extends String>>, Unit> {
        final /* synthetic */ CancellableContinuation<Map<fue, ? extends Uri>> $it;

        /* compiled from: OutUriConvert.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Map<fue, Uri> $convertedMap;
            final /* synthetic */ CancellableContinuation<Map<fue, ? extends Uri>> $it;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<com.oplus.aiunit.vision.fue, ? extends android.net.Uri> */
            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super java.util.Map<com.oplus.aiunit.vision.fue, ? extends android.net.Uri>> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Map<fue, ? extends Uri> map, CancellableContinuation<? super Map<fue, ? extends Uri>> cancellableContinuation) {
                super(0);
                this.$convertedMap = map;
                this.$it = cancellableContinuation;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onTransCodingTaskFinished " + this.$convertedMap + ", coroutine isActive state=" + this.$it.isActive();
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super java.util.Map<com.oplus.aiunit.vision.fue, ? extends android.net.Uri>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CancellableContinuation<? super Map<fue, ? extends Uri>> cancellableContinuation) {
            super(2);
            this.$it = cancellableContinuation;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Map<fue, ? extends Uri> map, Map<String, Pair<? extends String, ? extends String>> map2) {
            invoke(map, (Map<String, Pair<String, String>>) map2);
            return Unit.INSTANCE;
        }

        public final void invoke(Map<fue, ? extends Uri> map, Map<String, Pair<String, String>> map2) {
            Intrinsics.checkNotNullParameter(map, "convertedMap");
            Intrinsics.checkNotNullParameter(map2, "<anonymous parameter 1>");
            kg8.D("OutUriConvert", new a(map, this.$it));
            if (this.$it.isActive()) {
                this.$it.resumeWith(Result.m99constructorimpl(map));
            }
        }
    }

    /* compiled from: OutUriConvert.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("convertHeifAndHdr fail ,it = "));
        }
    }

    /* compiled from: OutUriConvert.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.OutUriConvert", f = "OutUriConvert.kt", i = {0, 0, 0, 0, 0}, l = {56, 80}, m = "getConvertUriPathMap", n = {"this", "paths", "needConvertHeif", "needConvertHlg", "needConvertOLive"}, s = {"L$0", "L$1", "I$0", "Z$0", "Z$1"})
    /* loaded from: classes8.dex */
    public static final class d extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ cme<Original, Result> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(cme<Original, Result> cme, Continuation<? super d> continuation) {
            super(continuation);
            this.this$0 = cme;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.b(null, this);
        }
    }

    /* compiled from: OutUriConvert.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<Map<MediaType, List<fue>>, Unit> {
        final /* synthetic */ Continuation<Map<String, ? extends List<fue>>> $it;
        final /* synthetic */ boolean $needConvertHeif;
        final /* synthetic */ boolean $needConvertHlg;
        final /* synthetic */ boolean $needConvertOLive;

        /* compiled from: OutUriConvert.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ List<fue> $hdrPathList;
            final /* synthetic */ List<fue> $heifPathList;
            final /* synthetic */ List<fue> $olivePathList;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<fue> list, List<fue> list2, List<fue> list3) {
                super(0);
                this.$heifPathList = list;
                this.$hdrPathList = list2;
                this.$olivePathList = list3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("getConvertUriPathMap: heif:");
                nd5.a(this.$heifPathList, sb, ", hdr: ");
                nd5.a(this.$hdrPathList, sb, " live:");
                return dic.a(this.$olivePathList, sb);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends java.util.List<com.oplus.aiunit.vision.fue>>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Continuation<? super Map<String, ? extends List<fue>>> continuation, boolean z, boolean z2, boolean z3) {
            super(1);
            this.$it = continuation;
            this.$needConvertHeif = z;
            this.$needConvertHlg = z2;
            this.$needConvertOLive = z3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<MediaType, List<fue>> map) {
            invoke(map);
            return Unit.INSTANCE;
        }

        public final void invoke(Map<MediaType, List<fue>> map) {
            Intrinsics.checkNotNullParameter(map, "pathsMap");
            List<fue> list = map.get(MediaType.HEIF);
            if (list == null) {
                list = new ArrayList<>();
            }
            List<fue> list2 = map.get(MediaType.OLIVE);
            if (list2 == null) {
                list2 = new ArrayList<>();
            }
            ArrayList arrayList = new ArrayList();
            List<fue> list3 = map.get(MediaType.HLG);
            arrayList.addAll(list3 != null ? list3 : new ArrayList());
            List<fue> list4 = map.get(MediaType.DOLBY);
            arrayList.addAll(list4 != null ? list4 : new ArrayList());
            kg8.c("OutUriConvert", 3, new a(list, arrayList, list2));
            Continuation<Map<String, ? extends List<fue>>> continuation = this.$it;
            boolean z = this.$needConvertHeif;
            boolean z2 = this.$needConvertHlg;
            boolean z3 = this.$needConvertOLive;
            Map createMapBuilder = MapsKt.createMapBuilder();
            if (z && (!list.isEmpty())) {
                createMapBuilder.put("heif_image_key", list);
            }
            if (z2 && (!arrayList.isEmpty())) {
                createMapBuilder.put("hdr_video_key", arrayList);
            }
            if (z3 && (!list2.isEmpty())) {
                createMapBuilder.put("olive_key", list2);
            }
            continuation.resumeWith(Result.m99constructorimpl(MapsKt.build(createMapBuilder)));
        }
    }

    public cme(Activity activity, qqm qqm) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f2900a = activity;
        this.b = qqm;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.util.Map<java.lang.String, java.util.List<com.oplus.aiunit.vision.fue>> r10, kotlin.coroutines.Continuation<? super java.util.Map<com.oplus.aiunit.vision.fue, ? extends android.net.Uri>> r11) {
        /*
        // Method dump skipped, instructions count: 230
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cme.a(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00c0 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d4 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00d5 A[PHI: r10 
      PHI: (r10v2 java.lang.Object) = (r10v6 java.lang.Object), (r10v1 java.lang.Object) binds: [B:42:0x00d2, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(java.util.Collection<com.oplus.aiunit.vision.fue> r9, kotlin.coroutines.Continuation<? super java.util.Map<com.oplus.aiunit.vision.fue, ? extends android.net.Uri>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.oplus.aiunit.vision.cme.d
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.oplus.aiunit.vision.cme$d r0 = (com.oplus.aiunit.vision.cme.d) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.cme$d r0 = new com.oplus.aiunit.vision.cme$d
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 == r4) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            kotlin.ResultKt.throwOnFailure(r10)
            goto L_0x00d5
        L_0x002d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0035:
            java.lang.Object r8 = r0.L$1
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.Object r8 = r0.L$0
            com.oplus.aiunit.vision.cme r8 = (com.oplus.aiunit.vision.cme) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L_0x00c1
        L_0x0042:
            kotlin.ResultKt.throwOnFailure(r10)
            com.oplus.aiunit.vision.qqm r10 = r8.b
            r2 = 0
            if (r10 == 0) goto L_0x0061
            android.app.Activity r5 = r8.f2900a
            java.lang.String r5 = r5.getCallingPackage()
            if (r5 != 0) goto L_0x0053
            goto L_0x005c
        L_0x0053:
            com.oplus.aiunit.vision.uoa r6 = r10.g
            if (r6 == 0) goto L_0x005c
            boolean r5 = r6.b(r5)
            goto L_0x005d
        L_0x005c:
            r5 = r2
        L_0x005d:
            if (r5 != 0) goto L_0x0061
            r5 = r4
            goto L_0x0062
        L_0x0061:
            r5 = r2
        L_0x0062:
            if (r5 == 0) goto L_0x0073
            com.oplus.aiunit.vision.ax9.a()
            boolean r5 = com.oplus.aiunit.vision.ax9.c
            if (r5 == 0) goto L_0x0073
            com.oplus.aiunit.vision.ax9.a()
            boolean r5 = com.oplus.aiunit.vision.ax9.b
            if (r5 == 0) goto L_0x0073
            r2 = r4
        L_0x0073:
            boolean r5 = com.oplus.aiunit.vision.xl9.a()
            boolean r6 = com.oplus.aiunit.vision.xl9.a()
            r0.L$0 = r8
            r0.L$1 = r9
            r0.I$0 = r2
            r0.Z$0 = r5
            r0.Z$1 = r6
            r0.label = r4
            kotlin.coroutines.SafeContinuation r4 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r4.<init>(r7)
            if (r10 == 0) goto L_0x00b1
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.List r9 = kotlin.collections.CollectionsKt.toList(r9)
            com.oplus.aiunit.vision.cme$e r7 = new com.oplus.aiunit.vision.cme$e
            r7.<init>(r4, r2, r5, r6)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            com.oplus.aiunit.vision.gm9 r5 = new com.oplus.aiunit.vision.gm9
            r5.<init>(r9)
            com.oplus.aiunit.vision.mqm r6 = new com.oplus.aiunit.vision.mqm
            r6.<init>(r10, r9, r2, r7)
            com.oplus.aiunit.vision.t5o r9 = r10.b
            r9.i(r5, r6)
        L_0x00b1:
            java.lang.Object r10 = r4.getOrThrow()
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r10 != r9) goto L_0x00be
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L_0x00be:
            if (r10 != r1) goto L_0x00c1
            return r1
        L_0x00c1:
            java.util.Map r10 = (java.util.Map) r10
            java.util.Map r9 = kotlin.collections.MapsKt.toMutableMap(r10)
            r10 = 0
            r0.L$0 = r10
            r0.L$1 = r10
            r0.label = r3
            java.lang.Object r10 = r8.a(r9, r0)
            if (r10 != r1) goto L_0x00d5
            return r1
        L_0x00d5:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cme.b(java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
