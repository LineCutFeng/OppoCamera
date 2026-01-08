package com.oplus.gallery.business_lib.supertext;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.o90;
import com.oplus.aiunit.vision.xud;
import com.oplus.aiunit.vision.yil;
import com.oplus.aiunit.vision.z2c;
import com.oplus.gallery.business_lib.supertext.SuperTextOcrAbility;
import com.oplus.supertext.ostatic.SuperTextStatic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ yil $callback;
    final /* synthetic */ a this$0;

    /* compiled from: SuperTextAbility.kt */
    /* loaded from: classes8.dex */
    public static final class a implements SuperTextStatic.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ yil f13602a;

        public a(yil yil) {
            this.f13602a = yil;
        }

        @Override // com.oplus.supertext.ostatic.SuperTextStatic.a
        public final void a(xud xud) {
            Intrinsics.checkNotNullParameter(xud, "ocrResultWrap");
            this.f13602a.a(new o90(xud));
        }

        @Override // com.oplus.supertext.ostatic.SuperTextStatic.a
        public final void onError(int i) {
            z2c.a("ocrBitmap, error code = ", i, "SuperTextAbility", null);
            this.f13602a.onError(i);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, Bitmap bitmap, yil yil) {
        super(0);
        this.this$0 = aVar;
        this.$bitmap = bitmap;
        this.$callback = yil;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        SuperTextOcrAbility superTextOcrAbility = this.this$0.b;
        if (superTextOcrAbility == null) {
            return null;
        }
        Bitmap bitmap = this.$bitmap;
        SuperTextOcrAbility.EngineDeviceType engineDeviceType = SuperTextOcrAbility.EngineDeviceType.CPU;
        superTextOcrAbility.a(bitmap, engineDeviceType, engineDeviceType, new a(this.$callback));
        return Unit.INSTANCE;
    }
}
