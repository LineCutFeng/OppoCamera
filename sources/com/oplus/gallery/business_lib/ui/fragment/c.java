package com.oplus.gallery.business_lib.ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tx1;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseTimeNodeFragment.kt */
@SourceDebugExtension({"SMAP\nBaseTimeNodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment$observeTimelineViewModel$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,2057:1\n215#2,2:2058\n*S KotlinDebug\n*F\n+ 1 BaseTimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment$observeTimelineViewModel$1\n*L\n499#1:2058,2\n*E\n"})
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<Unit> {
    final /* synthetic */ BaseTimeNodeFragment this$0;

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* compiled from: BaseTimeNodeFragment.kt */
        /* renamed from: com.oplus.gallery.business_lib.ui.fragment.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0692a extends Lambda implements Function0<String> {
            final /* synthetic */ Boolean $isSelectionMode;
            final /* synthetic */ BaseActivity $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0692a(BaseActivity baseActivity, Boolean bool) {
                super(0);
                this.$this_apply = baseActivity;
                this.$isSelectionMode = bool;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Fragment " + this.$this_apply + " isSelectionMode: " + this.$isSelectionMode;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseTimeNodeFragment baseTimeNodeFragment) {
            super(1);
            this.this$0 = baseTimeNodeFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                this.this$0.k4();
            } else {
                this.this$0.l4();
            }
            BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
            FragmentActivity activity = baseTimeNodeFragment.getActivity();
            BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
            if (baseActivity != null) {
                BaseTimeNodeFragment baseTimeNodeFragment2 = this.this$0;
                int i = BaseTimeNodeFragment.R0;
                if (baseTimeNodeFragment2.j2() && baseActivity.j() <= 1) {
                    baseActivity.e0(bool.booleanValue());
                    baseActivity.v.put(baseTimeNodeFragment, bool);
                    kg8.c("BaseTimeNodeFragment", 3, new C0692a(baseActivity, bool));
                }
            }
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ String $type;
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseTimeNodeFragment baseTimeNodeFragment, String str) {
            super(1);
            this.this$0 = baseTimeNodeFragment;
            this.$type = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
            String str = this.$type;
            Intrinsics.checkNotNull(bundle);
            baseTimeNodeFragment.q4(bundle, str);
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* renamed from: com.oplus.gallery.business_lib.ui.fragment.c$c  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0693c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0693c(BaseTimeNodeFragment baseTimeNodeFragment) {
            super(1);
            this.this$0 = baseTimeNodeFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
            if (baseTimeNodeFragment.N0 && !Intrinsics.areEqual(Boolean.valueOf(baseTimeNodeFragment.M0), bool)) {
                BaseTimeNodeFragment baseTimeNodeFragment2 = this.this$0;
                Intrinsics.checkNotNull(bool);
                baseTimeNodeFragment2.M0 = bool.booleanValue();
                BaseTimeNodeFragment baseTimeNodeFragment3 = this.this$0;
                baseTimeNodeFragment3.getClass();
                fw4.b(y41.f12395a, new tx1(baseTimeNodeFragment3));
                this.this$0.p4();
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(BaseTimeNodeFragment baseTimeNodeFragment) {
        super(0);
        this.this$0 = baseTimeNodeFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        MutableLiveData mutableLiveData = this.this$0.Q3().D;
        BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
        mutableLiveData.observe(baseTimeNodeFragment, new BaseTimeNodeFragment.k(new a(baseTimeNodeFragment)));
        this.this$0.Q3().F.observeForever(this.this$0.z0);
        LinkedHashMap linkedHashMap = this.this$0.Q3().H;
        BaseTimeNodeFragment baseTimeNodeFragment2 = this.this$0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((LiveData) entry.getValue()).observe(baseTimeNodeFragment2, new BaseTimeNodeFragment.k(new b(baseTimeNodeFragment2, (String) entry.getKey())));
        }
        MutableLiveData mutableLiveData2 = this.this$0.Q3().i;
        BaseTimeNodeFragment baseTimeNodeFragment3 = this.this$0;
        mutableLiveData2.observe(baseTimeNodeFragment3, new BaseTimeNodeFragment.k(new C0693c(baseTimeNodeFragment3)));
    }
}
