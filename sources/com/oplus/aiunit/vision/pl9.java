package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: HDFaceScanner.kt */
@SourceDebugExtension({"SMAP\nHDFaceScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HDFaceScanner.kt\ncom/oplus/gallery/framework/abilities/scan/face/HDFaceScanner\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,409:1\n17#2,6:410\n766#3:416\n857#3,2:417\n1855#3,2:419\n1655#3,8:421\n1855#3,2:429\n*S KotlinDebug\n*F\n+ 1 HDFaceScanner.kt\ncom/oplus/gallery/framework/abilities/scan/face/HDFaceScanner\n*L\n139#1:410,6\n199#1:416\n199#1:417,2\n199#1:419,2\n217#1:421,8\n221#1:429,2\n*E\n"})
/* loaded from: classes9.dex */
public final class pl9 extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final baa f8552a;
    public final faa b;
    public int c;
    public boolean d;
    public boolean e;
    public int f;
    public final Lazy g = LazyKt.lazy(a.INSTANCE);

    /* compiled from: HDFaceScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light_low", false, 6));
        }
    }

    /* compiled from: HDFaceScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan: HD face scan end";
        }
    }

    /* compiled from: HDFaceScanner.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $triggerType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$triggerType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan: start HD face scan triggerType =" + this.$triggerType;
        }
    }

    /* compiled from: HDFaceScanner.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, start HD face scan trigger off";
        }
    }

    /* compiled from: HDFaceScanner.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ pl9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(pl9 pl9) {
            super(0);
            this.this$0 = pl9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan: HD face scannedCount = " + this.this$0.f + " , maxScanCount = " + this.this$0.b();
        }
    }

    /* compiled from: HDFaceScanner.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ pl9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(pl9 pl9) {
            super(0);
            this.this$0 = pl9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan: HD face scanned count greater than max count, max:" + this.this$0.b() + " , scannedCount:" + this.this$0.f;
        }
    }

    /* compiled from: HDFaceScanner.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan: HD face all image is new, not need scan";
        }
    }

    /* compiled from: HDFaceScanner.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan: HD face scan run in low power consumption mode, no need to scan";
        }
    }

    /* compiled from: HDFaceScanner.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan: HD face scan is interrupted , not need to scan";
        }
    }

    /* compiled from: HDFaceScanner.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan: HD face scan deltaScan cost time:" + this.$it;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pl9(Context context, os8 os8, boolean z) {
        super(context);
        x15 x15;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        faa faa = (faa) ((GalleryApplication) applicationContext).a(faa.class);
        this.b = faa;
        if (faa != null) {
            x15 = faa.Y1(context);
        } else {
            x15 = null;
        }
        this.f8552a = x15;
        this.f = 0;
        this.e = false;
        this.mGalleryScanProgressCollector = os8;
        this.mCanScanWhenGalleryRunOnTop = z;
    }

    public final int b() {
        return RangesKt.coerceAtMost(this.mScanConfig.b, 500);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 524288;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "HDFaceScanner";
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 14, insn: 0x0433: MOVE  (r13 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:176:0x0433
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    @Override // com.oplus.aiunit.vision.vm8
    public final void onScan(
/*
[1099] Method generation error in method: com.oplus.aiunit.vision.pl9.onScan(int, com.oplus.aiunit.vision.aej):void, file: classes9.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:195)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:344)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    
*/

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return true;
    }
}
