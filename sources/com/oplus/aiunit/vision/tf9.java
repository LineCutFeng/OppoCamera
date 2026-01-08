package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class tf9 implements s3j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ re9 f10324a;
    public final /* synthetic */ nc9 b;
    public final /* synthetic */ Function1<Boolean, Unit> c;

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<updateOriginResolutionTexture> load failed!";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public tf9(re9 re9, nc9 nc9, Function1<? super Boolean, Unit> function1) {
        this.f10324a = re9;
        this.b = nc9;
        this.c = function1;
    }

    @Override // com.oplus.aiunit.vision.s3j
    public final void a(uu8 uu8) {
        Intrinsics.checkNotNullParameter(uu8, "expressionResult");
    }

    @Override // com.oplus.aiunit.vision.s3j
    public final void b(Integer num) {
        kg8.H("GroupPhotoSheet", 3, a.INSTANCE);
        Function1<Boolean, Unit> function1 = this.c;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    @Override // com.oplus.aiunit.vision.s3j
    public final void c(cwi cwi, boolean z) {
        Intrinsics.checkNotNullParameter(cwi, "resolutionResult");
    }

    @Override // com.oplus.aiunit.vision.s3j
    public final void onCompleted(Bitmap bitmap) {
        if (bitmap != null) {
            this.f10324a.s0(bitmap, this.b);
            Function1<Boolean, Unit> function1 = this.c;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s3j
    public final void d() {
    }

    @Override // com.oplus.aiunit.vision.s3j
    public final void onCanceled() {
    }
}
