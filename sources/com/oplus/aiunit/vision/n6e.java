package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: OliveVideoEditWatermarkConverter.kt */
/* loaded from: classes10.dex */
public final class n6e extends Lambda implements Function2<Bitmap, RectF, Unit> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Function1<dln, Unit> $callback;
    final /* synthetic */ String $md5;
    final /* synthetic */ long $startTime;
    final /* synthetic */ o6e this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.dln, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n6e(Bitmap bitmap, Function1<? super dln, Unit> function1, o6e o6e, String str, long j) {
        super(2);
        this.$bitmap = bitmap;
        this.$callback = function1;
        this.this$0 = o6e;
        this.$md5 = str;
        this.$startTime = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, RectF rectF) {
        invoke(bitmap, rectF);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, RectF rectF) {
        tt7 tt7;
        Boolean bool;
        w52.r(this.$bitmap);
        if (bitmap == null || bitmap.isRecycled() || rectF == null) {
            kg8.G(3, "OliveVideoEditWatermarkConverter", "[createEditWatermarkEffects] hollow watermark bitmap failed. displayRectF: " + rectF);
            this.$callback.invoke(null);
            return;
        }
        o6e o6e = this.this$0;
        String str = this.$md5;
        Intrinsics.checkNotNullExpressionValue(str, "$md5");
        o6e.getClass();
        StringBuilder a2 = wdo.a(str + '_');
        a2.append(rectF.left);
        a2.append('x');
        a2.append(rectF.top);
        a2.append('x');
        a2.append(rectF.right);
        a2.append('x');
        a2.append(rectF.bottom);
        String a3 = eq.a(a2.toString(), ".jpg");
        try {
            Result.Companion companion = Result.Companion;
            tt7 a4 = l52.a(bitmap, bitmap.getColorSpace(), new tt7(o6e.a().b, Thread.currentThread().getId() + a3), Bitmap.CompressFormat.JPEG, 100);
            tt7 = new tt7(o6e.a().b, a3);
            if (a4 != null) {
                bool = Boolean.valueOf(a4.b.renameTo(tt7.b));
            } else {
                bool = null;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Result.m99constructorimpl(Unit.INSTANCE);
            tt7 = null;
            if (tt7 != null) {
            }
            kg8.G(3, "OliveVideoEditWatermarkConverter", "[createEditWatermarkEffects] save hollow watermark bitmap failed");
            this.$callback.invoke(null);
        } else if (tt7 != null || !tt7.e()) {
            kg8.G(3, "OliveVideoEditWatermarkConverter", "[createEditWatermarkEffects] save hollow watermark bitmap failed");
            this.$callback.invoke(null);
        } else {
            StringBuilder sb = new StringBuilder("[createEditWatermarkEffects] from new, parse time: ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - j);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            kg8.b("OliveVideoEditWatermarkConverter", 3, sb.toString());
            Function1<dln, Unit> function1 = this.$callback;
            String f = tt7.f();
            Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
            function1.invoke(new dln(f, new Size(bitmap.getWidth(), bitmap.getHeight()), rectF));
        }
    }
}
