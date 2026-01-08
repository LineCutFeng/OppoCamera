package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.sla;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CommonSelectionSaveStrategyImpl.kt */
@SourceDebugExtension({"SMAP\nCommonSelectionSaveStrategyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSelectionSaveStrategyImpl.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/strategy/CommonSelectionSaveStrategyImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n766#2:188\n857#2,2:189\n*S KotlinDebug\n*F\n+ 1 CommonSelectionSaveStrategyImpl.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/strategy/CommonSelectionSaveStrategyImpl\n*L\n120#1:188\n120#1:189,2\n*E\n"})
/* loaded from: classes8.dex */
public class om4 implements mtj {

    /* compiled from: CommonSelectionSaveStrategyImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dealSave not call save because selectedItems is empty";
        }
    }

    /* compiled from: CommonSelectionSaveStrategyImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<fue, Boolean> {
        final /* synthetic */ sue $selectionModel;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(sue sue) {
            super(1);
            this.$selectionModel = sue;
        }

        public final Boolean invoke(fue fue) {
            Intrinsics.checkNotNullParameter(fue, "path");
            return Boolean.valueOf(!this.$selectionModel.B(fue));
        }
    }

    public static Bundle e(SelectInputData selectInputData, String str, List list) {
        if (list.isEmpty()) {
            return BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, 0));
        }
        Bundle a2 = uic.a(FontsContractCompat.Columns.RESULT_CODE, -1);
        if (selectInputData.getSelectMulti()) {
            List<fue> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (fue fue : list2) {
                arrayList.add(fue.toString());
            }
            a2.putStringArray("result_data_list", (String[]) arrayList.toArray(new String[0]));
        } else {
            a2.putString("result_data", str);
        }
        return a2;
    }

    @Override // com.oplus.aiunit.vision.mtj
    public void b(Activity activity, Lifecycle lifecycle, Bundle bundle, Resources resources, SelectInputData selectInputData, sue sue, Function0<Unit> function0, Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(resources, "resource");
        Intrinsics.checkNotNullParameter(selectInputData, "selectInputData");
        Intrinsics.checkNotNullParameter(sue, "selectionModel");
        Intrinsics.checkNotNullParameter(function0, "returnSave");
        Intrinsics.checkNotNullParameter(function1, "callBackBundle");
        Set<fue> p = sue.p(false);
        if (!p.isEmpty()) {
            b bVar = new b(sue);
            String fue = ((fue) CollectionsKt.last(p)).toString();
            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
            d(activity, lifecycle, resources, selectInputData, sla.a.b(sue, 0, false, 3), CollectionsKt.toList(p), bVar, fue, function0, function1);
            return;
        }
        kg8.c("CommonSelectionSaveStrategyImpl", 3, a.INSTANCE);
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
        if (!list.isEmpty()) {
            String fue = ((fue) CollectionsKt.last((List<? extends Object>) list)).toString();
            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
            d(activity, lifecycle, resources, selectInputData, list.size(), list, null, fue, function0, function1);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00bb, code lost:
        if (r1.equals("from_album_in_google_cloud") == false) goto L_0x011b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c4, code lost:
        if (r1.equals("from_shared_album") == false) goto L_0x011b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00cd, code lost:
        if (r1.equals("from_picture_editor") != false) goto L_0x00d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d6, code lost:
        if (r1.equals("from_manual_create_memory") == false) goto L_0x011b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00dd, code lost:
        if (r7.isEmpty() == false) goto L_0x00e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00df, code lost:
        r21.invoke(e(r15, r19, r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00e7, code lost:
        r1 = new com.oplus.aiunit.vision.yv7(r12, r7, new com.oplus.aiunit.vision.pm4(r21, r11, r15, r19, r7), com.oplus.gallery.business_lib.fileprocessor.FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MULTI_SELECT);
        r1.a();
        r1 = r1.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0103, code lost:
        if (r1 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0105, code lost:
        com.oplus.aiunit.vision.wv7.c(r1);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, "lifecycle");
        com.oplus.aiunit.vision.fw4.d(new com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(r13, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(android.app.Activity r12, androidx.lifecycle.Lifecycle r13, android.content.res.Resources r14, com.oplus.gallery.business_lib.selectionpage.SelectInputData r15, int r16, java.util.List r17, com.oplus.aiunit.vision.om4.b r18, java.lang.String r19, kotlin.jvm.functions.Function0 r20, kotlin.jvm.functions.Function1 r21) {
        /*
        // Method dump skipped, instructions count: 310
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.om4.d(android.app.Activity, androidx.lifecycle.Lifecycle, android.content.res.Resources, com.oplus.gallery.business_lib.selectionpage.SelectInputData, int, java.util.List, com.oplus.aiunit.vision.om4$b, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):void");
    }
}
