package com.baidu.mapapi;

import com.baidu.mapsdkplatform.comapi.util.c;

/* loaded from: classes.dex */
public class PermissionUtils {

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final PermissionUtils f567a = new PermissionUtils();
    }

    public static PermissionUtils getInstance() {
        return b.f567a;
    }

    public int getAdvancedPermission() {
        return c.b().a();
    }

    public boolean isBWNaviInfoAuthorized() {
        return c.b().c();
    }

    public boolean isBWNaviMultiMapAuthorized() {
        return c.b().d();
    }

    public boolean isBWNaviTrafficLightAuthorized() {
        return c.b().e();
    }

    public boolean isEnglishMapAuthorized() {
        return c.b().f();
    }

    public boolean isEnglishWalkBikeNaviAuthorized() {
        return c.b().g();
    }

    public boolean isIndoorNaviAuthorized() {
        return c.b().h();
    }

    public boolean isIntegralRoutePlanAuthorized() {
        return c.b().i();
    }

    public boolean isWalkARNaviAuthorized() {
        return c.b().j();
    }

    private PermissionUtils() {
    }
}
