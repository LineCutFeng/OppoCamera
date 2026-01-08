package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: GifSynthesisSelectionSaveStrategyImpl.kt */
@SourceDebugExtension({"SMAP\nGifSynthesisSelectionSaveStrategyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisSelectionSaveStrategyImpl.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/strategy/GifSynthesisSelectionSaveStrategyImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n766#2:125\n857#2,2:126\n1549#2:128\n1620#2,3:129\n*S KotlinDebug\n*F\n+ 1 GifSynthesisSelectionSaveStrategyImpl.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/strategy/GifSynthesisSelectionSaveStrategyImpl\n*L\n52#1:125\n52#1:126,2\n71#1:128\n71#1:129,3\n*E\n"})
/* loaded from: classes8.dex */
public final class q49 implements mtj {
    @Override // com.oplus.aiunit.vision.mtj
    public final void b(Activity activity, Lifecycle lifecycle, Bundle bundle, Resources resources, SelectInputData selectInputData, sue sue, Function0<Unit> function0, Function1<? super Bundle, Unit> function1) {
        ArrayList<String> arrayList;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(resources, "resource");
        Intrinsics.checkNotNullParameter(selectInputData, "selectInputData");
        Intrinsics.checkNotNullParameter(sue, "selectionModel");
        Intrinsics.checkNotNullParameter(function0, "returnSave");
        Intrinsics.checkNotNullParameter(function1, "callBackBundle");
        if (bundle != null) {
            arrayList = bundle.getStringArrayList("open_to_selection_panel_current_photo_list");
        } else {
            arrayList = null;
        }
        int i = 0;
        Set<fue> p = sue.p(false);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : p) {
            if (true ^ sue.B((fue) obj)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            kg8.o("GifSynthesisSelectionSaveStrategyImpl", "onOptionsItemSelected: select none, but click save !", null);
            function1.invoke(BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, 0)));
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        if (selectInputData.getSelectMulti()) {
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList4.add(((fue) it.next()).toString());
            }
            String[] strArr = (String[]) arrayList4.toArray(new String[0]);
            if (strArr != null) {
                CollectionsKt.addAll(arrayList3, strArr);
            }
        } else {
            arrayList3.add(((fue) CollectionsKt.last(sue.p(false))).toString());
        }
        if (arrayList != null) {
            i = arrayList.size();
        }
        IntRange intRange = new IntRange(1, 50 - i);
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList5.add(fue.b((String) it2.next()));
        }
        if (arrayList5.size() > intRange.getLast()) {
            kim.h(resources.getQuantityString(R$plurals.gif_synthesis_enter_error_max_support_tip, 50, 50));
            function0.invoke();
            return;
        }
        yv7 yv7 = new yv7(activity, arrayList5, new p49(arrayList5, function1), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MULTI_SELECT);
        yv7.a();
        mp1 b = yv7.b();
        if (b != null) {
            wv7.c(b);
            Intrinsics.checkNotNullParameter(b, "<this>");
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b));
        }
    }

    @Override // com.oplus.aiunit.vision.mtj
    public final void c(Activity activity, Lifecycle lifecycle, Bundle bundle, Resources resources, SelectInputData selectInputData, List<fue> list, Function0<Unit> function0, Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(resources, "resource");
        Intrinsics.checkNotNullParameter(selectInputData, "selectInputData");
        Intrinsics.checkNotNullParameter(list, "selectData");
        Intrinsics.checkNotNullParameter(function0, "returnSave");
        Intrinsics.checkNotNullParameter(function1, "callBackBundle");
    }
}
