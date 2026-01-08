package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveSaveExifTask.kt */
@SourceDebugExtension({"SMAP\nOliveSaveExifTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveSaveExifTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/olive/OliveSaveExifTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
/* loaded from: classes10.dex */
public final class n1e extends jv1 {
    public final String b = "OliveSaveExifTask";

    /* compiled from: OliveSaveExifTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Uri> $srcUri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef<Uri> objectRef) {
            super(0);
            this.$srcUri = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, srcUri=" + que.b.a(this.$srcUri.element.toString());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n1e(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: com.oplus.gallery.foundation.exif.raw.b$c */
    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: com.oplus.gallery.foundation.exif.raw.b$c */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: com.oplus.gallery.foundation.exif.raw.b$c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r5v13, types: [T, android.net.Uri] */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.aiunit.vision.jv1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
        // Method dump skipped, instructions count: 324
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n1e.a():void");
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
