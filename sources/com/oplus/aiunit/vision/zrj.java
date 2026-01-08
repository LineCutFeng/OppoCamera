package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import com.oplus.aiunit.vision.bx4;
import com.oplus.aiunit.vision.zrj;
import com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumPanelDialog;
import com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumSetFragment;
import com.oplus.gallery.albumsetpage.selection.albums.viewmodel.SelectionAlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.framework.abilities.data.sortablemodel.AllSelectableAlbumSetModel;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.FilenameUtils;

/* compiled from: SelectionAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class zrj implements bx4.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SelectionAlbumSetFragment f13112a;

    /* compiled from: SelectionAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $customAlbumName;
        final /* synthetic */ String $realAlbumName;
        final /* synthetic */ SelectionAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionAlbumSetFragment selectionAlbumSetFragment, String str, String str2) {
            super(0);
            this.this$0 = selectionAlbumSetFragment;
            this.$realAlbumName = str;
            this.$customAlbumName = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Fragment parentFragment = this.this$0.getParentFragment();
            Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            SelectionAlbumPanelDialog selectionAlbumPanelDialog = parentFragment2 instanceof SelectionAlbumPanelDialog ? (SelectionAlbumPanelDialog) parentFragment2 : null;
            if (selectionAlbumPanelDialog != null) {
                String str = this.$realAlbumName;
                String str2 = this.$customAlbumName;
                Intrinsics.checkNotNullParameter(str, "realAlbumName");
                Intrinsics.checkNotNullParameter(str2, "customAlbumName");
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new xrj(str, null), 2, null);
                Bundle bundleOf = BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, -1), TuplesKt.to("result_type", 2), TuplesKt.to("result_real_album_name", str), TuplesKt.to("result_custom_album_name", str2));
                String str3 = selectionAlbumPanelDialog.v;
                String str4 = selectionAlbumPanelDialog.u;
                Intrinsics.checkNotNullParameter(str3, "cnt");
                Intrinsics.checkNotNullParameter(str4, "addType");
                Intrinsics.checkNotNullParameter(str, "selfName");
                fn0.a("2006002030", new rn0(str3, str4, str));
                selectionAlbumPanelDialog.y = true;
                FragmentKt.setFragmentResult(selectionAlbumPanelDialog, selectionAlbumPanelDialog.t, bundleOf);
            }
        }
    }

    public zrj(SelectionAlbumSetFragment selectionAlbumSetFragment) {
        this.f13112a = selectionAlbumSetFragment;
    }

    @Override // com.oplus.aiunit.vision.bx4.b
    public final void b(String str, String str2) {
        View view;
        AllSelectableAlbumSetModel allSelectableAlbumSetModel;
        Intrinsics.checkNotNullParameter(str, "realAlbumName");
        kg8.e("SelectionAlbumSetFragment", "create album successful. realAlbumName=" + str + ", customAlbumName=" + str2 + FilenameUtils.EXTENSION_SEPARATOR, null);
        if (str2 != null) {
            int i = SelectionAlbumSetFragment.Q0;
            SelectionAlbumSetFragment selectionAlbumSetFragment = this.f13112a;
            SelectionAlbumSetViewModel K4 = selectionAlbumSetFragment.K4();
            if (K4 != null) {
                Intrinsics.checkNotNullParameter(str2, "name");
                if (K4.getModel() == null) {
                    kg8.o("SelectionAlbumSetViewModel", "Call setNewAlbumName error : model is null !", null);
                } else {
                    com.oplus.gallery.framework.abilities.data.model.a<wmc> model = K4.getModel();
                    if (model instanceof AllSelectableAlbumSetModel) {
                        allSelectableAlbumSetModel = (AllSelectableAlbumSetModel) model;
                    } else {
                        allSelectableAlbumSetModel = null;
                    }
                    if (allSelectableAlbumSetModel != null) {
                        allSelectableAlbumSetModel.setNewAlbumName(str2);
                    }
                    Uri a2 = fa5.a();
                    Intrinsics.checkNotNullExpressionValue(a2, "getContentUri(...)");
                    K4.notifyUri(a2);
                }
            }
            Context context = selectionAlbumSetFragment.G0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customContext");
                context = null;
            }
            context.getContentResolver().notifyChange(jt8.b, (ContentObserver) null, 32768);
            if (!(selectionAlbumSetFragment.L0 == null || (view = selectionAlbumSetFragment.getView()) == null)) {
                view.removeCallbacks(selectionAlbumSetFragment.L0);
            }
            selectionAlbumSetFragment.L0 = new Runnable(str, str2) { // from class: com.oplus.aiunit.vision.yrj
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    SelectionAlbumSetFragment selectionAlbumSetFragment2 = SelectionAlbumSetFragment.this;
                    Intrinsics.checkNotNullParameter(selectionAlbumSetFragment2, "this$0");
                    String str3 = this.b;
                    Intrinsics.checkNotNullParameter(str3, "$realAlbumName");
                    int i3 = SelectionAlbumSetFragment.Q0;
                    SelectionAlbumSetViewModel K42 = selectionAlbumSetFragment2.K4();
                    if (K42 != null) {
                        AllSelectableAlbumSetModel allSelectableAlbumSetModel2 = null;
                        if (K42.getModel() == null) {
                            kg8.o("SelectionAlbumSetViewModel", "Call getNewAlbumIndex error : model is null !", null);
                        } else {
                            a<wmc> model2 = K42.getModel();
                            if (model2 instanceof AllSelectableAlbumSetModel) {
                                allSelectableAlbumSetModel2 = (AllSelectableAlbumSetModel) model2;
                            }
                            if (allSelectableAlbumSetModel2 != null) {
                                i2 = allSelectableAlbumSetModel2.getNewAlbumIndex();
                                selectionAlbumSetFragment2.M4(i2, new zrj.a(selectionAlbumSetFragment2, str3, this.c));
                            }
                        }
                    }
                    i2 = -1;
                    selectionAlbumSetFragment2.M4(i2, new zrj.a(selectionAlbumSetFragment2, str3, this.c));
                }
            };
            View view2 = selectionAlbumSetFragment.getView();
            if (view2 != null) {
                view2.postDelayed(selectionAlbumSetFragment.L0, 400);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bx4.b
    public final void a() {
    }
}
