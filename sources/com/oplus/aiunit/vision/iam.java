package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: TimeNodeFragment.kt */
/* loaded from: classes8.dex */
public final class iam extends Lambda implements Function0<com.oplus.gallery.framework.abilities.data.model.a<qlc>> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ String $modelType;
    final /* synthetic */ TimeNodeFragment this$0;

    /* compiled from: TimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$path = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getModel. Illegal arguments. path=" + this.$path;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iam(TimeNodeFragment timeNodeFragment, String str, Bundle bundle) {
        super(0);
        this.this$0 = timeNodeFragment;
        this.$modelType = str;
        this.$bundle = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final com.oplus.gallery.framework.abilities.data.model.a<qlc> invoke() {
        String str;
        AlbumViewData albumViewData = this.this$0.a1;
        if (albumViewData == null || (str = albumViewData.getId()) == null) {
            Bundle arguments = this.this$0.getArguments();
            str = arguments != null ? arguments.getString("media-path") : null;
        }
        if (str == null || StringsKt.isBlank(str)) {
            kg8.u(this.this$0.e0, null, new a(str), 2);
        }
        String str2 = this.$modelType;
        Bundle bundle = this.$bundle;
        bundle.putString("path_str", str);
        return y45.c(bundle, str2);
    }
}
