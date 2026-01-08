package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CreateOliveTask.kt */
@SourceDebugExtension({"SMAP\nCreateOliveTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateOliveTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/olive/CreateOliveTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,276:1\n1#2:277\n*E\n"})
/* loaded from: classes10.dex */
public final class yx4 extends jv1 {

    /* compiled from: CreateOliveTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] filePath or fileUri or targetFile is null";
        }
    }

    /* compiled from: CreateOliveTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $coverBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap) {
            super(0);
            this.$coverBitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[run] bitmap = ");
            mqa.a(this.$coverBitmap, sb, " x ");
            sb.append(this.$coverBitmap.getHeight());
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yx4(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Throwable, java.lang.Object, java.lang.String, java.lang.String[]] */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ca, code lost:
        if (r13.h == true) goto L_0x00d0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01cc A[Catch: all -> 0x03c7, TryCatch #10 {all -> 0x03c7, blocks: (B:84:0x01af, B:86:0x01b9, B:88:0x01bf, B:90:0x01cc, B:94:0x01d7, B:97:0x01ef, B:99:0x01f5, B:164:0x03b2, B:165:0x03c6), top: B:183:0x01af }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01d1  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01d7 A[Catch: all -> 0x03c7, TryCatch #10 {all -> 0x03c7, blocks: (B:84:0x01af, B:86:0x01b9, B:88:0x01bf, B:90:0x01cc, B:94:0x01d7, B:97:0x01ef, B:99:0x01f5, B:164:0x03b2, B:165:0x03c6), top: B:183:0x01af }] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01ec  */
    @Override // com.oplus.aiunit.vision.jv1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
        // Method dump skipped, instructions count: 986
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yx4.a():void");
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return "CreateOliveTask";
    }
}
