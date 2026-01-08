package com.oplus.gallery.photoeditor.editingvvm.operating;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tp4;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecoverPreviewInterceptor.kt */
@SourceDebugExtension({"SMAP\nRecoverPreviewInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoverPreviewInterceptor.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/CheckParametricRecordInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n1#2:202\n*E\n"})
/* loaded from: classes10.dex */
public final class b extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final RecoverPreviewManager f14929a;
    public final String b = "RecoverPreviewIntercept";
    public boolean c;

    /* compiled from: RecoverPreviewInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "waiting: RecoverPreviewIntercept";
        }
    }

    public b(RecoverPreviewManager recoverPreviewManager) {
        Intrinsics.checkNotNullParameter(recoverPreviewManager, "recoverPreviewManager");
        this.f14929a = recoverPreviewManager;
    }

    /* JADX WARNING: Removed duplicated region for block: B:155:0x0280  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x0299  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x02ec  */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x02ef  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x03ef  */
    @Override // com.oplus.aiunit.vision.tp4
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(android.os.Bundle r62) {
        /*
        // Method dump skipped, instructions count: 1085
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.b.b(android.os.Bundle):boolean");
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        kg8.c(this.b, 3, a.INSTANCE);
    }
}
