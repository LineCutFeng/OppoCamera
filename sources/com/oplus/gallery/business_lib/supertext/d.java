package com.oplus.gallery.business_lib.supertext;

import com.oplus.aiunit.vision.e32;
import com.oplus.aiunit.vision.fcb;
import com.oplus.aiunit.vision.hhl;
import com.oplus.aiunit.vision.hwh;
import com.oplus.aiunit.vision.inb;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o90;
import com.oplus.aiunit.vision.oil;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.tb5;
import com.oplus.aiunit.vision.xud;
import com.oplus.aiunit.vision.yil;
import com.oplus.aiunit.vision.z2c;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.business_lib.supertext.SuperTextOcrAbility;
import com.oplus.gallery.business_lib.supertext.a;
import com.oplus.supertext.ostatic.SuperTextStatic;
import java.util.concurrent.Future;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function0<Unit> {
    final /* synthetic */ yil $callback;
    final /* synthetic */ long $startTime;
    final /* synthetic */ oil $superTextImageInfo;
    final /* synthetic */ a $this_run;

    /* compiled from: SuperTextAbility.kt */
    /* loaded from: classes8.dex */
    public static final class a implements SuperTextStatic.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ yil f13605a;
        public final /* synthetic */ oil b;
        public final /* synthetic */ long c;
        public final /* synthetic */ a d;

        /* compiled from: SuperTextAbility.kt */
        /* renamed from: com.oplus.gallery.business_lib.supertext.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0671a extends Lambda implements Function0<Future<Unit>> {
            final /* synthetic */ o90 $aiUnitOcrResultWrap;
            final /* synthetic */ xud $ocrResultWrap;
            final /* synthetic */ oil $superTextImageInfo;
            final /* synthetic */ a $this_run;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0671a(a aVar, oil oil, o90 o90, xud xud) {
                super(0);
                this.$this_run = aVar;
                this.$superTextImageInfo = oil;
                this.$aiUnitOcrResultWrap = o90;
                this.$ocrResultWrap = xud;
            }

            /* access modifiers changed from: private */
            public static final Unit invoke$lambda$0(oil oil, o90 o90, xud xud, a aVar, fcb fcb) {
                Intrinsics.checkNotNullParameter(oil, "$superTextImageInfo");
                Intrinsics.checkNotNullParameter(o90, "$aiUnitOcrResultWrap");
                Intrinsics.checkNotNullParameter(xud, "$ocrResultWrap");
                Intrinsics.checkNotNullParameter(aVar, "$this_run");
                Intrinsics.checkNotNullParameter(fcb, "it");
                oil.d = new inb(o90);
                String str = xud.b;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                oil.e = str;
                a.C0667a aVar2 = a.h;
                oil.l = aVar.d();
                aVar.n(CollectionsKt.listOf(oil));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Future<Unit> invoke() {
                a aVar = this.$this_run;
                iwh iwh = aVar.f;
                if (iwh != null) {
                    return iwh.h(new hhl(aVar, this.$superTextImageInfo, this.$aiUnitOcrResultWrap, this.$ocrResultWrap));
                }
                return null;
            }
        }

        public a(a aVar, oil oil, yil yil, long j) {
            this.f13605a = yil;
            this.b = oil;
            this.c = j;
            this.d = aVar;
        }

        @Override // com.oplus.supertext.ostatic.SuperTextStatic.a
        public final void a(xud xud) {
            Intrinsics.checkNotNullParameter(xud, "ocrResultWrap");
            o90 o90 = new o90(xud);
            oil oil = this.b;
            o90.a(oil.k * oil.j);
            this.f13605a.a(o90);
            kg8.e("SuperTextAbility", "ocrPathWithCache, ocr cost time = " + (System.currentTimeMillis() - this.c) + "ms", null);
            a aVar = this.d;
            C0671a aVar2 = new C0671a(aVar, oil, o90, xud);
            if (aVar.f == null) {
                aVar.f = hwh.d(tb5.f10271a, 0, "SuperTextAbility", 1);
            }
            aVar2.invoke();
        }

        @Override // com.oplus.supertext.ostatic.SuperTextStatic.a
        public final void onError(int i) {
            z2c.a("ocrPathWithCache, onError, errorCode = ", i, "SuperTextAbility", null);
            this.f13605a.onError(i);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, oil oil, yil yil, long j) {
        super(0);
        this.$this_run = aVar;
        this.$superTextImageInfo = oil;
        this.$callback = yil;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        Object obj;
        SuperTextOcrAbility superTextOcrAbility = this.$this_run.b;
        if (superTextOcrAbility == null) {
            return null;
        }
        oil oil = this.$superTextImageInfo;
        String str = oil.f8074a;
        float floorMod = (float) Math.floorMod(oil.i, 360);
        yil yil = this.$callback;
        a aVar = new a(this.$this_run, this.$superTextImageInfo, yil, this.$startTime);
        SuperTextOcrAbility.EngineDeviceType engineDeviceType = SuperTextOcrAbility.EngineDeviceType.GPU;
        SuperTextOcrAbility.EngineDeviceType engineDeviceType2 = SuperTextOcrAbility.EngineDeviceType.CPU;
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(engineDeviceType, "engineDetectType");
        Intrinsics.checkNotNullParameter(engineDeviceType2, "engineRecognizeType");
        kg8.e("SuperTextOcrAbility", "ocrPath: " + que.b.a(str), null);
        superTextOcrAbility.b(engineDeviceType, engineDeviceType2);
        try {
            Result.Companion companion = Result.Companion;
            SuperTextStatic superTextStatic = superTextOcrAbility.f13599a;
            superTextStatic.getClass();
            Intrinsics.checkNotNullParameter(str, "path");
            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
            SuperTextStatic.a(superTextStatic, new e32(superTextStatic.f16027a, str, floorMod, superTextStatic.b), aVar, true, superTextStatic.l);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r11 = Result.m102exceptionOrNullimpl(obj);
        if (r11 != null) {
            kg8.o("SuperTextOcrAbility", "ocrBitmapWithPath, fail:" + r11.getMessage(), null);
            aVar.onError(1002);
        }
        return Unit.INSTANCE;
    }
}
