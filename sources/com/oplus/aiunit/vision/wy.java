package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.LinkedList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionRequestObserver.kt */
@SourceDebugExtension({"SMAP\nAiCompositionRequestObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionRequestObserver.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionRequestObserver$assembleResult$3\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,224:1\n37#2,2:225\n*S KotlinDebug\n*F\n+ 1 AiCompositionRequestObserver.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionRequestObserver$assembleResult$3\n*L\n136#1:225,2\n*E\n"})
/* loaded from: classes10.dex */
public final class wy extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<Integer> $code;
    final /* synthetic */ LinkedList<zw> $cropInfoList;
    final /* synthetic */ String $msg;
    final /* synthetic */ double $rotationAngle;
    final /* synthetic */ Ref.ObjectRef<Integer> $specifyCode;
    final /* synthetic */ double $tiltXAngle;
    final /* synthetic */ double $tiltYAngle;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wy(Ref.ObjectRef<Integer> objectRef, Ref.ObjectRef<Integer> objectRef2, String str, double d, double d2, double d3, LinkedList<zw> linkedList) {
        super(0);
        this.$code = objectRef;
        this.$specifyCode = objectRef2;
        this.$msg = str;
        this.$rotationAngle = d;
        this.$tiltXAngle = d2;
        this.$tiltYAngle = d3;
        this.$cropInfoList = linkedList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("assembleResult, code:");
        sb.append(this.$code.element);
        sb.append(", specifyCode:");
        sb.append(this.$specifyCode.element);
        sb.append(", msg:");
        sb.append(this.$msg);
        sb.append(", rotationAngle:");
        sb.append(this.$rotationAngle);
        sb.append(", tiltXAngle:");
        sb.append(this.$tiltXAngle);
        sb.append(", tiltYAngle:");
        sb.append(this.$tiltYAngle);
        sb.append(", cropInfoList:");
        sb.append(this.$cropInfoList.size());
        sb.append(", ");
        String arrays = Arrays.toString(this.$cropInfoList.toArray(new zw[0]));
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        return sb.toString();
    }
}
