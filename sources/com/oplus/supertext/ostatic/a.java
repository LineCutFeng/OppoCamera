package com.oplus.supertext.ostatic;

import com.oplus.aiunit.vision.c0c;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import com.oplus.aiunit.vision.xud;
import com.oplus.supertext.ostatic.SuperTextStatic;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: SuperTextStatic.kt */
/* loaded from: classes8.dex */
public final class a implements SuperTextStatic.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef<xud> f16029a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ long c;

    public a(Ref.ObjectRef<xud> objectRef, CountDownLatch countDownLatch, long j) {
        this.f16029a = objectRef;
        this.b = countDownLatch;
        this.c = j;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.oplus.aiunit.vision.xud */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.supertext.ostatic.SuperTextStatic.a
    public final void a(xud xud) {
        Intrinsics.checkNotNullParameter(xud, "ocrResultWrap");
        this.f16029a.element = xud;
        this.b.countDown();
        c0c.c("SuperTextStatic", "<ocrBitmapSync> success, time = " + (System.currentTimeMillis() - this.c) + "ms");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.oplus.aiunit.vision.xud] */
    @Override // com.oplus.supertext.ostatic.SuperTextStatic.a
    public final void onError(int i) {
        this.f16029a.element = new xud(new OCRResult(), i);
        this.b.countDown();
        c0c.e("SuperTextStatic", "<ocrBitmapSync> failed, time = " + (System.currentTimeMillis() - this.c) + "ms");
    }
}
