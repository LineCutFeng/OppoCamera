package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: ServiceMap.java */
/* loaded from: classes6.dex */
public final class hzj {

    /* renamed from: a  reason: collision with root package name */
    public static final CopyOnWriteArrayList f5299a = new CopyOnWriteArrayList();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final ArrayList c = new ArrayList(Arrays.asList("android.app.IActivityManager", "android.content.pm.IPackageManager", "android.view.IWindowManager"));

    public static void a() {
        Iterator it = c.iterator();
        while (it.hasNext()) {
            f5299a.add(new hpl((String) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = b;
        concurrentHashMap.put("android.view.IWindowSession", "IWindowSession");
        concurrentHashMap.put("android.view.IWindowManager", "IWindowSession");
        concurrentHashMap.put("android.content.pm.IPackageInstaller", "PackageInstaller.Session");
        concurrentHashMap.put("android.content.pm.IPackageInstallerSession", "PackageInstaller.Session");
    }
}
