package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.oplus.aiunit.vision.bx4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class jx4 implements bx4.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ gx4 f6080a;
    public final /* synthetic */ FragmentActivity b;

    public jx4(gx4 gx4, FragmentActivity fragmentActivity) {
        this.f6080a = gx4;
        this.b = fragmentActivity;
    }

    @Override // com.oplus.aiunit.vision.bx4.b
    public final void a() {
        this.f6080a.n = null;
    }

    @Override // com.oplus.aiunit.vision.bx4.b
    public final void b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "folderName");
        if (TextUtils.isEmpty(str)) {
            kg8.o("CreateAlbumOperation", "editSuccess, text = null", null);
            return;
        }
        gx4 gx4 = this.f6080a;
        gx4.j = str;
        gx4.k = str2;
        FragmentManager supportFragmentManager = this.b.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        gx4.p(supportFragmentManager);
        gx4.n = null;
    }
}
