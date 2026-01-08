package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.z9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.codec.language.Soundex;

/* compiled from: AIEliminateRequester.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.engine.ai.AIEliminateRequester$debugLayers$1", f = "AIEliminateRequester.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAIEliminateRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateRequester.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/AIEliminateRequester$debugLayers$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1#2:203\n*E\n"})
/* loaded from: classes10.dex */
public final class ib extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ sqj $segmentResult;
    int label;
    final /* synthetic */ kb this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ib(kb kbVar, sqj sqj, Continuation<? super ib> continuation) {
        super(2, continuation);
        this.this$0 = kbVar;
        this.$segmentResult = sqj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ib(this.this$0, this.$segmentResult, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        boolean z;
        long j;
        Function0 function0;
        int i;
        Integer[] numArr;
        float f;
        float f2;
        LinkedHashMap linkedHashMap;
        int i2;
        int i3;
        int i4;
        Integer[] numArr2;
        float f3;
        float f4;
        int i5;
        long j2;
        Bitmap bitmap;
        ArrayList arrayList2;
        int argb;
        int intValue;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kb kbVar = this.this$0;
            u17 u17 = kbVar.f3933a.c;
            if (!(u17 == null || (arrayList = u17.d) == null)) {
                sqj sqj = this.$segmentResult;
                new z9();
                Bitmap bitmap2 = kbVar.f3933a.b;
                Intrinsics.checkNotNullParameter(bitmap2, "originBitmap");
                Intrinsics.checkNotNullParameter(arrayList, "eliminatePath");
                Intrinsics.checkNotNullParameter(sqj, "segmentResult");
                long currentTimeMillis = System.currentTimeMillis();
                if (bi8.f2380a) {
                    z = ((Boolean) ci8.a1.getValue()).booleanValue();
                } else {
                    z = false;
                }
                if (z) {
                    int width = sqj.f10041a.getWidth();
                    Bitmap bitmap3 = sqj.f10041a;
                    int height = bitmap3.getHeight();
                    int i6 = width + 200;
                    Bitmap f5 = w42.f(i6, height, Bitmap.Config.ARGB_8888);
                    if (f5 == null) {
                        f5 = Bitmap.createBitmap(i6, height, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(f5, "createBitmap(...)");
                    }
                    Canvas canvas = new Canvas(f5);
                    canvas.drawBitmap(bitmap2, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), new Rect(0, 0, width, height), (Paint) null);
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(-1);
                    canvas.drawRect(new Rect(width, 0, f5.getWidth(), f5.getHeight()), paint);
                    byte[] bArr = sqj.b;
                    if (bArr.length != width * height) {
                        StringBuilder sb = new StringBuilder("exportLogAndDebugBitmap error, maskArray.size:");
                        u61.b(sb, bArr.length, ", bitmap.width:", width, ", bitmap.height:");
                        gf2.a(sb, height, "AIEliminateDebug", null);
                        function0 = null;
                        j = currentTimeMillis;
                    } else {
                        zqj zqj = sqj.c;
                        Integer[] numArr3 = new Integer[zqj.f13104a.size()];
                        paint.setStyle(Paint.Style.STROKE);
                        paint.setStrokeWidth(2.0f);
                        int length = bArr.length;
                        int i7 = 0;
                        int i8 = 0;
                        while (i7 < length) {
                            byte b = bArr[i7];
                            int i9 = i8 + 1;
                            Integer num = numArr3[b];
                            if (num != null) {
                                intValue = num.intValue();
                                arrayList2 = arrayList;
                                j2 = currentTimeMillis;
                                bitmap = f5;
                                i5 = length;
                            } else {
                                i5 = length;
                                while (true) {
                                    Random random = new Random();
                                    j2 = currentTimeMillis;
                                    bitmap = f5;
                                    arrayList2 = arrayList;
                                    argb = Color.argb(fo7.j("debug.ai.eliminate.debug.alpha", 100), random.nextInt(256), random.nextInt(256), random.nextInt(256));
                                    if (!ArraysKt.contains(numArr3, Integer.valueOf(argb))) {
                                        break;
                                    }
                                    currentTimeMillis = j2;
                                    f5 = bitmap;
                                    arrayList = arrayList2;
                                }
                                numArr3[b] = Integer.valueOf(argb);
                                intValue = Integer.valueOf(argb).intValue();
                            }
                            paint.setColor(intValue);
                            canvas.drawPoint((float) (i8 % width), (float) (i8 / width), paint);
                            i7++;
                            currentTimeMillis = j2;
                            i8 = i9;
                            length = i5;
                            f5 = bitmap;
                            arrayList = arrayList2;
                        }
                        j = currentTimeMillis;
                        int width2 = bitmap3.getWidth();
                        LinkedHashMap a2 = z9.a(width2, bitmap3.getHeight(), bArr);
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = zqj.f13104a.iterator();
                        int i10 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            yqj yqj = (yqj) next;
                            float f6 = 10.0f + ((float) width2);
                            float f7 = ((float) i11) * 16.0f;
                            List emptyList = CollectionsKt.emptyList();
                            int i12 = yqj.f12674a;
                            int i13 = yqj.b;
                            if (i12 > 0) {
                                Integer num2 = numArr3[i13];
                                if (num2 != null) {
                                    int intValue2 = num2.intValue();
                                    i2 = i11;
                                    List list = (List) a2.get(Integer.valueOf(i13));
                                    if (list == null) {
                                        bm9.a("drawLineAndMsg, colorBlock info error, index:", i10, "AIEliminateDebug", null);
                                    } else {
                                        linkedHashMap = a2;
                                        float f8 = f7;
                                        Iterator it2 = CollectionsKt.sortedWith(list, new ca()).iterator();
                                        int i14 = 0;
                                        while (it2.hasNext()) {
                                            Object next2 = it2.next();
                                            int i15 = i14 + 1;
                                            if (i14 < 0) {
                                                CollectionsKt.throwIndexOverflow();
                                            }
                                            z9.a aVar = (z9.a) next2;
                                            if (i14 < 3) {
                                                paint.setColor(intValue2);
                                                paint.setStrokeWidth(2.0f);
                                                f4 = f8;
                                                f3 = f6;
                                                numArr2 = numArr3;
                                                canvas.drawLine((float) aVar.c, (float) aVar.d, f3, f8, paint);
                                            } else {
                                                numArr2 = numArr3;
                                                f4 = f8;
                                                f3 = f6;
                                            }
                                            i14 = i15;
                                            it2 = it2;
                                            f8 = f4;
                                            f6 = f3;
                                            numArr3 = numArr2;
                                        }
                                        f = f6;
                                        numArr = numArr3;
                                        f2 = f8;
                                        i3 = 1;
                                        if (list.size() > 1) {
                                            i4 = -499419;
                                        } else {
                                            i4 = ViewCompat.MEASURED_STATE_MASK;
                                        }
                                        paint.setColor(i4);
                                        emptyList = list;
                                    }
                                } else {
                                    bm9.a("drawLineAndMsg color info error, index:", i10, "AIEliminateDebug", null);
                                }
                                function0 = null;
                                break;
                            }
                            linkedHashMap = a2;
                            i2 = i11;
                            f2 = f7;
                            f = f6;
                            numArr = numArr3;
                            i3 = 1;
                            paint.setColor(-65536);
                            paint.setStrokeWidth(1.0f);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(i10);
                            sb3.append(Soundex.SILENT_MARKER);
                            sb3.append(i13);
                            sb3.append(Soundex.SILENT_MARKER);
                            if (i13 != 0) {
                                i3 = 0;
                            }
                            sb3.append(i3);
                            sb3.append(Soundex.SILENT_MARKER);
                            sb3.append(yqj.a() ? 1 : 0);
                            sb3.append(Soundex.SILENT_MARKER);
                            sb3.append(yqj.f12674a);
                            sb3.append(Soundex.SILENT_MARKER);
                            sb3.append(emptyList.size());
                            sb3.append(Soundex.SILENT_MARKER);
                            sb3.append(yqj.c);
                            String sb4 = sb3.toString();
                            canvas.drawText(sb4, f, f2, paint);
                            sb2.append(sb4);
                            sb2.append("  ");
                            it = it;
                            width2 = width2;
                            i10 = i2;
                            a2 = linkedHashMap;
                            numArr3 = numArr;
                        }
                        function0 = new ba(sb2);
                        paint.setColor(-65536);
                        canvas.drawPath(k17.b(width, height, arrayList), paint);
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        l52.a(f5, null, k52.c(context, new tt7(z9.f12892a), "eli_" + System.currentTimeMillis(), Bitmap.CompressFormat.PNG), Bitmap.CompressFormat.PNG, 100);
                        w42.g(f5);
                    }
                } else {
                    j = currentTimeMillis;
                    List<yqj> list2 = sqj.c.f13104a;
                    Bitmap bitmap4 = sqj.f10041a;
                    LinkedHashMap a3 = z9.a(bitmap4.getWidth(), bitmap4.getHeight(), sqj.b);
                    StringBuilder sb5 = new StringBuilder();
                    int i16 = 0;
                    for (Object obj2 : list2) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        yqj yqj2 = (yqj) obj2;
                        List emptyList2 = CollectionsKt.emptyList();
                        int i18 = yqj2.f12674a;
                        int i19 = yqj2.b;
                        if (i18 <= 0 || (emptyList2 = (List) a3.get(Integer.valueOf(i19))) != null) {
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(i16);
                            sb6.append(Soundex.SILENT_MARKER);
                            sb6.append(i19);
                            sb6.append(Soundex.SILENT_MARKER);
                            if (i19 == 0) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            sb6.append(i);
                            sb6.append(Soundex.SILENT_MARKER);
                            sb6.append(yqj2.a() ? 1 : 0);
                            sb6.append(Soundex.SILENT_MARKER);
                            sb6.append(yqj2.f12674a);
                            sb6.append(Soundex.SILENT_MARKER);
                            sb6.append(emptyList2.size());
                            sb6.append(Soundex.SILENT_MARKER);
                            sb6.append(yqj2.c);
                            sb5.append(sb6.toString());
                            sb5.append("  ");
                        } else {
                            bm9.a("exportLog, colorBlock info error, index:", i16, "AIEliminateDebug", null);
                        }
                        i16 = i17;
                    }
                    function0 = new da(sb5);
                }
                kg8.i("AIEliminateDebug", new aa(function0, j), 2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ib) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
