package com.oplus.supertext.ostatic;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.oplus.aiunit.vision.c0c;
import com.oplus.aiunit.vision.e32;
import com.oplus.aiunit.vision.ftd;
import com.oplus.aiunit.vision.gjl;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import com.oplus.aiunit.vision.ukh;
import com.oplus.aiunit.vision.xhl;
import com.oplus.aiunit.vision.xud;
import com.oplus.aiunit.vision.ysd;
import com.oplus.supertext.ostatic.SuperTextStatic;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SuperTextStatic.kt */
/* loaded from: classes8.dex */
public final class SuperTextStatic {

    /* renamed from: a  reason: collision with root package name */
    public final Context f16027a;
    public final HandlerThread f;
    public Handler g;
    public boolean k;
    public final boolean b = true;
    public final Lazy c = LazyKt.lazy(new c(this));
    public final Lazy d = LazyKt.lazy(new e(this));
    public final Lazy e = LazyKt.lazy(new d(this));
    public final Handler h = new Handler(Looper.getMainLooper());
    public final ReentrantLock i = new ReentrantLock();
    public final xud j = new xud(new OCRResult(), 1004);
    public final OcrType l = OcrType.OCR_AUTO;

    /* compiled from: SuperTextStatic.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/supertext/ostatic/SuperTextStatic$OcrType;", "", "(Ljava/lang/String;I)V", "OCR_AUTO", "OCR_SERVICE", "OCR_AIUNIT", "OCR_CLOUD", "ostatic_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class OcrType extends Enum<OcrType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OcrType[] $VALUES;
        public static final OcrType OCR_AUTO = new OcrType("OCR_AUTO", 0);
        public static final OcrType OCR_SERVICE = new OcrType("OCR_SERVICE", 1);
        public static final OcrType OCR_AIUNIT = new OcrType("OCR_AIUNIT", 2);
        public static final OcrType OCR_CLOUD = new OcrType("OCR_CLOUD", 3);

        private static final /* synthetic */ OcrType[] $values() {
            return new OcrType[]{OCR_AUTO, OCR_SERVICE, OCR_AIUNIT, OCR_CLOUD};
        }

        static {
            OcrType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private OcrType(String str, int i) {
        }

        public static EnumEntries<OcrType> getEntries() {
            return $ENTRIES;
        }

        public static OcrType valueOf(String str) {
            return (OcrType) Enum.valueOf(OcrType.class, str);
        }

        public static OcrType[] values() {
            return (OcrType[]) $VALUES.clone();
        }
    }

