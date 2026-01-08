package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.text.TextUtils;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuExportVideoActionRule.kt */
/* loaded from: classes8.dex */
public final class l9g extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ n9g this$0;

    /* compiled from: PhotoMenuExportVideoActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $resultCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$resultCode = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[execute] 1: resultCode = " + this.$resultCode;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l9g(n9g n9g, Function0<Unit> function0) {
        super(2);
        this.this$0 = n9g;
        this.$onDone = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        boolean z;
        Integer num;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
        kg8.i("PhotoMenuExportVideoActionRule", new a(str), 2);
        String str2 = null;
        String obj3 = (map == null || (obj2 = map.get("media-set-path")) == null) ? null : obj2.toString();
        String obj4 = (map == null || (obj = map.get("media-item-path")) == null) ? null : obj.toString();
        PhotoInputArgumentsViewModel.DataSource value = this.this$0.c.J().f.getValue();
        String str3 = value != null ? value.b : null;
        if (str3 == null || obj3 == null) {
            z = true;
        } else {
            fue b = fue.b(str3);
            Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
            fue b2 = fue.b(obj3);
            Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
            z = c65.b(b, b2, null);
        }
        if (z) {
            n9g n9g = this.this$0;
            n9g.getClass();
            if (TextUtils.isEmpty(obj3) || TextUtils.isEmpty(obj4)) {
                kg8.i("PhotoMenuExportVideoActionRule", m9g.INSTANCE, 2);
            } else {
                BaseFragment baseFragment = n9g.k;
                int c = e65.c(baseFragment.getActivity());
                pkh pkh = new pkh("router://picture3d/picture_fragment");
                String str4 = "PhotoMenuExportVideoActionRule" + System.currentTimeMillis();
                Bundle bundle = new Bundle();
                bundle.putString("media-item-path", obj4);
                bundle.putString("media-set-path", obj3);
                bundle.putBoolean("key_enter_photo_animate", false);
                bundle.putString("media_model_type", "/Local/LocalAlbum");
                bundle.putString("current_page", "photo_page");
                PhotoViewModel photoViewModel = n9g.c;
                PhotoInputArgumentsViewModel.c value2 = photoViewModel.J().n.getValue();
                if (value2 != null) {
                    str2 = value2.C;
                }
                bundle.putString("chain_from", str2);
                PhotoInputArgumentsViewModel.c value3 = photoViewModel.J().n.getValue();
                if (!(value3 == null || (num = value3.s) == null)) {
                    bundle.putInt("init_screen_orientation", num.intValue());
                }
                bundle.putBoolean("display_set_cover_menu", photoViewModel.H().w());
                Unit unit = Unit.INSTANCE;
                BaseFragment.D2(baseFragment, null, c, pkh, str4, null, bundle, null, 81);
            }
        } else {
            PhotoInputArgumentsViewModel.r(this.this$0.c.J(), 0, obj4, null, null, 13);
        }
        this.this$0.r(str);
        this.$onDone.invoke();
    }
}
