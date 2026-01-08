package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;
import com.oplus.gallery.photoeditor.R$dimen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class l10 {
    public static final a j = new a();

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f6574a;
    public final rtl b;
    public final Context d;
    public final int f;
    public final String g;
    public final String h;
    public final d10 i;
    public final x30 c = new x30();
    public final ArrayList e = new ArrayList();

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    /* compiled from: AiFilterManager.kt */
    @SourceDebugExtension({"SMAP\nAiFilterManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiFilterManager.kt\ncom/oplus/gallery/pictureeditorpage/app/aifilter/controller/AiFilterManager$LoadAiFiltersTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,958:1\n1#2:959\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b implements na1.b<List<? extends e10>> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f6575a;
        public final Bitmap b;
        public final int c;
        public final String d;
        public final String e;
        public final List<odb> f;

        public b(Context context, Bitmap bitmap, int i, String str, String str2, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bitmap, "originBitmap");
            Intrinsics.checkNotNullParameter(str, "idsDir");
            Intrinsics.checkNotNullParameter(str2, "jsonCfgFile");
            Intrinsics.checkNotNullParameter(arrayList, "jsonList");
            this.f6575a = context;
            this.b = bitmap;
            this.c = i;
            this.d = str;
            this.e = str2;
            this.f = arrayList;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean a() {
            return true;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:222:0x04b9
            	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:86)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
            */
        @Override // com.oplus.aiunit.vision.na1.b
        public final java.util.List<? extends com.oplus.aiunit.vision.e10> b(com.oplus.aiunit.vision.na1.d r21) {
            /*
            // Method dump skipped, instructions count: 1218
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l10.b.b(com.oplus.aiunit.vision.na1$d):java.lang.Object");
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean onRelease() {
            return true;
        }
    }

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class c implements na1.b<byte[]> {

        /* renamed from: a  reason: collision with root package name */
        public final int f6576a;
        public final String b;

        public c(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "idsDir");
            this.f6576a = i;
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean a() {
            return true;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
            jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 6, insn: 0x0098: MOVE  (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:31:0x0098
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
            */
        @Override // com.oplus.aiunit.vision.na1.b
        public final byte[] b(
/*
[163] Method generation error in method: com.oplus.aiunit.vision.l10.c.b(com.oplus.aiunit.vision.na1$d):byte[], file: classes10.dex
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r12v0 ??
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

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean onRelease() {
            return true;
        }
    }

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class d implements na1.b<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final int f6577a;
        public final String b;
        public final String c;
        public final List<odb> d;

        public d(int i, String str, String str2, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(str, "idsDir");
            Intrinsics.checkNotNullParameter(str2, "jsonCfgFile");
            Intrinsics.checkNotNullParameter(arrayList, "jsonList");
            this.f6577a = i;
            this.b = str;
            this.c = str2;
            this.d = arrayList;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean a() {
            return true;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.na1.b
        public final Unit b(na1.d dVar) {
            String c;
            int size = this.d.size();
            synchronized (this.d) {
                Iterator<odb> it = this.d.iterator();
                while (it.hasNext()) {
                    Integer b = it.next().b();
                    int i = this.f6577a;
                    if (b != null && b.intValue() == i) {
                        it.remove();
                        a30.g(a30.a(this.f6577a, this.b));
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
            if (!(this.d.size() == size || (c = a30.c(this.d)) == null)) {
                a30.f(c, this.c);
            }
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean onRelease() {
            return true;
        }
    }

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class e implements na1.b<e10> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f6578a;
        public final Bitmap b;
        public final int c;
        public final String d;
        public final String e;
        public final List<odb> f;

        public e(Context context, Bitmap bitmap, int i, String str, String str2, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(str, "idsDir");
            Intrinsics.checkNotNullParameter(str2, "jsonCfgFile");
            Intrinsics.checkNotNullParameter(arrayList, "jsonList");
            this.f6578a = context;
            this.b = bitmap;
            this.c = i;
            this.d = str;
            this.e = str2;
            this.f = arrayList;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean a() {
            return true;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Removed duplicated region for block: B:57:0x0162  */
        /* JADX WARNING: Removed duplicated region for block: B:70:0x01ae  */
        @Override // com.oplus.aiunit.vision.na1.b
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.vision.e10 b(com.oplus.aiunit.vision.na1.d r18) {
            /*
            // Method dump skipped, instructions count: 453
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l10.e.b(com.oplus.aiunit.vision.na1$d):java.lang.Object");
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean onRelease() {
            return true;
        }
    }

    public l10(Context context, Bitmap bitmap, rtl rtl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "originBitmap");
        Intrinsics.checkNotNullParameter(rtl, "loader");
        this.f6574a = bitmap;
        this.b = rtl;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.d = applicationContext;
        this.i = new d10(applicationContext);
        int dimensionPixelSize = applicationContext.getResources().getDimensionPixelSize(R$dimen.picture3d_filter_image_item_width);
        this.f = (dimensionPixelSize <= 0 || dimensionPixelSize > 256) ? 256 : dimensionPixelSize;
        StringBuilder sb = new StringBuilder();
        sb.append(applicationContext.getFilesDir().getAbsolutePath());
        String str = tt7.c;
        String a2 = vdo.a(sb, str, "ai_filter/style");
        this.g = fq.a(a2, str, "ids");
        this.h = fq.a(a2, str, "ai_filter_config.json");
    }
}
