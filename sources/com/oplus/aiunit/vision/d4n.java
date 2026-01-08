package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.oplus.aiunit.vision.a7l;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UncaughtViewAction.kt */
@SourceDebugExtension({"SMAP\nUncaughtViewAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UncaughtViewAction.kt\ncom/oplus/gallery/basebiz/viewgallery/viewaction/UncaughtViewAction\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"})
/* loaded from: classes8.dex */
public final class d4n extends fln {
    public final String b = "UncaughtViewAction";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d4n(ViewGalleryActivity viewGalleryActivity, l6b l6b) {
        super(viewGalleryActivity, l6b);
        Intrinsics.checkNotNullParameter(viewGalleryActivity, "activity");
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
    }

    @Override // com.oplus.aiunit.vision.fln
    public final String b() {
        return this.b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r25v0, resolved type: com.oplus.aiunit.vision.d4n */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v50, types: [android.os.Bundle, java.lang.String] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.fln
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(com.oplus.aiunit.vision.ka7 r26, android.content.Intent r27) {
        /*
        // Method dump skipped, instructions count: 563
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.d4n.d(com.oplus.aiunit.vision.ka7, android.content.Intent):boolean");
    }

    @Override // com.oplus.aiunit.vision.fln
    public final void e(l6b l6b) {
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
        l6b.e = true;
    }

    public final void i() {
        new a7l.a((Object) this.f4198a, new Bundle(), new pkh("router://app/main_activity"), (Integer) null, (Bundle) null, false, false, (Function1) a.INSTANCE, (int) PsExtractor.VIDEO_STREAM_MASK).a();
    }

    /* compiled from: UncaughtViewAction.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Intent, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final void invoke(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.addFlags(268468224);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
            invoke(intent);
            return Unit.INSTANCE;
        }
    }
}
