package com.oplus.aiunit.vision;

import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: CastSwitcherManager.kt */
/* loaded from: classes8.dex */
public final class h83 {
    public static final boolean c = fo7.h("debug.gallery.cast.support.presentation", false);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f4954a;
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: CastSwitcherManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ h83 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h83 h83) {
            super(0);
            this.this$0 = h83;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            ArrayList arrayList = this.this$0.f4954a;
            String str = Build.MODEL;
            boolean contains = arrayList.contains(str);
            kg8.e("CastSwitchManager", "isPresentationCloudSwitchOn:" + contains + " MODEL=" + str, null);
            return Boolean.valueOf(contains);
        }
    }

    public h83() {
        Boolean bool;
        List list;
        String str;
        boolean z;
        ArrayList arrayList = new ArrayList();
        this.f4954a = arrayList;
        arrayList.clear();
        po3 po3 = po3.f8587a;
        Object c2 = po3.c(po3, "module_cast", "boolean_switcher_presentation", null, 12);
        if (c2 instanceof Boolean) {
            bool = (Boolean) c2;
        } else {
            bool = null;
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            kg8.e("CastSwitchManager", "getPresentationCloudPhoneModelList isPresentationOpen=" + bool, null);
            list = CollectionsKt.emptyList();
        } else {
            Object c3 = po3.c(po3, "module_cast", "string_phone_model_presentation", null, 12);
            if (c3 instanceof String) {
                str = (String) c3;
            } else {
                str = null;
            }
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.e("CastSwitchManager", "getPresentationCloudPhoneModelList presentationPhoneModels isNullOrEmpty", null);
                list = CollectionsKt.emptyList();
            } else {
                list = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null);
            }
        }
        arrayList.addAll(list);
    }
}
