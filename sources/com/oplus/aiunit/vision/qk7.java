package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ExportVideoTask.kt */
@SourceDebugExtension({"SMAP\nExportVideoTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportVideoTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/ExportVideoTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,260:1\n1179#2,2:261\n1253#2,4:263\n1#3:267\n*S KotlinDebug\n*F\n+ 1 ExportVideoTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/ExportVideoTask\n*L\n149#1:261,2\n149#1:263,4\n*E\n"})
/* loaded from: classes11.dex */
public final class qk7 extends yg7 {
    public final ch6 e;
    public final wcj f;
    public Bitmap g;
    public final ii7<f4j> h;
    public boolean i;
    public long j;

    /* compiled from: ExportVideoTask.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.task.ExportVideoTask$insertCoverVideoClip$2$1", f = "ExportVideoTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        int label;
        final /* synthetic */ qk7 this$0;

        /* compiled from: ExportVideoTask.kt */
        /* renamed from: com.oplus.aiunit.vision.qk7$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C0416a extends Lambda implements Function0<String> {
            final /* synthetic */ qk7 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0416a(qk7 qk7) {
                super(0);
                this.this$0 = qk7;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[insertCoverVideoClip] timelineLastPosition is " + this.this$0.j;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qk7 qk7, Bitmap bitmap, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = qk7;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$bitmap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<? extends spa> videoTrackList;
            spa spa;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qk7 qk7 = this.this$0;
                qk7.j = qk7.e.B();
                kg8.c("ExportVideoTask", 3, new C0416a(this.this$0));
                MeicamTimeline t = this.this$0.e.t();
                if (!(t == null || (videoTrackList = t.getVideoTrackList()) == null || (spa = (spa) CollectionsKt.firstOrNull((List<? extends Object>) videoTrackList)) == null)) {
                    spa.j8(this.this$0.e.t(), this.this$0.d, new Size(this.$bitmap.getWidth(), this.$bitmap.getHeight()));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ExportVideoTask.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[insertCoverVideoClip] insert failed";
        }
    }

