package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment;
import com.oplus.gallery.basebiz.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseAlbumSetTabFragment.kt */
/* loaded from: classes8.dex */
public final class rm1 extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ BaseAlbumSetTabFragment this$0;

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "enter recycle";
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "enter startFooterCommonAlbum";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rm1(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
        super(2);
        this.this$0 = baseAlbumSetTabFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2) {
        if (i == 0) {
            kg8.c("BaseAlbumSetTabFragment", 3, a.INSTANCE);
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
            int i3 = BaseAlbumSetTabFragment.V0;
            baseAlbumSetTabFragment.I4(i, i2);
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseAlbumSetTabFragment), tfj.b(Dispatchers.INSTANCE), null, new sm1(baseAlbumSetTabFragment, i, i2, null), 2, null);
        } else if (i == 10) {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                BaseAlbumSetTabFragment baseAlbumSetTabFragment2 = this.this$0;
                int i4 = BaseAlbumSetTabFragment.V0;
                baseAlbumSetTabFragment2.getClass();
                if (!bq4.e("feature_is_support_user_custom_safe_box", false, 6)) {
                    kim.g(R$string.base_feature_is_disabled_tip);
                    return;
                }
                q9j.e(activity, "safe_box_album");
                baseAlbumSetTabFragment2.P4(false);
            }
        } else if (i != 11) {
            kg8.c("BaseAlbumSetTabFragment", 3, b.INSTANCE);
            BaseAlbumSetTabFragment baseAlbumSetTabFragment3 = this.this$0;
            int i5 = BaseAlbumSetTabFragment.V0;
            baseAlbumSetTabFragment3.I4(i, i2);
            baseAlbumSetTabFragment3.M4(i);
        } else {
            FragmentActivity activity2 = this.this$0.getActivity();
            if (activity2 != null) {
                BaseAlbumSetTabFragment baseAlbumSetTabFragment4 = this.this$0;
                ybf.f12484a.getClass();
                ybf.d(activity2);
                baseAlbumSetTabFragment4.K4().J();
            }
        }
    }
}
