package com.oplus.aiunit.vision;

import com.oplus.gallery.settingpage.SettingsHdrImageActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class k3k implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsHdrImageActivity.ProXDRFragment f6144a;

    public /* synthetic */ k3k(SettingsHdrImageActivity.ProXDRFragment proXDRFragment) {
        this.f6144a = proXDRFragment;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        int i = SettingsHdrImageActivity.ProXDRFragment.m;
        SettingsHdrImageActivity.ProXDRFragment proXDRFragment = this.f6144a;
        Intrinsics.checkNotNullParameter(proXDRFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        if (Intrinsics.areEqual(str, "local_hdr_switch")) {
            proXDRFragment.O1();
        }
    }
}
