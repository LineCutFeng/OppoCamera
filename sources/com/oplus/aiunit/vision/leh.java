package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import com.oplus.aiunit.vision.jeh;
import com.oplus.aiunit.vision.y11;
import com.platform.usercenter.sdk.AcCheckUpgradeUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PmStickerResourcesLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerResourcesLoader$loadFromPmStickerResPackage$2", f = "PmStickerResourcesLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class leh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends jeh.a>>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public leh(Continuation<? super leh> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        leh leh = new leh(continuation);
        leh.L$0 = obj;
        return leh;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends jeh.a>> continuation) {
        return invoke(coroutineScope, (Continuation<? super List<jeh.a>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            try {
                Result.Companion companion = Result.Companion;
                ArrayList arrayList = new ArrayList();
                String str = (String) y11.f.x.getValue();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Resources resources = context.createPackageContext(str, 0).getResources();
                int identifier = resources.getIdentifier(AcCheckUpgradeUtil.TYPE_NORMAL, "array", str);
                int identifier2 = resources.getIdentifier("locked", "array", str);
                if (!(identifier == 0 || identifier2 == 0)) {
                    TypedArray obtainTypedArray = resources.obtainTypedArray(identifier);
                    Intrinsics.checkNotNullExpressionValue(obtainTypedArray, "obtainTypedArray(...)");
                    TypedArray obtainTypedArray2 = resources.obtainTypedArray(identifier2);
                    Intrinsics.checkNotNullExpressionValue(obtainTypedArray2, "obtainTypedArray(...)");
                    int length = obtainTypedArray.length();
                    if (length == obtainTypedArray2.length()) {
                        for (int i = 0; i < length; i++) {
                            arrayList.add(new jeh.a(i, obtainTypedArray.getDrawable(i), obtainTypedArray2.getDrawable(i)));
                        }
                        obtainTypedArray.recycle();
                        obtainTypedArray2.recycle();
                    }
                }
                obj2 = Result.m99constructorimpl(arrayList);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
            if (r0 != null) {
                jq.a("Error getting drawable, e: ", r0, "PmStickerResourcesLoader", null);
            }
            List emptyList = CollectionsKt.emptyList();
            if (Result.m105isFailureimpl(obj2)) {
                return emptyList;
            }
            return obj2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<jeh.a>> continuation) {
        return ((leh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
