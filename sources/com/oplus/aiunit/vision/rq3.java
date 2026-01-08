package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.preference.COUIRecommendedPreference;
import com.coui.appcompat.textview.COUITextView;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.q6d;
import com.oplus.gallery.business_lib.cloudsync.FaqItem;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.e;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncAdapter;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncLayoutManager;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.IntelliFuncGuideDialogBuilder;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.IntelliFuncGuidePagerAdapter;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim.NormalFuncItemAnimator;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import java.io.Serializable;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class rq3 implements COUIRecommendedPreference.OnRecommendedClickListener, AsyncLayoutInflater.OnInflateFinishedListener, q6d.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f9573a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rq3(Object obj, Serializable serializable) {
        this.f9573a = obj;
        this.b = serializable;
    }

    @Override // com.oplus.aiunit.vision.q6d.f
    public final void a(SensitiveRegion sensitiveRegion, SensitiveRegion sensitiveRegion2) {
        Set set = (Set) this.f9573a;
        Set set2 = (Set) this.b;
        if (sensitiveRegion != null) {
            set.add(sensitiveRegion);
        } else if (sensitiveRegion2 != null) {
            set2.add(sensitiveRegion2);
        }
    }

    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        IntelliFuncGuideDialogBuilder intelliFuncGuideDialogBuilder = (IntelliFuncGuideDialogBuilder) this.f9573a;
        Function0 function0 = (Function0) this.b;
        int i2 = IntelliFuncGuideDialogBuilder.j;
        Intrinsics.checkNotNullParameter(intelliFuncGuideDialogBuilder, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$onInflateFinished");
        Intrinsics.checkNotNullParameter(view, "inflatedView");
        intelliFuncGuideDialogBuilder.b = view;
        ((COUIButton) view.findViewById(R$id.btn_intelligent_editing_recommendation_open)).setOnClickListener(new s84(intelliFuncGuideDialogBuilder, 1));
        ((COUITextView) view.findViewById(R$id.btn_intelligent_editing_recommendation_know)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.z4b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = IntelliFuncGuideDialogBuilder.j;
                IntelliFuncGuideDialogBuilder intelliFuncGuideDialogBuilder2 = IntelliFuncGuideDialogBuilder.this;
                Intrinsics.checkNotNullParameter(intelliFuncGuideDialogBuilder2, "this$0");
                if (!e8k.g()) {
                    intelliFuncGuideDialogBuilder2.b();
                    intelliFuncGuideDialogBuilder2.a();
                }
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.vs_intelli_func);
        recyclerView.setHasFixedSize(true);
        recyclerView.setClipToPadding(false);
        recyclerView.setLayoutManager(new FuncLayoutManager());
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setItemAnimator(new NormalFuncItemAnimator(recyclerView));
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FuncAdapter funcAdapter = new FuncAdapter(context, true);
        intelliFuncGuideDialogBuilder.e = funcAdapter;
        funcAdapter.z(intelliFuncGuideDialogBuilder.c(0), true);
        recyclerView.setAdapter(funcAdapter);
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) view.findViewById(R$id.viewpager2);
        cOUIViewPager2.setInterpolator(new COUIMoveEaseInterpolator());
        cOUIViewPager2.setDuration(500);
        cOUIViewPager2.setAdapter(new IntelliFuncGuidePagerAdapter(intelliFuncGuideDialogBuilder.d));
        cOUIViewPager2.setUserInputEnabled(false);
        cOUIViewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.oplus.gallery.photo_page.ui.section.intelliRecommend.IntelliFuncGuideDialogBuilder$createViewAsync$1$4$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i3) {
                super.onPageSelected(i3);
                IntelliFuncGuideDialogBuilder intelliFuncGuideDialogBuilder2 = IntelliFuncGuideDialogBuilder.this;
                int size = i3 % intelliFuncGuideDialogBuilder2.d.size();
                FuncAdapter funcAdapter2 = intelliFuncGuideDialogBuilder2.e;
                if (funcAdapter2 != null) {
                    funcAdapter2.z(intelliFuncGuideDialogBuilder2.c(size), true);
                }
            }
        });
        intelliFuncGuideDialogBuilder.f = cOUIViewPager2;
        intelliFuncGuideDialogBuilder.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.a5b
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i3, KeyEvent keyEvent) {
                int i4 = IntelliFuncGuideDialogBuilder.j;
                IntelliFuncGuideDialogBuilder intelliFuncGuideDialogBuilder2 = IntelliFuncGuideDialogBuilder.this;
                Intrinsics.checkNotNullParameter(intelliFuncGuideDialogBuilder2, "this$0");
                if (i3 != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                intelliFuncGuideDialogBuilder2.b();
                intelliFuncGuideDialogBuilder2.a();
                return false;
            }
        });
        intelliFuncGuideDialogBuilder.h.post(intelliFuncGuideDialogBuilder.i);
        function0.invoke();
    }

    @Override // com.coui.appcompat.preference.COUIRecommendedPreference.OnRecommendedClickListener
    public final void onRecommendedClick(View view) {
        e.a.invokeSuspend$lambda$3$lambda$2((CloudSettingsActivity.CloudSettingFragment) this.f9573a, (FaqItem) this.b, view);
    }
}
