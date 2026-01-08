package com.oplus.aiunit.vision;

import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GifSynthesisSwitcherManager.kt */
/* loaded from: classes8.dex */
public final class z49 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f12838a;
    public final Lazy b;
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: GifSynthesisSwitcherManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ z49 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(z49 z49) {
            super(0);
            this.this$0 = z49;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            Boolean bool = (Boolean) this.this$0.b.getValue();
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = !this.this$0.f12838a.contains(Build.MODEL);
            }
            StringBuilder a2 = ddo.a("isGifSynthesisCloudSwitchOn:", z, " MODEL=");
            a2.append(Build.MODEL);
            a2.append(" mainSwitchOn=");
            a2.append((Boolean) this.this$0.b.getValue());
            kg8.e("GifSynthesisSwitcherManager", a2.toString(), null);
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: GifSynthesisSwitcherManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object c = po3.c(po3.f8587a, "module_gif_synthesis", "boolean_main_switcher_gif_synthesis", null, 12);
            if (c instanceof Boolean) {
                return (Boolean) c;
            }
            return null;
        }
    }

    public z49() {
        String str;
        boolean z;
        List list;
        ArrayList arrayList = new ArrayList();
        this.f12838a = arrayList;
        Lazy lazy = LazyKt.lazy(b.INSTANCE);
        this.b = lazy;
        Boolean bool = (Boolean) lazy.getValue();
        if (bool != null) {
            bool.booleanValue();
            return;
        }
        arrayList.clear();
        Object c = po3.c(po3.f8587a, "module_gif_synthesis", "string_phone_model_unsupported_gif_synthesis", null, 12);
        if (c instanceof String) {
            str = (String) c;
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.e("GifSynthesisSwitcherManager", "getCloudUnsupportedPhoneModelList gifSynthesisPhoneModels isNullOrEmpty", null);
            list = CollectionsKt.emptyList();
        } else {
            list = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null);
        }
        arrayList.addAll(list);
    }
}
