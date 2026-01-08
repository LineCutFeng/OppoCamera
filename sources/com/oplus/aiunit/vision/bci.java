package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewStub;
import androidx.annotation.LayoutRes;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiData;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiDataWithServiceId;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: QuestionnaireCardLazyLoader.kt */
/* loaded from: classes10.dex */
public class bci {

    /* renamed from: a  reason: collision with root package name */
    public final ViewStub f2309a;
    public final int b;
    public FloatingTipsView c;
    public boolean d;
    public final Lazy<View> e = LazyKt.lazy(new a(this));

    /* compiled from: QuestionnaireCardLazyLoader.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<View> {
        final /* synthetic */ bci this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bci bci) {
            super(0);
            this.this$0 = bci;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            if (this.this$0.f2309a.getLayoutResource() == 0) {
                bci bci = this.this$0;
                bci.f2309a.setLayoutResource(bci.b);
            }
            View inflate = this.this$0.f2309a.inflate();
            inflate.setVisibility(4);
            return inflate;
        }
    }

    public bci(ViewStub viewStub, @LayoutRes int i) {
        Intrinsics.checkNotNullParameter(viewStub, "stub");
        this.f2309a = viewStub;
        this.b = i;
    }

    public final void a() {
        Lazy<View> lazy = this.e;
        if (lazy.isInitialized()) {
            lazy.getValue().setVisibility(8);
        }
    }

    public void b() {
        this.c = (FloatingTipsView) this.e.getValue().findViewById(R$id.timeline_questionnaire);
    }

    public final void c() {
        Lazy<View> lazy = this.e;
        if (lazy.isInitialized() && lazy.getValue().getVisibility() != 0 && this.d) {
            lazy.getValue().setVisibility(0);
        }
    }

    public final void d(Activity activity, LifecycleOwner lifecycleOwner, QuestionnaireUiDataWithServiceId questionnaireUiDataWithServiceId) {
        boolean z;
        boolean z2;
        Context context;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(questionnaireUiDataWithServiceId, "questionnaireUiData");
        lzb.d("QuestionnaireCardLazyLoader", "updateCardLayoutByUiData");
        QuestionnaireUiData questionnaireUiData = questionnaireUiDataWithServiceId.getQuestionnaireUiData();
        String str = questionnaireUiData.getDesc().get(t28.d(Locale.getDefault()));
        boolean z3 = true;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            FloatingTipsView floatingTipsView = this.c;
            if (floatingTipsView != null) {
                floatingTipsView.setTipsText(questionnaireUiData.getDesc().get("zh-CN"));
            }
        } else {
            FloatingTipsView floatingTipsView2 = this.c;
            if (floatingTipsView2 != null) {
                floatingTipsView2.setTipsText(questionnaireUiData.getDesc().get(t28.d(Locale.getDefault())));
            }
        }
        FloatingTipsView floatingTipsView3 = this.c;
        if (!(floatingTipsView3 == null || (context = this.e.getValue().getContext()) == null)) {
            Intrinsics.checkNotNull(context);
            qui<Drawable> k = com.bumptech.glide.a.b(context).b(context).k(questionnaireUiData.getPicUrl());
            k.E(new cci(floatingTipsView3, this), null, k, nd7.f7559a);
        }
        String str2 = questionnaireUiData.getAttributes().getJumpText().get(t28.d(Locale.getDefault()));
        if (str2 == null || str2.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            FloatingTipsView floatingTipsView4 = this.c;
            if (floatingTipsView4 != null) {
                floatingTipsView4.setPositiveButton(questionnaireUiData.getAttributes().getJumpText().get("zh-CN"));
            }
        } else {
            FloatingTipsView floatingTipsView5 = this.c;
            if (floatingTipsView5 != null) {
                floatingTipsView5.setPositiveButton(questionnaireUiData.getAttributes().getJumpText().get(t28.d(Locale.getDefault())));
            }
        }
        FloatingTipsView floatingTipsView6 = this.c;
        if (floatingTipsView6 != null) {
            floatingTipsView6.setPositiveButtonListener(new zbi(0, activity, questionnaireUiData, questionnaireUiDataWithServiceId));
        }
        String str3 = questionnaireUiData.getAttributes().getCloseBtnText().get(t28.d(Locale.getDefault()));
        if (!(str3 == null || str3.length() == 0)) {
            z3 = false;
        }
        if (z3) {
            FloatingTipsView floatingTipsView7 = this.c;
            if (floatingTipsView7 != null) {
                floatingTipsView7.setNegativeButton(questionnaireUiData.getAttributes().getCloseBtnText().get("zh-CN"));
            }
        } else {
            FloatingTipsView floatingTipsView8 = this.c;
            if (floatingTipsView8 != null) {
                floatingTipsView8.setNegativeButton(questionnaireUiData.getAttributes().getCloseBtnText().get(t28.d(Locale.getDefault())));
            }
        }
        FloatingTipsView floatingTipsView9 = this.c;
        if (floatingTipsView9 != null) {
            floatingTipsView9.setNegativeButtonListener(new View.OnClickListener(activity, questionnaireUiDataWithServiceId, this) { // from class: com.oplus.aiunit.vision.aci
                public final /* synthetic */ Activity b;
                public final /* synthetic */ QuestionnaireUiDataWithServiceId c;
                public final /* synthetic */ bci d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LifecycleOwner lifecycleOwner2 = LifecycleOwner.this;
                    Intrinsics.checkNotNullParameter(lifecycleOwner2, "$lifecycleOwner");
                    Activity activity2 = this.b;
                    Intrinsics.checkNotNullParameter(activity2, "$activity");
                    QuestionnaireUiDataWithServiceId questionnaireUiDataWithServiceId2 = this.c;
                    Intrinsics.checkNotNullParameter(questionnaireUiDataWithServiceId2, "$questionnaireUiData");
                    bci bci = this.d;
                    Intrinsics.checkNotNullParameter(bci, "this$0");
                    lzb.d("QuestionnaireCardLazyLoader", "updateCardLayoutByUiData -> click ignore");
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2), Dispatchers.getIO(), null, new dci(activity2, questionnaireUiDataWithServiceId2, bci, null), 2, null);
                }
            });
        }
        c();
    }
}
