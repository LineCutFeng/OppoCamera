package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import android.widget.ListView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.sla;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.gallery.albumsetpage.R$array;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.uikit.responsiveui.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CreateAlbumSelectionSaveStrategyImpl.kt */
@SourceDebugExtension({"SMAP\nCreateAlbumSelectionSaveStrategyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateAlbumSelectionSaveStrategyImpl.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/strategy/CreateAlbumSelectionSaveStrategyImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n766#2:213\n857#2,2:214\n*S KotlinDebug\n*F\n+ 1 CreateAlbumSelectionSaveStrategyImpl.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/strategy/CreateAlbumSelectionSaveStrategyImpl\n*L\n156#1:213\n156#1:214,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ux4 extends om4 implements c {

    /* renamed from: a  reason: collision with root package name */
    public er4 f11011a;

    public static void f(int i, int i2, SelectInputData selectInputData, ux4 ux4, Activity activity, Lifecycle lifecycle, Bundle bundle, Resources resources, sue sue, Function0 function0, Function1 function1, DialogInterface dialogInterface, int i3) {
        SelectInputData selectInputData2 = selectInputData;
        Intrinsics.checkNotNullParameter(selectInputData2, "$selectInputData");
        Intrinsics.checkNotNullParameter(ux4, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(lifecycle, "$lifecycle");
        Intrinsics.checkNotNullParameter(resources, "$resource");
        Intrinsics.checkNotNullParameter(sue, "$selectionModel");
        Intrinsics.checkNotNullParameter(function0, "$returnSave");
        Intrinsics.checkNotNullParameter(function1, "$callBackBundle");
        if (i3 == 0) {
            rkb.b("3", "new_album", i, i2, null, 48);
            if (Intrinsics.areEqual(e01.c().E0(), Boolean.TRUE)) {
                selectInputData2 = selectInputData.copy((r50 & 1) != 0 ? selectInputData.selectMode : 0, (r50 & 2) != 0 ? selectInputData.selectMulti : false, (r50 & 4) != 0 ? selectInputData.canShowChecked : false, (r50 & 8) != 0 ? selectInputData.selectType : 0, (r50 & 16) != 0 ? selectInputData.countAtLeast : 0, (r50 & 32) != 0 ? selectInputData.countAtMost : 0, (r50 & 64) != 0 ? selectInputData.countAtLeastHintResId : 0, (r50 & 128) != 0 ? selectInputData.countAtMostHintResId : 0, (r50 & 256) != 0 ? selectInputData.minVideoDurationHintResId : 0, (r50 & 512) != 0 ? selectInputData.placeHolderResId : 0, (r50 & 1024) != 0 ? selectInputData.maxSizeLimit : 0, (r50 & 2048) != 0 ? selectInputData.imageMaxSizeLimit : 0, (r50 & 4096) != 0 ? selectInputData.videoMaxSizeLimit : 0, (r50 & 8192) != 0 ? selectInputData.title : null, (r50 & 16384) != 0 ? selectInputData.selectionDataId : 0, (r50 & 32768) != 0 ? selectInputData.thumbnailType : null, (r50 & 65536) != 0 ? selectInputData.selectionModelType : null, (r50 & 131072) != 0 ? selectInputData.selectionModelBundle : null, (r50 & 262144) != 0 ? selectInputData.modelType : null, (r50 & 524288) != 0 ? selectInputData.modelBundle : null, (r50 & 1048576) != 0 ? selectInputData.fromWhere : "from_album_in_google_cloud", (r50 & 2097152) != 0 ? selectInputData.pathStr : null, (r50 & 4194304) != 0 ? selectInputData.filterLocalFile : false, (r50 & 8388608) != 0 ? selectInputData.minVideoDuration : 0, (r50 & 16777216) != 0 ? selectInputData.maxOliveDuration : 0, (r50 & CastModeFlagInfo.MODE_SINGLE_APP_CAST) != 0 ? selectInputData.isForceDarkTheme : false, (r50 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? selectInputData.finishPreviewPageWhenDestroy : false);
            }
            super.b(activity, lifecycle, bundle, resources, selectInputData2, sue, function0, function1);
        } else if (i3 == 1) {
            rkb.b("30", "new_album", i, i2, null, 48);
            ux4.getClass();
            int b = sla.a.b(sue, 0, false, 3);
            if (b < selectInputData.getCountAtLeast()) {
                StringBuilder a2 = be8.a("selectedItemCount=", b, " countAtLeast=");
                a2.append(selectInputData.getCountAtLeast());
                a2.append(" less than and return");
                kg8.K("CreateAlbumSelectionSaveStrategyImpl", a2.toString(), null);
                function0.invoke();
            } else if (b > selectInputData.getCountAtMost()) {
                StringBuilder a3 = be8.a("selectedItemCount=", b, " countAtMost=");
                a3.append(selectInputData.getCountAtMost());
                a3.append(" too many and return");
                kg8.K("CreateAlbumSelectionSaveStrategyImpl", a3.toString(), null);
                function0.invoke();
            } else {
                Set<fue> p = sue.p(false);
                ArrayList arrayList = new ArrayList();
                for (Object obj : p) {
                    if (!sue.B((fue) obj)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    function1.invoke(g(selectInputData2, arrayList));
                    return;
                }
                sx4 sx4 = new sx4(function1, ux4, selectInputData2, arrayList);
                yv7 yv7 = new yv7(activity, arrayList, sx4, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MULTI_SELECT);
                yv7.a();
                yv7.g = new qok(sx4, 1);
                mp1 b2 = yv7.b();
                if (b2 != null) {
                    wv7.c(b2);
                    Intrinsics.checkNotNullParameter(b2, "<this>");
                    Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                    fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b2));
                }
            }
        } else if (i3 == 2 && dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static Bundle g(SelectInputData selectInputData, List list) {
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
        }
        a2.putInt("result_op_type", 1);
        return a2;
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
    }

    @Override // com.oplus.aiunit.vision.om4, com.oplus.aiunit.vision.mtj
    public final void b(Activity activity, Lifecycle lifecycle, Bundle bundle, Resources resources, SelectInputData selectInputData, sue sue, Function0<Unit> function0, Function1<? super Bundle, Unit> function1) {
        boolean z;
        ListView listView;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(resources, "resource");
        Intrinsics.checkNotNullParameter(selectInputData, "selectInputData");
        Intrinsics.checkNotNullParameter(sue, "selectionModel");
        Intrinsics.checkNotNullParameter(function0, "returnSave");
        Intrinsics.checkNotNullParameter(function1, "callBackBundle");
        boolean z2 = true;
        if (activity.isFinishing() || activity.isDestroyed()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            er4 er4 = this.f11011a;
            if (er4 == null || !er4.f()) {
                z2 = false;
            }
            if (!z2) {
                Set<fue> p = sue.p(false);
                int h = z1n.h(p);
                er4.a aVar = new er4.a(activity);
                aVar.f8573a.setItems(R$array.selection_mode_choices, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(p.size() - h, h, selectInputData, this, activity, lifecycle, bundle, resources, sue, function0, function1) { // from class: com.oplus.aiunit.vision.rx4

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f9676a;
                    public final /* synthetic */ int b;
                    public final /* synthetic */ SelectInputData c;
                    public final /* synthetic */ ux4 d;
                    public final /* synthetic */ Activity e;
                    public final /* synthetic */ Lifecycle f;
                    public final /* synthetic */ Bundle g;
                    public final /* synthetic */ Resources h;
                    public final /* synthetic */ sue i;
                    public final /* synthetic */ Function0 j;
                    public final /* synthetic */ Function1 k;

                    {
                        this.f9676a = r1;
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                        this.e = r5;
                        this.f = r6;
                        this.g = r7;
                        this.h = r8;
                        this.i = r9;
                        this.j = r10;
                        this.k = r11;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        ux4.f(this.f9676a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, dialogInterface, i);
                    }
                });
                aVar.i(R$string.base_choose_to_add);
                er4 k = aVar.a();
                k.k();
                this.f11011a = k;
                AlertDialog alertDialog = k.b;
                if (alertDialog != null) {
                    listView = alertDialog.getListView();
                } else {
                    listView = null;
                }
                if (listView != null && (viewTreeObserver = listView.getViewTreeObserver()) != null) {
                    viewTreeObserver.addOnGlobalLayoutListener(new tx4(listView));
                }
            }
        }
    }
}
