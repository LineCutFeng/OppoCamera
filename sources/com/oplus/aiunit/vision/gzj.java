package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: ServiceMap.java */
/* loaded from: classes11.dex */
public final class gzj {

    /* renamed from: a  reason: collision with root package name */
    public static final CopyOnWriteArrayList f4868a = new CopyOnWriteArrayList();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public static final List<String> d = Arrays.asList("android.view.IWindowManager");

    public static String a(int i, String str) {
        ConcurrentHashMap concurrentHashMap = b;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = f4868a;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            vna vna = (vna) it.next();
            if (TextUtils.equals(vna.getServiceName(), str)) {
                return vna.a(i);
            }
        }
        gpl gpl = new gpl(str);
        copyOnWriteArrayList.add(gpl);
        return gpl.a(i);
    }

    public static void b() {
        for (String str : d) {
            f4868a.add(new gpl(str));
        }
        ConcurrentHashMap concurrentHashMap = b;
        concurrentHashMap.put("android.view.IWindowSession", "IWindowSession");
        concurrentHashMap.put("android.view.IWindowManager", "IWindowSession");
        c.add("android.view.IWindowSession");
        concurrentHashMap.put("android.content.pm.IPackageInstaller", "PackageInstaller.Session");
        concurrentHashMap.put("android.content.pm.IPackageInstallerSession", "PackageInstaller.Session");
    }
}