    /* compiled from: SuperTextStatic.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(xud xud);

        void onError(int i);
    }

    /* compiled from: SuperTextStatic.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f16028a;

        static {
            int[] iArr = new int[OcrType.values().length];
            try {
                iArr[OcrType.OCR_AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OcrType.OCR_AIUNIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OcrType.OCR_SERVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OcrType.OCR_CLOUD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f16028a = iArr;
        }
    }

    /* compiled from: SuperTextStatic.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<ysd> {
        final /* synthetic */ SuperTextStatic this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SuperTextStatic superTextStatic) {
            super(0);
            this.this$0 = superTextStatic;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ysd invoke() {
            return new ysd(this.this$0.f16027a);
        }
    }

    /* compiled from: SuperTextStatic.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<ftd> {
        final /* synthetic */ SuperTextStatic this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SuperTextStatic superTextStatic) {
            super(0);
            this.this$0 = superTextStatic;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ftd invoke() {
            Context applicationContext = this.this$0.f16027a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return new ftd(applicationContext);
        }
    }

    /* compiled from: SuperTextStatic.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<ukh> {
        final /* synthetic */ SuperTextStatic this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SuperTextStatic superTextStatic) {
            super(0);
            this.this$0 = superTextStatic;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ukh invoke() {
            return new ukh(this.this$0.f16027a);
        }
    }

    public SuperTextStatic(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f16027a = context;
        HandlerThread handlerThread = new HandlerThread("supertext_static_thread");
        this.f = handlerThread;
        handlerThread.start();
        this.g = new Handler(handlerThread.getLooper());
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Context context2 = xhl.f12126a;
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        xhl.f12126a = applicationContext;
        Context context3 = gjl.f4611a;
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        gjl.f4611a = applicationContext;
    }

    public static void a(SuperTextStatic superTextStatic, e32 e32, a aVar, boolean z, OcrType ocrType) {
        c0c.c("SuperTextStatic", "ocrBitmapCompressor mIsRelease " + superTextStatic.k);
        superTextStatic.h.post(new Runnable(aVar, superTextStatic, ocrType, z, null, "zh") { // from class: com.oplus.aiunit.vision.qjl
            public final /* synthetic */ SuperTextStatic.a b;
            public final /* synthetic */ SuperTextStatic c;
            public final /* synthetic */ SuperTextStatic.OcrType d;
            public final /* synthetic */ boolean e;
            public final /* synthetic */ List f;
            public final /* synthetic */ String g;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                Handler handler;
                Handler handler2;
                e32 e322 = e32.this;
                Intrinsics.checkNotNullParameter(e322, "$bitmapCompressor");
                SuperTextStatic.a aVar2 = this.b;
                Intrinsics.checkNotNullParameter(aVar2, "$callback");
                SuperTextStatic superTextStatic2 = this.c;
                Intrinsics.checkNotNullParameter(superTextStatic2, "this$0");
                SuperTextStatic.OcrType ocrType2 = this.d;
                Intrinsics.checkNotNullParameter(ocrType2, "$ocrType");
                Intrinsics.checkNotNullParameter(this.g, "$language");
                Bitmap bitmap = e322.f3524a;
                if (bitmap == null || bitmap.isRecycled()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    c0c.b("SuperTextStatic", "ocrBitmapCompressor bitmap isInvalid");
                    aVar2.onError(1001);
                } else if (superTextStatic2.k) {
                    aVar2.onError(1006);
                } else {
                    int i = SuperTextStatic.b.f16028a[ocrType2.ordinal()];
                    boolean z3 = this.e;
                    Context context = superTextStatic2.f16027a;
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3 && (handler2 = superTextStatic2.g) != null) {
                                handler2.post(
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x006b: INVOKE  
                                      (r3v8 'handler2' android.os.Handler)
                                      (wrap: com.oplus.aiunit.vision.rjl : 0x0068: CONSTRUCTOR  (r4v9 com.oplus.aiunit.vision.rjl A[REMOVE]) = 
                                      (r2v1 'superTextStatic2' com.oplus.supertext.ostatic.SuperTextStatic)
                                      (r0v0 'e322' com.oplus.aiunit.vision.e32)
                                      (r7v1 'z3' boolean)
                                      (r1v1 'aVar2' com.oplus.supertext.ostatic.SuperTextStatic$a)
                                     call: com.oplus.aiunit.vision.rjl.<init>(com.oplus.supertext.ostatic.SuperTextStatic, com.oplus.aiunit.vision.e32, boolean, com.oplus.supertext.ostatic.SuperTextStatic$a):void type: CONSTRUCTOR)
                                     type: VIRTUAL call: android.os.Handler.post(java.lang.Runnable):boolean in method: com.oplus.aiunit.vision.qjl.run():void, file: classes8.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:151)
                                    	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:170)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:147)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.rjl, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                                    	... 43 more
                                    */
                                /*
                                    this = this;
                                    com.oplus.aiunit.vision.e32 r0 = com.oplus.aiunit.vision.e32.this
                                    java.lang.String r1 = "$bitmapCompressor"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                                    com.oplus.supertext.ostatic.SuperTextStatic$a r1 = r7.b
                                    java.lang.String r2 = "$callback"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
                                    com.oplus.supertext.ostatic.SuperTextStatic r2 = r7.c
                                    java.lang.String r3 = "this$0"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
                                    com.oplus.supertext.ostatic.SuperTextStatic$OcrType r3 = r7.d
                                    java.lang.String r4 = "$ocrType"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4)
                                    java.lang.String r4 = "$language"
                                    java.lang.String r5 = r7.g
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
                                    android.graphics.Bitmap r4 = r0.f3524a
                                    r5 = 1
                                    if (r4 == 0) goto L_0x0032
                                    boolean r4 = r4.isRecycled()
                                    if (r4 == 0) goto L_0x0030
                                    goto L_0x0032
                                L_0x0030:
                                    r4 = 0
                                    goto L_0x0033
                                L_0x0032:
                                    r4 = r5
                                L_0x0033:
                                    if (r4 == 0) goto L_0x0043
                                    java.lang.String r7 = "SuperTextStatic"
                                    java.lang.String r0 = "ocrBitmapCompressor bitmap isInvalid"
                                    com.oplus.aiunit.vision.c0c.b(r7, r0)
                                    r7 = 1001(0x3e9, float:1.403E-42)
                                    r1.onError(r7)
                                    goto L_0x00a1
                                L_0x0043:
                                    boolean r4 = r2.k
                                    if (r4 == 0) goto L_0x004d
                                    r7 = 1006(0x3ee, float:1.41E-42)
                                    r1.onError(r7)
                                    goto L_0x00a1
                                L_0x004d:
                                    int[] r4 = com.oplus.supertext.ostatic.SuperTextStatic.b.f16028a
                                    int r3 = r3.ordinal()
                                    r3 = r4[r3]
                                    r4 = 2
                                    boolean r7 = r7.e
                                    android.content.Context r6 = r2.f16027a
                                    if (r3 == r5) goto L_0x0082
                                    if (r3 == r4) goto L_0x006f
                                    r4 = 3
                                    if (r3 == r4) goto L_0x0062
                                    goto L_0x00a1
                                L_0x0062:
                                    android.os.Handler r3 = r2.g
                                    if (r3 == 0) goto L_0x00a1
                                    com.oplus.aiunit.vision.rjl r4 = new com.oplus.aiunit.vision.rjl
                                    r4.<init>(r2, r0, r7, r1)
                                    r3.post(r4)
                                    goto L_0x00a1
                                L_0x006f:
                                    boolean r7 = com.oplus.aiunit.vision.ibn.a(r6)
                                    if (r7 == 0) goto L_0x00a1
                                    android.os.Handler r7 = r2.g
                                    if (r7 == 0) goto L_0x00a1
                                    com.oplus.aiunit.vision.lf8 r3 = new com.oplus.aiunit.vision.lf8
                                    r3.<init>(r4, r2, r0, r1)
                                    r7.post(r3)
                                    goto L_0x00a1
                                L_0x0082:
                                    boolean r3 = com.oplus.aiunit.vision.ibn.a(r6)
                                    if (r3 == 0) goto L_0x0095
                                    android.os.Handler r7 = r2.g
                                    if (r7 == 0) goto L_0x00a1
                                    com.oplus.aiunit.vision.lf8 r3 = new com.oplus.aiunit.vision.lf8
                                    r3.<init>(r4, r2, r0, r1)
                                    r7.post(r3)
                                    goto L_0x00a1
                                L_0x0095:
                                    android.os.Handler r3 = r2.g
                                    if (r3 == 0) goto L_0x00a1
                                    com.oplus.aiunit.vision.rjl r4 = new com.oplus.aiunit.vision.rjl
                                    r4.<init>(r2, r0, r7, r1)
                                    r3.post(r4)
                                L_0x00a1:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qjl.run():void");
                            }
                        });
                    }

                    /* JADX INFO: finally extract failed */
                    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.oplus.aiunit.vision.xud] */
                    public final xud b(e32 e32, boolean z) {
                        boolean z2;
                        ReentrantLock reentrantLock = this.i;
                        long currentTimeMillis = System.currentTimeMillis();
                        c0c.c("SuperTextStatic", "--------------------ocr sync header--------------------");
                        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                            c0c.b("SuperTextStatic", "cannot ocr bitmap sync on [Main Thread] ！");
                            return new xud(new OCRResult(), 1005);
                        }
                        Bitmap bitmap = e32.f3524a;
                        if (bitmap == null || bitmap.isRecycled()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            c0c.b("SuperTextStatic", "ocrBitmapCompressorSync bitmap isInvalid");
                            return new xud(new OCRResult(), 1001);
                        }
                        try {
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = this.j;
                            try {
                                reentrantLock.lock();
                                CountDownLatch countDownLatch = new CountDownLatch(1);
                                a(this, e32, new a(objectRef, countDownLatch, currentTimeMillis), z, this.l);
                                countDownLatch.await(60, TimeUnit.SECONDS);
                            } catch (Exception e2) {
                                c0c.b("SuperTextStatic", "ocr bitmap exception: " + e2);
                            }
                            reentrantLock.unlock();
                            c0c.c("SuperTextStatic", "<ocrBitmapSync> finished, time = " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
                            c0c.c("SuperTextStatic", "--------------------ocr sync footer--------------------");
                            return (xud) objectRef.element;
                        } catch (Throwable th) {
                            reentrantLock.unlock();
                            throw th;
                        }
                    }
                }
