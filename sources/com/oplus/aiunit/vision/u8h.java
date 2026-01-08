package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PictureEditTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.common.PictureEditTrackHelper$trackAiIDPhotoHomePageClick$1", f = "PictureEditTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class u8h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $btnName;
    final /* synthetic */ boolean $disableBg;
    final /* synthetic */ String $disableBgValue;
    final /* synthetic */ y40 $imagePack;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u8h(String str, boolean z, String str2, y40 y40, Continuation<? super u8h> continuation) {
        super(2, continuation);
        this.$btnName = str;
        this.$disableBg = z;
        this.$disableBgValue = str2;
        this.$imagePack = y40;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u8h(this.$btnName, this.$disableBg, this.$disableBgValue, this.$imagePack, continuation);
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x005b: IGET  (r2v3 int A[REMOVE]) = (r0v6 com.oplus.aiunit.vision.rug) com.oplus.aiunit.vision.rug.c int), ('*' char), (wrap: int : 0x0065: IGET  (r2v5 int A[REMOVE]) = (r0v6 com.oplus.aiunit.vision.rug) com.oplus.aiunit.vision.rug.d int)] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map<BeautyEntry, Integer> map;
        int i;
        String b;
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("idphoto_clickButtonName", this.$btnName);
            if (!this.$disableBg) {
                if (Intrinsics.areEqual(this.$btnName, "save")) {
                    kge<Integer> kge = c9h.f2690a;
                    y40 y40 = this.$imagePack;
                    if (y40 != null) {
                        rug rug = y40.d;
                        if (rug != null) {
                            linkedHashMap.put("idphoto_sizeType", c9h.d(rug.g));
                            if (rug.f) {
                                if (rug.b == 0) {
                                    str = "px";
                                } else {
                                    str = "mm";
                                }
                                linkedHashMap.put("idphoto_inputSizeType", str);
                                StringBuilder sb = new StringBuilder();
                                sb.append(rug.c);
                                sb.append('*');
                                sb.append(rug.d);
                                linkedHashMap.put("idphoto_size", sb.toString());
                                linkedHashMap.put("idphoto_docSize", String.valueOf(rug.e));
                            }
                        }
                        p6f p6f = y40.e;
                        if (!(p6f == null || (b = c9h.b(p6f.f8358a)) == null)) {
                            linkedHashMap.put("idphoto_background", b);
                        }
                        q6f q6f = y40.f;
                        if (!(q6f == null || (map = q6f.b) == null)) {
                            for (Map.Entry<BeautyEntry, Integer> entry : map.entrySet()) {
                                BeautyEntry key = entry.getKey();
                                if (key.m == BeautyEntry.BeautyState.DISABLE) {
                                    i = -1000;
                                } else {
                                    i = key.j;
                                }
                                String valueOf = String.valueOf(i);
                                switch (key.f) {
                                    case 0:
                                        linkedHashMap.put("smart_beauty", valueOf);
                                        break;
                                    case 1:
                                        linkedHashMap.put("whiten", valueOf);
                                        break;
                                    case 2:
                                        linkedHashMap.put("dermabrasion", valueOf);
                                        break;
                                    case 3:
                                        linkedHashMap.put("remove_acne", valueOf);
                                        break;
                                    case 4:
                                        linkedHashMap.put("face_lean", valueOf);
                                        break;
                                    case 5:
                                        linkedHashMap.put("big_eye", valueOf);
                                        break;
                                    case 6:
                                        linkedHashMap.put("bright_eye", valueOf);
                                        break;
                                    case 7:
                                        linkedHashMap.put("remove_dark_circle", valueOf);
                                        break;
                                    case 8:
                                        linkedHashMap.put("white_teeth", valueOf);
                                        break;
                                }
                            }
                        }
                    }
                }
            } else {
                String str2 = this.$disableBgValue;
                if (str2 != null) {
                    linkedHashMap.put("idphoto_backgroundToast", str2);
                }
            }
            kge<Integer> kge2 = c9h.f2690a;
            c9h.a("aiidphoto_home_page", linkedHashMap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((u8h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
