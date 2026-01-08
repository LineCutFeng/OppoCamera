package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveVideoEditWatermarkConverter.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.watermark.OliveVideoEditWatermarkConverter$createEditWatermarkEffects$4$1", f = "OliveVideoEditWatermarkConverter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class m6e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Function1<dln, Unit> $callback;
    final /* synthetic */ tt7 $file;
    int label;
    final /* synthetic */ o6e this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.dln, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m6e(Function1<? super dln, Unit> function1, o6e o6e, tt7 tt7, Bitmap bitmap, Continuation<? super m6e> continuation) {
        super(2, continuation);
        this.$callback = function1;
        this.this$0 = o6e;
        this.$file = tt7;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m6e(this.$callback, this.this$0, this.$file, this.$bitmap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RectF rectF;
        Float f;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Function1<dln, Unit> function1 = this.$callback;
            o6e o6e = this.this$0;
            tt7 tt7 = this.$file;
            o6e.getClass();
            BitmapFactory.Options j = w85.j(tt7.f());
            Size size = new Size(j.outWidth, j.outHeight);
            String j2 = tt7.j();
            Intrinsics.checkNotNullExpressionValue(j2, "getName(...)");
            String str = (String) CollectionsKt.last((List<? extends Object>) StringsKt__StringsKt.split$default(j2, new String[]{"_"}, false, 0, 6, (Object) null));
            Object value = o6e.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Matcher matcher = ((Pattern) value).matcher(str);
            ArrayList arrayList = new ArrayList();
            String str2 = "";
            while (matcher.find()) {
                try {
                    Result.Companion companion = Result.Companion;
                    String group = matcher.group(0);
                    Intrinsics.checkNotNullExpressionValue(group, "group(...)");
                    f = Result.m99constructorimpl(Float.valueOf(Float.parseFloat(group)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    f = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Float valueOf = Float.valueOf(0.0f);
                if (Result.m105isFailureimpl(f)) {
                    f = valueOf;
                }
                float floatValue = ((Number) f).floatValue();
                arrayList.add(Float.valueOf(floatValue));
                str2 = str2 + floatValue + '_';
            }
            kg8.b("OliveVideoEditWatermarkConverter", 3, k03.b("[parseEffectsByFile] inputStr: ", str, ", outputStr: ", str2));
            dln dln = null;
            if (arrayList.size() >= 4) {
                rectF = new RectF(((Number) arrayList.get(0)).floatValue(), ((Number) arrayList.get(1)).floatValue(), ((Number) arrayList.get(2)).floatValue(), ((Number) arrayList.get(3)).floatValue());
            } else {
                rectF = null;
            }
            if (rectF != null) {
                String f2 = tt7.f();
                Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
                dln = new dln(f2, size, rectF);
            }
            function1.invoke(dln);
            w52.r(this.$bitmap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m6e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
