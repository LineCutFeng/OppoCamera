package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GifSynthesisSelectionSaveStrategyImpl.kt */
@SourceDebugExtension({"SMAP\nGifSynthesisSelectionSaveStrategyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisSelectionSaveStrategyImpl.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/strategy/GifSynthesisSelectionSaveStrategyImpl$downloadOrigAndDoAction$downloadFinishListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,124:1\n1549#2:125\n1620#2,3:126\n37#3,2:129\n*S KotlinDebug\n*F\n+ 1 GifSynthesisSelectionSaveStrategyImpl.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/strategy/GifSynthesisSelectionSaveStrategyImpl$downloadOrigAndDoAction$downloadFinishListener$1\n*L\n97#1:125\n97#1:126,3\n97#1:129,2\n*E\n"})
/* loaded from: classes8.dex */
public final class p49 implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1<Bundle, Unit> f8336a;
    public final /* synthetic */ List<fue> b;

    public p49(ArrayList arrayList, Function1 function1) {
        this.f8336a = function1;
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        if (z) {
            Bundle a2 = uic.a(FontsContractCompat.Columns.RESULT_CODE, -1);
            List<fue> list = this.b;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (fue fue : list) {
                arrayList.add(fue.toString());
            }
            a2.putStringArray("result_data_list", (String[]) arrayList.toArray(new String[0]));
            this.f8336a.invoke(a2);
        }
    }
}
