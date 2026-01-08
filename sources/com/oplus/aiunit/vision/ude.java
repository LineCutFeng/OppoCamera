package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.output.SaveType;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingExporter.kt */
/* loaded from: classes10.dex */
public final class ude extends Lambda implements Function0<String> {
    final /* synthetic */ String $extendDataStr;
    final /* synthetic */ boolean $hasExtendData;
    final /* synthetic */ boolean $isOlive;
    final /* synthetic */ boolean $isSupportParametric;
    final /* synthetic */ SaveType $saveType;
    final /* synthetic */ ArrayList<yde> $stacks;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ude(SaveType saveType, String str, boolean z, boolean z2, boolean z3, ArrayList<yde> arrayList) {
        super(0);
        this.$saveType = saveType;
        this.$extendDataStr = str;
        this.$isSupportParametric = z;
        this.$isOlive = z2;
        this.$hasExtendData = z3;
        this.$stacks = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[export] saveType = ");
        sb.append(this.$saveType);
        sb.append(", extendDataStr = ");
        sb.append(this.$extendDataStr.length());
        sb.append(", isSupportParametric = ");
        sb.append(this.$isSupportParametric);
        sb.append(", isOlive = ");
        sb.append(this.$isOlive);
        sb.append(", hasExtendData = ");
        sb.append(this.$hasExtendData);
        sb.append(", stacks.size = ");
        return z53.b(this.$stacks, sb);
    }
}
