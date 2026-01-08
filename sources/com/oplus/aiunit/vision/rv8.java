package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GenerateCommonSaveAttrTask.kt */
/* loaded from: classes10.dex */
public final class rv8 extends jv1 {
    public final String b = "GenerateCommonSaveAttrTask";

    /* compiled from: GenerateCommonSaveAttrTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ContentValues $targetContentValues;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ContentValues contentValues) {
            super(0);
            this.$targetContentValues = contentValues;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createTargetContentValues, values=" + this.$targetContentValues;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rv8(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0072, code lost:
        if (r3 == true) goto L_0x0076;
     */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0111  */
    @Override // com.oplus.aiunit.vision.jv1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
        // Method dump skipped, instructions count: 326
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rv8.a():void");
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
