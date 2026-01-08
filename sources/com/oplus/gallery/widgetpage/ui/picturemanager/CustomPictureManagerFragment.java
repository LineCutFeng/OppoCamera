package com.oplus.gallery.widgetpage.ui.picturemanager;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.c2o;
import com.oplus.aiunit.vision.k15;
import com.oplus.aiunit.vision.l15;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.urk;
import com.oplus.aiunit.vision.x2o;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.zr2;
import com.oplus.aiunit.vision.zt4;
import com.oplus.cardwidget.util.CardDataTranslaterKt;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.ui.R$menu;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.gallery.widgetpage.R$dimen;
import com.oplus.gallery.widgetpage.R$drawable;
import com.oplus.gallery.widgetpage.R$id;
import com.oplus.gallery.widgetpage.R$layout;
import com.oplus.gallery.widgetpage.R$string;
import com.oplus.gallery.widgetpage.ui.picturemanager.CustomPictureManagerFragment;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CustomPictureManagerFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/widgetpage/ui/picturemanager/CustomPictureManagerFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "<init>", "()V", "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCustomPictureManagerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomPictureManagerFragment.kt\ncom/oplus/gallery/widgetpage/ui/picturemanager/CustomPictureManagerFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,272:1\n315#2:273\n329#2,4:274\n316#2:278\n11065#3:279\n11400#3,3:280\n*S KotlinDebug\n*F\n+ 1 CustomPictureManagerFragment.kt\ncom/oplus/gallery/widgetpage/ui/picturemanager/CustomPictureManagerFragment\n*L\n143#1:273\n143#1:274,4\n143#1:278\n227#1:279\n227#1:280,3\n*E\n"})
/* loaded from: classes11.dex */
public final class CustomPictureManagerFragment extends BaseFragment {
    public static final /* synthetic */ int P = 0;
    public PanelFragment C;
    public String D = "";
    public CustomPictureManagerViewModel E;
    public int F;
    public View G;
    public TextView H;
    public int O;

