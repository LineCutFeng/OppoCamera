package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.hqa;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermark.util.WatermarkStyleDataProcessor;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatermarkCameraAutoTestUtil.kt */
/* loaded from: classes10.dex */
public final class non extends Lambda implements Function4<List<pzn>, List<pzn>, List<pzn>, List<pzn>, Unit> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ Function1<zon, String[]> $getUriStringList;
    final /* synthetic */ hqa $watermarkStyleLoader;
    final /* synthetic */ oon this$0;

    /* compiled from: WatermarkCameraAutoTestUtil.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraAutoTestUtil$sendAllStyleDataToCamera$1$1$1", f = "WatermarkCameraAutoTestUtil.kt", i = {0}, l = {319, 320}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nWatermarkCameraAutoTestUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkCameraAutoTestUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraAutoTestUtil$sendAllStyleDataToCamera$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,342:1\n1855#2,2:343\n1855#2,2:345\n1855#2,2:347\n*S KotlinDebug\n*F\n+ 1 WatermarkCameraAutoTestUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraAutoTestUtil$sendAllStyleDataToCamera$1$1$1\n*L\n326#1:343,2\n329#1:345,2\n306#1:347,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $filePath;
        final /* synthetic */ Function1<zon, String[]> $getUriStringList;
        final /* synthetic */ hqa $loader;
        final /* synthetic */ List<pzn> $photoDownLoadDataList;
        final /* synthetic */ List<pzn> $photoNeedDownLoadDataList;
        final /* synthetic */ List<pzn> $videoDataList;
        final /* synthetic */ List<pzn> $videoNeedDownloadList;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ oon this$0;

        /* compiled from: WatermarkCameraAutoTestUtil.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraAutoTestUtil$sendAllStyleDataToCamera$1$1$1", f = "WatermarkCameraAutoTestUtil.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {308}, m = "invokeSuspend$processData", n = {"$this$launch", "$getUriStringList", "this$0", "loader", "$filePath", "type", "data"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7"})
        /* renamed from: com.oplus.aiunit.vision.non$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0355a extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            int label;
            /* synthetic */ Object result;

            public C0355a(Continuation<? super C0355a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return a.invokeSuspend$processData(null, null, null, null, null, null, null, this);
            }
        }

        /* compiled from: WatermarkCameraAutoTestUtil.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraAutoTestUtil$sendAllStyleDataToCamera$1$1$1$processData$2$uriLoader$1", f = "WatermarkCameraAutoTestUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super zon>, Object> {
            final /* synthetic */ pzn $data;
            final /* synthetic */ hqa $loader;
            int label;
            final /* synthetic */ oon this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(oon oon, pzn pzn, hqa hqa, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = oon;
                this.$data = pzn;
                this.$loader = hqa;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.$data, this.$loader, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    oon oon = this.this$0;
                    String str = this.$data.f8760a;
                    hqa hqa = this.$loader;
                    oon.getClass();
                    szn e = WatermarkStyleDataProcessor.e(str);
                    if (e == null) {
                        kg8.l("WatermarkCameraAutoTestUtil", 3, if3.a("[loadStyleJson] styleId:", str, ", styleSource is null"), null);
                        return null;
                    }
                    Pair a2 = hqa.a.a(hqa, e, true, 4);
                    if (a2 == null) {
                        return null;
                    }
                    return new zon(oon.f8145a, (WatermarkMasterStyle) a2.getFirst(), false, false);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super zon> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.zon, java.lang.String[]> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<pzn> list, List<pzn> list2, List<pzn> list3, List<pzn> list4, oon oon, String str, Function1<? super zon, String[]> function1, hqa hqa, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$photoDownLoadDataList = list;
            this.$videoDataList = list2;
            this.$photoNeedDownLoadDataList = list3;
            this.$videoNeedDownloadList = list4;
            this.this$0 = oon;
            this.$filePath = str;
            this.$getUriStringList = function1;
            this.$loader = hqa;
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0067  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0089  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x00d1  */
        /* JADX WARNING: Removed duplicated region for block: B:73:0x01d4  */
        /* JADX WARNING: Removed duplicated region for block: B:74:0x01e2  */
        /* JADX WARNING: Removed duplicated region for block: B:77:0x01e8  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final java.lang.Object invokeSuspend$processData(kotlinx.coroutines.CoroutineScope r20, kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.zon, java.lang.String[]> r21, com.oplus.aiunit.vision.oon r22, com.oplus.aiunit.vision.hqa r23, java.lang.String r24, java.util.List<com.oplus.aiunit.vision.pzn> r25, java.lang.String r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
            /*
            // Method dump skipped, instructions count: 499
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.non.a.invokeSuspend$processData(kotlinx.coroutines.CoroutineScope, kotlin.jvm.functions.Function1, com.oplus.aiunit.vision.oon, com.oplus.aiunit.vision.hqa, java.lang.String, java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$photoDownLoadDataList, this.$videoDataList, this.$photoNeedDownLoadDataList, this.$videoNeedDownloadList, this.this$0, this.$filePath, this.$getUriStringList, this.$loader, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x0070  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x008d  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x00ad  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0023
                if (r1 == r4) goto L_0x001b
                if (r1 != r3) goto L_0x0013
                kotlin.ResultKt.throwOnFailure(r14)
                goto L_0x005e
            L_0x0013:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L_0x001b:
                java.lang.Object r1 = r13.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r14)
                goto L_0x0044
            L_0x0023:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r14 = r13.L$0
                r1 = r14
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.zon, java.lang.String[]> r6 = r13.$getUriStringList
                com.oplus.aiunit.vision.oon r7 = r13.this$0
                com.oplus.aiunit.vision.hqa r8 = r13.$loader
                java.lang.String r9 = r13.$filePath
                java.util.List<com.oplus.aiunit.vision.pzn> r10 = r13.$photoDownLoadDataList
                java.lang.String r11 = "photo"
                r13.L$0 = r1
                r13.label = r4
                r5 = r1
                r12 = r13
                java.lang.Object r14 = invokeSuspend$processData(r5, r6, r7, r8, r9, r10, r11, r12)
                if (r14 != r0) goto L_0x0044
                return r0
            L_0x0044:
                r5 = r1
                kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.zon, java.lang.String[]> r6 = r13.$getUriStringList
                com.oplus.aiunit.vision.oon r7 = r13.this$0
                com.oplus.aiunit.vision.hqa r8 = r13.$loader
                java.lang.String r9 = r13.$filePath
                java.util.List<com.oplus.aiunit.vision.pzn> r10 = r13.$videoDataList
                java.lang.String r11 = "video"
                r13.L$0 = r2
                r13.label = r3
                r12 = r13
                java.lang.Object r14 = invokeSuspend$processData(r5, r6, r7, r8, r9, r10, r11, r12)
                if (r14 != r0) goto L_0x005e
                return r0
            L_0x005e:
                java.util.List<com.oplus.aiunit.vision.pzn> r14 = r13.$photoNeedDownLoadDataList
                r0 = 0
                if (r14 == 0) goto L_0x006b
                boolean r14 = r14.isEmpty()
                if (r14 != r4) goto L_0x006b
                r14 = r4
                goto L_0x006c
            L_0x006b:
                r14 = r0
            L_0x006c:
                java.lang.String r1 = "fail"
                if (r14 == 0) goto L_0x0081
                java.util.List<com.oplus.aiunit.vision.pzn> r14 = r13.$videoNeedDownloadList
                if (r14 == 0) goto L_0x007b
                boolean r14 = r14.isEmpty()
                if (r14 != r4) goto L_0x007b
                goto L_0x007c
            L_0x007b:
                r4 = r0
            L_0x007c:
                if (r4 == 0) goto L_0x0081
                java.lang.String r14 = "success"
                goto L_0x0082
            L_0x0081:
                r14 = r1
            L_0x0082:
                com.oplus.aiunit.vision.oon r0 = r13.this$0
                java.lang.String r3 = r13.$filePath
                com.oplus.aiunit.vision.oon.a(r0, r3, r14, r2)
                java.util.List<com.oplus.aiunit.vision.pzn> r14 = r13.$photoNeedDownLoadDataList
                if (r14 == 0) goto L_0x00a9
                java.lang.Iterable r14 = (java.lang.Iterable) r14
                com.oplus.aiunit.vision.oon r0 = r13.this$0
                java.lang.String r2 = r13.$filePath
                java.util.Iterator r14 = r14.iterator()
            L_0x0097:
                boolean r3 = r14.hasNext()
                if (r3 == 0) goto L_0x00a9
                java.lang.Object r3 = r14.next()
                com.oplus.aiunit.vision.pzn r3 = (com.oplus.aiunit.vision.pzn) r3
                java.lang.String r3 = r3.f8760a
                com.oplus.aiunit.vision.oon.a(r0, r2, r1, r3)
                goto L_0x0097
            L_0x00a9:
                java.util.List<com.oplus.aiunit.vision.pzn> r14 = r13.$videoNeedDownloadList
                if (r14 == 0) goto L_0x00c9
                java.lang.Iterable r14 = (java.lang.Iterable) r14
                com.oplus.aiunit.vision.oon r0 = r13.this$0
                java.lang.String r13 = r13.$filePath
                java.util.Iterator r14 = r14.iterator()
            L_0x00b7:
                boolean r2 = r14.hasNext()
                if (r2 == 0) goto L_0x00c9
                java.lang.Object r2 = r14.next()
                com.oplus.aiunit.vision.pzn r2 = (com.oplus.aiunit.vision.pzn) r2
                java.lang.String r2 = r2.f8760a
                com.oplus.aiunit.vision.oon.a(r0, r13, r1, r2)
                goto L_0x00b7
            L_0x00c9:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.non.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.zon, java.lang.String[]> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public non(oon oon, hqa hqa, String str, Function1<? super zon, String[]> function1) {
        super(4);
        this.this$0 = oon;
        this.$watermarkStyleLoader = hqa;
        this.$filePath = str;
        this.$getUriStringList = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(List<pzn> list, List<pzn> list2, List<pzn> list3, List<pzn> list4) {
        invoke(list, list2, list3, list4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final void invoke(List<pzn> list, List<pzn> list2, List<pzn> list3, List<pzn> list4) {
        fqa fqa;
        Context applicationContext = this.this$0.f8145a.getApplicationContext();
        Throwable th = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
        if (galleryApplication != 0 && (fqa = (fqa) galleryApplication.a(fqa.class)) != null) {
            hqa hqa = this.$watermarkStyleLoader;
            oon oon = this.this$0;
            String str = this.$filePath;
            Function1<zon, String[]> function1 = this.$getUriStringList;
            if (hqa == null) {
                try {
                    hqa = fqa.m4();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(fqa, th2);
                    }
                }
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(list, list3, list2, list4, oon, str, function1, hqa, null), 2, null);
            Unit unit = Unit.INSTANCE;
        }
    }
}