    /* compiled from: ExportVideoTask.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[insertCoverVideoClip] no need cover";
        }
    }

    /* compiled from: ExportVideoTask.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] run ExportVideoTask";
        }
    }

    /* compiled from: ExportVideoTask.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $error;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Throwable th) {
            super(0);
            this.$error = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] ExportVideoTask run error: " + this.$error;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qk7(ch6 ch6, wcj wcj, Bitmap bitmap, ii7<f4j> ii7) {
        super(ch6);
        Intrinsics.checkNotNullParameter(ch6, "videoEngine");
        Intrinsics.checkNotNullParameter(wcj, "saveVideoData");
        Intrinsics.checkNotNullParameter(ii7, "exportVideoListener");
        this.e = ch6;
        this.f = wcj;
        this.g = bitmap;
        this.h = ii7;
    }

    public static void g(ch6 ch6) {
        Set<Map.Entry<String, String>> entrySet = tgn.e.a().d().entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(entrySet, 10)), 16));
        Iterator<T> it = entrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(entry.getValue(), entry.getKey());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        ch6.e(linkedHashMap);
    }

    @Override // com.oplus.aiunit.vision.yg7
    public final boolean c() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.yg7
    public final void e(boolean z) {
        this.i = z;
    }

    public final void h() {
        Bitmap bitmap;
        Object obj;
        Bitmap bitmap2 = this.g;
        if (bitmap2 != null) {
            bitmap = yg7.d(bitmap2, this.f.e);
        } else {
            bitmap = null;
        }
        this.g = bitmap;
        if (bitmap == null) {
            kg8.x("ExportVideoTask", 3, c.INSTANCE);
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            l52.a(bitmap, bitmap.getColorSpace(), new tt7(this.d), Bitmap.CompressFormat.JPEG, 100);
            obj = Result.m99constructorimpl(BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new a(this, bitmap, null), 2, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.s("ExportVideoTask", 3, null, b.INSTANCE, 4);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.ch6 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.oplus.aiunit.vision.moa, T, com.oplus.aiunit.vision.qk7$e] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i() {
        /*
            r11 = this;
            com.oplus.aiunit.vision.wcj r0 = r11.f
            com.oplus.aiunit.vision.ii7<com.oplus.aiunit.vision.f4j> r1 = r11.h
            com.oplus.aiunit.vision.ch6 r2 = r11.e
            com.oplus.aiunit.vision.qk7$d r3 = com.oplus.aiunit.vision.qk7.d.INSTANCE
            java.lang.String r4 = "ExportVideoTask"
            r5 = 3
            com.oplus.aiunit.vision.kg8.c(r4, r5, r3)
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            r6 = 0
            r7 = 5
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch: all -> 0x0087
            com.oplus.aiunit.vision.n7h r8 = com.oplus.aiunit.vision.n7h.f7473a     // Catch: all -> 0x0087
            r8.getClass()     // Catch: all -> 0x0087
            java.util.ArrayList r8 = com.oplus.aiunit.vision.n7h.b()     // Catch: all -> 0x0087
            boolean r9 = r8.isEmpty()     // Catch: all -> 0x0087
            if (r9 == 0) goto L_0x0034
            com.oplus.aiunit.vision.eme r0 = new com.oplus.aiunit.vision.eme     // Catch: all -> 0x0087
            r8 = 7
            java.lang.String r9 = com.oplus.aiunit.vision.v3j.a(r8)     // Catch: all -> 0x0087
            r0.<init>(r8, r9, r6)     // Catch: all -> 0x0087
            r1.b(r0)     // Catch: all -> 0x0087
            return
        L_0x0034:
            com.oplus.aiunit.vision.qk7$e r9 = new com.oplus.aiunit.vision.qk7$e     // Catch: all -> 0x0087
            r9.<init>(r11, r3, r8)     // Catch: all -> 0x0087
            r3.element = r9     // Catch: all -> 0x0087
            r2.b(r9)     // Catch: all -> 0x0087
            r8 = 0
            boolean r8 = r11.f(r6, r8)     // Catch: all -> 0x0087
            if (r8 == 0) goto L_0x0059
            T r0 = r3.element     // Catch: all -> 0x0087
            com.oplus.aiunit.vision.moa r0 = (com.oplus.aiunit.vision.moa) r0     // Catch: all -> 0x0087
            r2.S(r0)     // Catch: all -> 0x0087
            com.oplus.aiunit.vision.eme r0 = new com.oplus.aiunit.vision.eme     // Catch: all -> 0x0087
            java.lang.String r8 = com.oplus.aiunit.vision.v3j.a(r7)     // Catch: all -> 0x0087
            r0.<init>(r7, r8, r6)     // Catch: all -> 0x0087
            r1.b(r0)     // Catch: all -> 0x0087
            return
        L_0x0059:
            long r8 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0087
            r11.b = r8     // Catch: all -> 0x0087
            r11.h()     // Catch: all -> 0x0087
            com.oplus.aiunit.vision.tbj r8 = new com.oplus.aiunit.vision.tbj     // Catch: all -> 0x0087
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline r9 = r2.t()     // Catch: all -> 0x0087
            java.lang.String r10 = "getCurrentTimeline(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)     // Catch: all -> 0x0087
            r8.<init>(r9, r0)     // Catch: all -> 0x0087
            r8.a()     // Catch: all -> 0x0087
            g(r2)     // Catch: all -> 0x0087
            com.oplus.aiunit.vision.v15 r8 = new com.oplus.aiunit.vision.v15     // Catch: all -> 0x0087
            java.lang.String r9 = r11.c     // Catch: all -> 0x0087
            r8.<init>(r2, r0, r9, r1)     // Catch: all -> 0x0087
            r8.a()     // Catch: all -> 0x0087
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0087
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x0087
            goto L_0x0092
        L_0x0087:
            r0 = move-exception
            kotlin.Result$Companion r8 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x0092:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x00bb
            com.oplus.aiunit.vision.qk7$f r8 = new com.oplus.aiunit.vision.qk7$f
            r8.<init>(r0)
            r0 = 4
            com.oplus.aiunit.vision.kg8.s(r4, r5, r6, r8, r0)
            T r0 = r3.element
            com.oplus.aiunit.vision.moa r0 = (com.oplus.aiunit.vision.moa) r0
            r2.S(r0)
            boolean r11 = r11.i
            if (r11 == 0) goto L_0x00ad
            goto L_0x00af
        L_0x00ad:
            r7 = 8
        L_0x00af:
            com.oplus.aiunit.vision.eme r11 = new com.oplus.aiunit.vision.eme
            java.lang.String r0 = com.oplus.aiunit.vision.v3j.a(r7)
            r11.<init>(r7, r0, r6)
            r1.b(r11)
        L_0x00bb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qk7.i():void");
    }

    /* compiled from: ExportVideoTask.kt */
    /* loaded from: classes11.dex */
    public static final class e implements moa {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qk7 f9033a;
        public final /* synthetic */ Ref.ObjectRef<moa> b;
        public final /* synthetic */ ArrayList<o7h> c;

        public e(qk7 qk7, Ref.ObjectRef<moa> objectRef, ArrayList<o7h> arrayList) {
            this.f9033a = qk7;
            this.b = objectRef;
            this.c = arrayList;
        }

        @Override // com.oplus.aiunit.vision.moa
        public final void b(boolean z) {
            qk7 qk7 = this.f9033a;
            qk7.e.e(tgn.e.a().d());
            qk7.e.S(this.b.element);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new pk7(qk7, z, this.c, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.moa
        public final void c() {
            qk7 qk7 = this.f9033a;
            qk7.e.e(tgn.e.a().d());
            qk7.e.S(this.b.element);
            kg8.b("ExportVideoTask", 3, "processSaveLivePhoto onVideoSaveFail");
            qk7.h.b(new eme<>(2, v3j.a(2), null));
        }

        @Override // com.oplus.aiunit.vision.moa
        public final void d(float f) {
            this.f9033a.h.a(f);
        }

        @Override // com.oplus.aiunit.vision.moa
        public final void e() {
        }

        @Override // com.oplus.aiunit.vision.moa
        public final void a(int i) {
        }
    }
}