    /* compiled from: CustomPictureManagerFragment.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<k15, Unit> {
        final /* synthetic */ CustomPictureManagerFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CustomPictureManagerFragment customPictureManagerFragment) {
            super(1);
            this.this$0 = customPictureManagerFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(k15 k15) {
            invoke(k15);
            return Unit.INSTANCE;
        }

        public final void invoke(k15 k15) {
            CustomPictureManagerFragment customPictureManagerFragment = this.this$0;
            Intrinsics.checkNotNull(k15);
            int i = CustomPictureManagerFragment.P;
            customPictureManagerFragment.getClass();
            customPictureManagerFragment.F = k15.f6120a;
            customPictureManagerFragment.O = k15.c;
            TextView textView = customPictureManagerFragment.H;
            if (textView != null) {
                Resources resources = customPictureManagerFragment.getResources();
                int i2 = R$plurals.common_item_count;
                int i3 = customPictureManagerFragment.O;
                textView.setText(resources.getQuantityString(i2, i3, Integer.valueOf(i3)));
            }
        }
    }

    /* compiled from: CustomPictureManagerFragment.kt */
    /* loaded from: classes11.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15928a;

        public b(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f15928a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15928a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15928a;
        }

        public final int hashCode() {
            return this.f15928a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15928a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        int i;
        MutableLiveData mutableLiveData;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        PanelFragment panelFragment = this.C;
        boolean z = false;
        if (panelFragment != null) {
            panelFragment.setDragViewVisibility(8);
            panelFragment.setIsShowInMaxHeight(false);
        }
        COUIToolbar cOUIToolbar = (COUIToolbar) view.findViewById(R$id.toolbar);
        if (cOUIToolbar != null) {
            Context context = cOUIToolbar.getContext();
            if (context != null) {
                str = context.getString(R$string.widget_edit_custom_pictures);
            } else {
                str = null;
            }
            cOUIToolbar.setTitle(str);
            cOUIToolbar.setIsTitleCenterStyle(true);
            cOUIToolbar.inflateMenu(R$menu.common_menu_cancel_save);
            cOUIToolbar.getMenu().findItem(com.oplus.gallery.business_lib.R$id.cancel).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.e15
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    int i2 = CustomPictureManagerFragment.P;
                    CustomPictureManagerFragment customPictureManagerFragment = CustomPictureManagerFragment.this;
                    Intrinsics.checkNotNullParameter(customPictureManagerFragment, "this$0");
                    Intrinsics.checkNotNullParameter(menuItem, "it");
                    PanelFragment panelFragment2 = customPictureManagerFragment.C;
                    if (panelFragment2 == null) {
                        return true;
                    }
                    panelFragment2.dismiss();
                    return true;
                }
            });
            cOUIToolbar.getMenu().findItem(com.oplus.gallery.basebiz.R$id.save).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.f15
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    int i2 = CustomPictureManagerFragment.P;
                    CustomPictureManagerFragment customPictureManagerFragment = CustomPictureManagerFragment.this;
                    Intrinsics.checkNotNullParameter(customPictureManagerFragment, "this$0");
                    Intrinsics.checkNotNullParameter(menuItem, "it");
                    PanelFragment panelFragment2 = customPictureManagerFragment.C;
                    if (panelFragment2 == null) {
                        return true;
                    }
                    panelFragment2.dismiss();
                    return true;
                }
            });
        }
        COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) view.findViewById(R$id.default_type_pic);
        zr2.e(new StringBuilder("setImageResource widgetCode:"), this.D, "WidgetModeSelectionFragment", null);
        int cardType = CardDataTranslaterKt.getCardType(this.D);
        if (cardType == c2o.f2628a) {
            i = R$drawable.widget_image_choice_2x2;
        } else if (cardType == c2o.b) {
            i = R$drawable.widget_image_choice_4x2;
        } else if (cardType == c2o.c) {
            i = R$drawable.widget_image_choice_4x4;
        } else if (cardType == c2o.d) {
            i = R$drawable.widget_image_custom_2x2;
        } else if (cardType == c2o.e) {
            i = R$drawable.widget_image_custom_4x2;
        } else if (cardType == c2o.f) {
            i = R$drawable.widget_image_custom_4x4;
        } else {
            i = R$drawable.widget_image_custom_2x2;
        }
        cOUIRoundImageView.setImageResource(i);
        ImageView imageView = (ImageView) view.findViewById(R$id.default_add_icon);
        int cardType2 = CardDataTranslaterKt.getCardType(this.D);
        if (cardType2 == c2o.c || cardType2 == c2o.f) {
            z = true;
        }
        if (z) {
            Intrinsics.checkNotNull(imageView);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                layoutParams.height = context2.getResources().getDimensionPixelOffset(R$dimen.widget_custom_default_add_icon_width_small);
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                layoutParams.width = context3.getResources().getDimensionPixelOffset(R$dimen.widget_custom_default_add_icon_height_small);
                imageView.setLayoutParams(layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        View findViewById = view.findViewById(R$id.view_custom);
        if (findViewById != null) {
            bt7.a(null, findViewById, new COUIPressFeedbackHelper(findViewById, 2));
            findViewById.setOnClickListener(new urk(this, 3));
        } else {
            findViewById = null;
        }
        this.G = findViewById;
        this.H = (TextView) view.findViewById(R$id.tv_custom_subtitle);
        CustomPictureManagerViewModel customPictureManagerViewModel = (CustomPictureManagerViewModel) new ViewModelProvider(this).get(CustomPictureManagerViewModel.class);
        this.E = customPictureManagerViewModel;
        if (!(customPictureManagerViewModel == null || (mutableLiveData = customPictureManagerViewModel.b) == null)) {
            mutableLiveData.observe(this, new b(new a(this)));
        }
        CustomPictureManagerViewModel customPictureManagerViewModel2 = this.E;
        if (customPictureManagerViewModel2 != null) {
            String str2 = this.D;
            Intrinsics.checkNotNullParameter(str2, "widgetCode");
            customPictureManagerViewModel2.c = str2;
            Bundle bundle2 = new Bundle();
            bundle2.putString("path_str", t1l.K1.e(str2).toString());
            Unit unit = Unit.INSTANCE;
            com.oplus.gallery.framework.abilities.data.model.a c = y45.c(bundle2, "/Local/WidgetAlbum");
            Intrinsics.checkNotNull(c, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.WidgetModel");
            x2o x2o = (x2o) c;
            customPictureManagerViewModel2.d = x2o;
            x2o.registerContentChangedListener(customPictureManagerViewModel2);
            Job unused = BuildersKt__Builders_commonKt.launch$default(customPictureManagerViewModel2, customPictureManagerViewModel2.getReloadTask(Dispatchers.INSTANCE), null, new l15(customPictureManagerViewModel2, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.widget_mode_selection_dialog;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Fragment parentFragment = getParentFragment();
        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.ui.panel.PanelFragment");
        this.C = (PanelFragment) parentFragment;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("widget_code");
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        this.D = str;
    }
}
