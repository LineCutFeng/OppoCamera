package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShareActionBuilder.kt */
@SourceDebugExtension({"SMAP\nShareActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/ShareActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
/* loaded from: classes8.dex */
public final class b6k extends os {
    public WeakReference<BaseActivity> d;
    public Bundle e;
    public Intent f;
    public Function1<? super Integer, Unit> g;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("activity", this.d);
        hashMap.put("bundle", this.e);
        hashMap.put(Constants.MessagerConstants.INTENT_KEY, this.f);
        hashMap.put("share_selection_updated_callback", this.g);
        return hashMap;
    }
}
