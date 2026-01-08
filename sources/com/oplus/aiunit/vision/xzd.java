package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveExportUpdateExtenderTask.kt */
@SourceDebugExtension({"SMAP\nOliveExportUpdateExtenderTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveExportUpdateExtenderTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/export/OliveExportUpdateExtenderTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,70:1\n1#2:71\n46#3,3:72\n29#4:75\n81#5:76\n*S KotlinDebug\n*F\n+ 1 OliveExportUpdateExtenderTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/export/OliveExportUpdateExtenderTask\n*L\n48#1:72,3\n60#1:75\n60#1:76\n*E\n"})
/* loaded from: classes10.dex */
public final class xzd extends jv1 {
    public final String b = "OliveExportUpdateExtenderTask";

    /* compiled from: OliveExportUpdateExtenderTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Boolean bool) {
            super(0);
            this.$it = bool;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] write save info, success: " + this.$it;
        }
    }

    /* compiled from: OliveExportUpdateExtenderTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] failed to open ability";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xzd(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Throwable, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x014e  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0157  */
    @Override // com.oplus.aiunit.vision.jv1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
        // Method dump skipped, instructions count: 423
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xzd.a():void");
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
