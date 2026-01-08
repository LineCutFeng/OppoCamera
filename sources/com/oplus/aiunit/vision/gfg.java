package com.oplus.aiunit.vision;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class gfg implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4564a;

    public /* synthetic */ gfg(int i) {
        this.f4564a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4564a) {
            case 0:
                bq4.e("feature_is_support_local_hdr", false, 6);
                bq4.e("feature_is_support_uhdr_transform", false, 6);
                return;
            default:
                c61.e = (String) ps7.g0.getValue();
                kg8.F("VideoUtils", " isMTKPlatform = " + ((Boolean) ps7.Z.getValue()).booleanValue() + ",current PlatformMessage = " + c61.e);
                String[] strArr = c61.d;
                for (int i = 0; i < 3; i++) {
                    if (c61.e.equals(strArr[i])) {
                        return;
                    }
                }
                return;
        }
    }
}
