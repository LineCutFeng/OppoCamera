package com.oplus.gallery.photoeditor.editingvvm.eliminate.view;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.d17;
import com.oplus.aiunit.vision.e17;
import com.oplus.aiunit.vision.f17;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.lh2;
import com.oplus.aiunit.vision.vzl;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$raw;
import com.oplus.gallery.photoeditor.R$string;
import com.support.appcompat.R$style;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EliminateIntroductionBuilder.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateIntroductionBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEliminateIntroductionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateIntroductionBuilder.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateIntroductionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n1#2:223\n*E\n"})
/* loaded from: classes10.dex */
public final class EliminateIntroductionBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int i = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f14811a;
    public View b;
    public AlertDialog c;
    public COUIViewPager2 d;
    public COUIPageIndicator e;
    public ArrayList f;
    public boolean g;
    public final Lazy h;

    /* compiled from: EliminateIntroductionBuilder.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_support_passers_eliminate", false, 6));
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EliminateIntroductionBuilder(Context context) {
        this(context, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Context context = this.f14811a;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        setView(this.b);
        setBlurBackgroundDrawable(false);
        AlertDialog show = super.show();
        this.c = show;
        if (show != null) {
            show.setCanceledOnTouchOutside(false);
        }
        AlertDialog alertDialog = this.c;
        if (alertDialog != null) {
            lh2.f(alertDialog);
        }
        return this.c;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EliminateIntroductionBuilder(Context context, int i2, int i3) {
        super(context, i2, i3);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14811a = context;
        Lazy lazy = LazyKt.lazy(a.INSTANCE);
        this.h = lazy;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new f17(R$string.picture3d_editor_text_eliminate_ai_circle_selection, R$string.picture3d_editor_text_eliminate_introduction_circle_selection_desc_new, R$raw.ai_circle_selection, R$drawable.ai_circle_selection_icon, true));
        arrayList.add(new f17(R$string.picture3d_editor_text_eliminate_smear, R$string.picture3d_editor_text_eliminate_introduction_smear_desc_new, R$raw.manual_smear, R$drawable.manual_smear_icon, false));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            arrayList.add(new f17(R$string.picture3d_editor_text_eliminate_passers, R$string.picture3d_editor_text_eliminate_introduction_passers_desc_new, R$raw.passers_eliminate, R$drawable.passers_eliminate_icon, false));
        }
        this.f = arrayList;
        View inflate = LayoutInflater.from(context).inflate(R$layout.picture3d_editor_eliminate_introduction, (ViewGroup) null);
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) inflate.findViewById(R$id.guide_viewpager);
        this.d = cOUIViewPager2;
        ArrayList arrayList2 = this.f;
        if (!(arrayList2 == null || cOUIViewPager2 == null)) {
            cOUIViewPager2.setAdapter(new EliminateIntroductionPagerAdapter(arrayList2));
        }
        COUIPageIndicator cOUIPageIndicator = (COUIPageIndicator) inflate.findViewById(R$id.page_indicator_dot);
        ArrayList arrayList3 = this.f;
        cOUIPageIndicator.setDotsCount(arrayList3 != null ? arrayList3.size() : 0);
        Intrinsics.checkNotNull(cOUIPageIndicator);
        COUIViewPager2 cOUIViewPager22 = this.d;
        if (cOUIViewPager22 != null) {
            cOUIViewPager22.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback(this) { // from class: com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateIntroductionBuilder$setImagePagerCallback$1
                public final /* synthetic */ EliminateIntroductionBuilder b;

                {
                    this.b = r2;
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrollStateChanged(int i4) {
                    boolean z;
                    if (i4 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.b.g = z;
                    COUIPageIndicator.this.onPageScrollStateChanged(i4);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrolled(int i4, float f, int i5) {
                    COUIPageIndicator.this.onPageScrolled(i4, f, i5);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i4) {
                    COUIViewPager2 cOUIViewPager23;
                    RecyclerView.Adapter adapter;
                    boolean z;
                    COUIPageIndicator.this.onPageSelected(i4);
                    EliminateIntroductionBuilder eliminateIntroductionBuilder = this.b;
                    ArrayList arrayList4 = eliminateIntroductionBuilder.f;
                    if (arrayList4 != null) {
                        Iterator it = arrayList4.iterator();
                        int i5 = 0;
                        while (it.hasNext()) {
                            int i6 = i5 + 1;
                            f17 f17 = (f17) it.next();
                            if (i5 == i4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            f17.e = z;
                            i5 = i6;
                        }
                        if (!eliminateIntroductionBuilder.g && (cOUIViewPager23 = eliminateIntroductionBuilder.d) != null && (adapter = cOUIViewPager23.getAdapter()) != null) {
                            adapter.notifyDataSetChanged();
                        }
                    }
                }
            });
        }
        this.e = cOUIPageIndicator;
        COUIButton cOUIButton = (COUIButton) inflate.findViewById(R$id.btn_introduction_ok);
        if (cOUIButton != null) {
            Intrinsics.checkNotNull(cOUIButton);
            Context context2 = cOUIButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            cOUIButton.setDrawableColor(vzl.b(context2));
            cOUIButton.setTextColor(cOUIButton.getContext().getResources().getColor(R$color.photo_editor_text_color_black, null));
            cOUIButton.setOnClickListener(new d17(this, 0));
        }
        this.b = inflate;
        boolean e = bq4.e("first_using_ai_eliminate_introduction", true, 4);
        boolean e2 = bq4.e("first_using_passerby_eliminate_introduction", true, 4);
        if (e2 && ((Boolean) lazy.getValue()).booleanValue() && !e) {
            COUIViewPager2 cOUIViewPager23 = this.d;
            if (cOUIViewPager23 != null) {
                cOUIViewPager23.setCurrentItem(2, false);
            }
            COUIPageIndicator cOUIPageIndicator2 = this.e;
            if (cOUIPageIndicator2 != null) {
                cOUIPageIndicator2.onPageSelected(2);
            }
        }
        fw4.g(null, new e17(this, e, e2), 3);
    }
}
