package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileEncryptionInvoker.kt */
/* loaded from: classes11.dex */
public final class ru7 extends gq1 {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f9628a;

    /* compiled from: FileEncryptionInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $ex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$ex = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[parseIntent] exception: " + this.$ex;
        }
    }

    /* compiled from: FileEncryptionInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $ex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$ex = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release] exception: " + this.$ex;
        }
    }

    public ru7(BaseActivity baseActivity, ch6 ch6) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        this.f9628a = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final RectF l() {
        Lazy lazy = v3n.f11090a;
        kw6.t(this.f9628a.k());
        return v3n.b(true, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x008e  */
    @Override // com.oplus.aiunit.vision.gq1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.content.Intent x(android.content.Intent r17) {
        /*
        // Method dump skipped, instructions count: 206
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ru7.x(android.content.Intent):android.content.Intent");
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final void z() {
        Object obj;
        kg8.e("FileEncryptionInvoker", "[release]", null);
        BaseActivity baseActivity = this.f9628a;
        if (baseActivity instanceof EditorIntroActivity) {
            ((EditorIntroActivity) baseActivity).l0().a(true);
            e6b.b().a("data_timeline");
            try {
                Result.Companion companion = Result.Companion;
                baseActivity.finishActivity(5);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.s("FileEncryptionInvoker", 3, null, new b(r4), 4);
            }
        }
    }
}
