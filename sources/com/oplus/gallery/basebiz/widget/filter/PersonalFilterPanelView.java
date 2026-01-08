package com.oplus.gallery.basebiz.widget.filter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.chip.COUIChipGroup;
import com.oplus.aiunit.vision.dk5;
import com.oplus.aiunit.vision.pz7;
import com.oplus.aiunit.vision.q31;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonalFilterPanelView.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$B\u001d\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b#\u0010%B\u0011\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b#\u0010&J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R?\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006'"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/filter/PersonalFilterPanelView;", "Landroid/widget/FrameLayout;", "", "visibility", "", "setVisibility", "", com.baidu.mapauto.auth.net.a.b, "Z", "isHiding", "()Z", "setHiding", "(Z)V", "Lcom/oplus/aiunit/vision/pz7;", "g", "Lkotlin/Lazy;", "getAnimationDriver", "()Lcom/oplus/aiunit/vision/pz7;", "animationDriver", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "isShow", "h", "Lkotlin/jvm/functions/Function1;", "getOnShowListener", "()Lkotlin/jvm/functions/Function1;", "setOnShowListener", "(Lkotlin/jvm/functions/Function1;)V", "onShowListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonalFilterPanelView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonalFilterPanelView.kt\ncom/oplus/gallery/basebiz/widget/filter/PersonalFilterPanelView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,464:1\n147#2,8:465\n260#2:473\n1855#3,2:474\n1855#3,2:476\n1855#3,2:478\n1855#3,2:480\n1855#3,2:482\n1855#3,2:485\n1855#3,2:487\n1#4:484\n13309#5,2:489\n*S KotlinDebug\n*F\n+ 1 PersonalFilterPanelView.kt\ncom/oplus/gallery/basebiz/widget/filter/PersonalFilterPanelView\n*L\n143#1:465,8\n156#1:473\n169#1:474,2\n177#1:476,2\n179#1:478,2\n196#1:480,2\n198#1:482,2\n227#1:485,2\n289#1:487,2\n310#1:489,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonalFilterPanelView extends FrameLayout {

    /* renamed from: a */
    public boolean f13528a;
    public View b;
    public View c;
    public FrameLayout d;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final Lazy g = LazyKt.lazy(a.INSTANCE);
    public Function1<? super Boolean, Unit> h;

    /* compiled from: PersonalFilterPanelView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<pz7> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final pz7 invoke() {
            return new pz7();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalFilterPanelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        b();
    }

    private final pz7 getAnimationDriver() {
        return (pz7) this.g.getValue();
    }

    public static final void setVisibility$lambda$5(PersonalFilterPanelView personalFilterPanelView) {
        Intrinsics.checkNotNullParameter(personalFilterPanelView, "this$0");
        if (personalFilterPanelView.f13528a) {
            personalFilterPanelView.f13528a = false;
            personalFilterPanelView.getAnimationDriver().c();
            ArrayList arrayList = personalFilterPanelView.f;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((dk5) it.next()).g();
            }
            arrayList.clear();
            ArrayList arrayList2 = personalFilterPanelView.e;
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((dk5) it2.next()).g();
            }
            arrayList2.clear();
        }
    }

    public final void b() {
        LayoutInflater.from(getContext()).inflate(R$layout.main_timeline_filter_view, (ViewGroup) this, true);
        this.c = findViewById(R$id.filter_mask);
        this.d = (FrameLayout) findViewById(R$id.layout_filter);
        COUIChip cOUIChip = (COUIChip) findViewById(R$id.chip_all_photos);
        COUIChipGroup cOUIChipGroup = (COUIChipGroup) findViewById(R$id.cgroup_filter);
        this.b = findViewById(R$id.layout_filter_ok);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.content_chips);
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.setBackgroundResource(R$drawable.main_select_album_list_background);
        }
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> */
    public final Function1<Boolean, Unit> getOnShowListener() {
        return this.h;
    }

    public final void setHiding(boolean z) {
        this.f13528a = z;
    }

    public final void setOnShowListener(Function1<? super Boolean, Unit> function1) {
        this.h = function1;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            post(new q31(this, 2));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalFilterPanelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        b();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalFilterPanelView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        b();
    }
}
