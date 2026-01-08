package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.R$string;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterSheet.kt */
/* loaded from: classes10.dex */
public final class c40 implements h2a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a40 f2636a;
    public final /* synthetic */ Function0<Unit> b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* compiled from: AiFilterSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ a40 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(a40 a40) {
            super(0);
            this.this$0 = a40;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getClass();
            kim.g(R$string.picture3d_ai_filter_toast_effect_failed);
        }
    }

    public c40(a40 a40, Function0<Unit> function0, long j, int i, int i2) {
        this.f2636a = a40;
        this.b = function0;
        this.c = j;
        this.d = i;
        this.e = i2;
    }

    @Override // com.oplus.aiunit.vision.h2a
    public final void a() {
        a40 a40 = this.f2636a;
        a aVar = new a(a40);
        a40.getClass();
        a40.c0(aVar);
        this.b.invoke();
        long currentTimeMillis = System.currentTimeMillis() - this.c;
        HashMap hashMap = new HashMap();
        hashMap.put("template_position", String.valueOf(this.d));
        hashMap.put("mix_time", String.valueOf(currentTimeMillis));
        hashMap.put("mix_result", "0");
        kge<Integer> kge = c9h.f2690a;
        c9h.a("2006007027", hashMap);
    }

    @Override // com.oplus.aiunit.vision.h2a
    public final void b(int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        a40 a40 = this.f2636a;
        b40 b40 = new b40(a40, this.e, bitmap);
        a40.getClass();
        a40.c0(b40);
        a40.c.p(bitmap);
        this.b.invoke();
        HashMap hashMap = new HashMap();
        hashMap.put("template_position", String.valueOf(this.d));
        hashMap.put("mix_time", String.valueOf(System.currentTimeMillis() - this.c));
        hashMap.put("mix_result", "1");
        hashMap.put("ai_mixmodel", String.valueOf(i));
        kge<Integer> kge = c9h.f2690a;
        c9h.a("2006007027", hashMap);
    }
}
